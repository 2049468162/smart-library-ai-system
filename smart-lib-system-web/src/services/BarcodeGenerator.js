/**
 * 条形码生成服务
 * 使用jsbarcode库生成条形码
 */
import JsBarcode from 'jsbarcode';

/**
 * 生成条形码
 * 
 * @param {string} content 条形码内容
 * @param {number} width 条形码宽度(默认200px)
 * @param {number} height 条形码高度(默认80px)
 * @returns {string} 返回base64格式的条形码图片
 */
export function generateBarcode(content, width = 200, height = 80) {
  try {
    if (!content || content.trim() === '') {
      throw new Error('条形码内容不能为空');
    }
    
    // 创建临时canvas
    const canvas = document.createElement('canvas');
    
    // 生成条形码
    JsBarcode(canvas, content, {
      format: 'CODE128',           // 使用Code 128格式
      width: 2,                    // 条形码线条宽度
      height: height,              // 条形码高度
      displayValue: true,          // 显示文本
      fontSize: 14,                // 字体大小
      margin: 10,                  // 边距
      background: '#FFFFFF',       // 背景色(白色)
      lineColor: '#000000'         // 前景色(黑色)
    });
    
    // 转换为base64
    return canvas.toDataURL('image/png');
    
  } catch (error) {
    console.error('生成条形码失败:', error);
    throw new Error('生成条形码失败: ' + (error instanceof Error ? error.message : '未知错误'));
  }
}

/**
 * 生成条形码并渲染到Canvas元素
 * 
 * @param {HTMLCanvasElement} canvas Canvas元素
 * @param {string} content 条形码内容
 * @param {number} width 条形码宽度(默认200px)
 * @param {number} height 条形码高度(默认80px)
 * @returns {void}
 */
export function generateBarcodeToCanvas(canvas, content, width = 200, height = 80) {
  try {
    console.log('generateBarcodeToCanvas 被调用');
    console.log('参数 - canvas:', canvas, 'content:', content, 'width:', width, 'height:', height);
    
    if (!canvas) {
      throw new Error('Canvas元素为null或undefined');
    }
    
    if (!content || content.trim() === '') {
      throw new Error('条形码内容不能为空');
    }
    
    // 检查JsBarcode是否已加载
    if (typeof JsBarcode === 'undefined') {
      throw new Error('JsBarcode库未加载');
    }
    
    console.log('开始调用JsBarcode');
    
    // 生成条形码到Canvas
    JsBarcode(canvas, content, {
      format: 'CODE128',           // 使用Code 128格式
      width: 2,                    // 条形码线条宽度
      height: height,              // 条形码高度
      displayValue: true,          // 显示文本
      fontSize: 14,                // 字体大小
      margin: 10,                  // 边距
      background: '#FFFFFF',       // 背景色(白色)
      lineColor: '#000000'         // 前景色(黑色)
    });
    
    console.log('JsBarcode调用成功');
    
  } catch (error) {
    console.error('生成条形码到Canvas失败:', error);
    console.error('错误堆栈:', error.stack);
    throw new Error('生成条形码到Canvas失败: ' + (error instanceof Error ? error.message : '未知错误'));
  }
}

export default {
  generateBarcode,
  generateBarcodeToCanvas
};
