/**
 * 二维码生成服务
 * 使用qrcode库生成二维码
 */
import QRCode from 'qrcode';

/**
 * 生成二维码
 * 
 * @param {string} content 二维码内容
 * @param {number} size 二维码尺寸(默认150x150像素)
 * @returns {Promise<string>} 返回base64格式的二维码图片
 */
export async function generateQRCode(content, size = 150) {
  try {
    if (!content || content.trim() === '') {
      throw new Error('二维码内容不能为空');
    }
    
    // 生成二维码
    const qrCodeDataUrl = await QRCode.toDataURL(content, {
      errorCorrectionLevel: 'M',  // M级纠错(15%容错率)
      width: size,                 // 宽度
      margin: 1,                   // 边距
      color: {
        dark: '#000000',           // 前景色(黑色)
        light: '#FFFFFF'           // 背景色(白色)
      }
    });
    
    return qrCodeDataUrl;
    
  } catch (error) {
    console.error('生成二维码失败:', error);
    throw new Error('生成二维码失败: ' + (error instanceof Error ? error.message : '未知错误'));
  }
}

/**
 * 生成二维码并渲染到Canvas元素
 * 
 * @param {HTMLCanvasElement} canvas Canvas元素
 * @param {string} content 二维码内容
 * @param {number} size 二维码尺寸(默认150x150像素)
 * @returns {Promise<void>}
 */
export async function generateQRCodeToCanvas(canvas, content, size = 150) {
  try {
    if (!content || content.trim() === '') {
      throw new Error('二维码内容不能为空');
    }
    
    // 生成二维码到Canvas
    await QRCode.toCanvas(canvas, content, {
      errorCorrectionLevel: 'M',  // M级纠错(15%容错率)
      width: size,                 // 宽度
      margin: 1,                   // 边距
      color: {
        dark: '#000000',           // 前景色(黑色)
        light: '#FFFFFF'           // 背景色(白色)
      }
    });
    
  } catch (error) {
    console.error('生成二维码到Canvas失败:', error);
    throw new Error('生成二维码到Canvas失败: ' + (error instanceof Error ? error.message : '未知错误'));
  }
}

export default {
  generateQRCode,
  generateQRCodeToCanvas
};
