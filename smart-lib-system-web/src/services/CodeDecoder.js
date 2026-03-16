/**
 * 码解码服务
 * 支持二维码(QR码)和条形码的解码
 * 支持的条形码格式: EAN-13, CODE-128, UPC-A, CODE-39等
 */
import jsQR from 'jsqr';
import Quagga from 'quagga';

/**
 * 统一解码入口
 * 尝试解码二维码(QR码)和条形码
 * 优先尝试二维码解码,失败后尝试条形码解码
 * 
 * @param {File | string} imageFile 图片文件或图片URL
 * @param {number} timeout 超时时间(毫秒,默认3000ms)
 * @returns {Promise<{success: boolean, content?: string, error?: string}>}
 */
export async function decode(imageFile, timeout = 3000) {
  try {
    // 创建超时Promise
    const timeoutPromise = new Promise((_, reject) => {
      setTimeout(() => reject(new Error('解码超时')), timeout);
    });
    
    // 创建解码Promise
    const decodePromise = (async () => {
      // 加载图片
      const imageData = await loadImage(imageFile);
      
      // 先尝试解码二维码
      const qrResult = await decodeQRCode(imageData);
      if (qrResult.success) {
        return qrResult;
      }
      
      // 如果二维码解码失败,尝试条形码解码
      const barcodeResult = await decodeBarcode(imageFile);
      if (barcodeResult.success) {
        return barcodeResult;
      }
      
      // 两者都失败,返回错误
      return {
        success: false,
        error: '无法识别二维码或条形码'
      };
    })();
    
    // 竞速:解码或超时
    return await Promise.race([decodePromise, timeoutPromise]);
    
  } catch (error) {
    console.error('解码失败:', error);
    return {
      success: false,
      error: error instanceof Error ? error.message : '解码失败'
    };
  }
}

/**
 * 解码二维码
 * 
 * @param {ImageData} imageData ImageData对象
 * @returns {Promise<{success: boolean, content?: string, error?: string}>}
 */
export async function decodeQRCode(imageData) {
  try {
    const code = jsQR(imageData.data, imageData.width, imageData.height, {
      inversionAttempts: 'dontInvert'
    });
    
    if (code && code.data) {
      return {
        success: true,
        content: code.data
      };
    }
    
    return {
      success: false,
      error: '未检测到二维码'
    };
    
  } catch (error) {
    console.error('二维码解码失败:', error);
    return {
      success: false,
      error: error instanceof Error ? error.message : '二维码解码失败'
    };
  }
}

/**
 * 解码条形码 (使用 Quagga.js)
 * 支持多种条形码格式: EAN-13, CODE-128, UPC-A, CODE-39等
 * 
 * @param {File | string} imageFile 图片文件或图片URL
 * @returns {Promise<{success: boolean, content?: string, error?: string}>}
 */
export async function decodeBarcode(imageFile) {
  return new Promise((resolve) => {
    // 获取图片URL
    let imageUrl;
    if (typeof imageFile === 'string') {
      imageUrl = imageFile;
    } else {
      imageUrl = URL.createObjectURL(imageFile);
    }
    
    // 配置 Quagga
    Quagga.decodeSingle({
      src: imageUrl,
      numOfWorkers: 0,
      locate: true,
      inputStream: {
        size: 800
      },
      decoder: {
        readers: [
          'code_128_reader',
          'ean_reader',
          'ean_8_reader',
          'code_39_reader',
          'code_39_vin_reader',
          'codabar_reader',
          'upc_reader',
          'upc_e_reader',
          'i2of5_reader'
        ]
      }
    }, (result) => {
      // 清理 URL 对象
      if (typeof imageFile !== 'string') {
        URL.revokeObjectURL(imageUrl);
      }
      
      if (result && result.codeResult) {
        console.log('Quagga 识别成功:', result.codeResult.code);
        resolve({
          success: true,
          content: result.codeResult.code
        });
      } else {
        console.log('Quagga 未检测到条形码');
        resolve({
          success: false,
          error: '未检测到条形码'
        });
      }
    });
  });
}

/**
 * 加载图片并转换为ImageData
 * 
 * @param {File | string} imageFile 图片文件或图片URL
 * @returns {Promise<ImageData>}
 */
async function loadImage(imageFile) {
  return new Promise((resolve, reject) => {
    const img = new Image();
    
    img.onload = () => {
      try {
        // 创建canvas
        const canvas = document.createElement('canvas');
        canvas.width = img.width;
        canvas.height = img.height;
        
        const ctx = canvas.getContext('2d');
        if (!ctx) {
          reject(new Error('无法获取Canvas上下文'));
          return;
        }
        
        // 绘制图片到canvas
        ctx.drawImage(img, 0, 0);
        
        // 获取ImageData
        const imageData = ctx.getImageData(0, 0, canvas.width, canvas.height);
        resolve(imageData);
        
      } catch (error) {
        reject(error);
      }
    };
    
    img.onerror = () => {
      reject(new Error('图片加载失败'));
    };
    
    // 设置图片源
    if (typeof imageFile === 'string') {
      img.src = imageFile;
    } else {
      const reader = new FileReader();
      reader.onload = (e) => {
        if (e.target?.result) {
          img.src = e.target.result;
        } else {
          reject(new Error('读取图片文件失败'));
        }
      };
      reader.onerror = () => {
        reject(new Error('读取图片文件失败'));
      };
      reader.readAsDataURL(imageFile);
    }
  });
}

export default {
  decode,
  decodeQRCode,
  decodeBarcode
};
