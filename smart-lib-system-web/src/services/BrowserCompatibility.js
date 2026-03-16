/**
 * 浏览器兼容性检测服务
 * 检测浏览器是否支持所需的API
 */

/**
 * 检测浏览器支持情况
 * 
 * @returns {Object} 包含各项API支持情况的对象
 */
export function checkBrowserSupport() {
  const support = {
    canvas: false,
    clipboard: false,
    fileReader: false,
    unsupportedFeatures: []
  };
  
  // 检测Canvas API
  try {
    const canvas = document.createElement('canvas');
    support.canvas = !!(canvas.getContext && canvas.getContext('2d'));
  } catch (e) {
    support.canvas = false;
  }
  
  if (!support.canvas) {
    support.unsupportedFeatures.push('Canvas API');
  }
  
  // 检测Clipboard API
  support.clipboard = !!(navigator.clipboard && navigator.clipboard.readText);
  if (!support.clipboard) {
    support.unsupportedFeatures.push('Clipboard API');
  }
  
  // 检测FileReader API
  support.fileReader = !!(window.FileReader);
  if (!support.fileReader) {
    support.unsupportedFeatures.push('FileReader API');
  }
  
  return support;
}

/**
 * 检测是否支持所有必需的API
 * 
 * @returns {boolean} 是否支持所有必需API
 */
export function isFullySupported() {
  const support = checkBrowserSupport();
  // Canvas和FileReader是必需的,Clipboard是可选的
  return support.canvas && support.fileReader;
}

/**
 * 获取不支持的功能列表
 * 
 * @returns {Array<string>} 不支持的功能列表
 */
export function getUnsupportedFeatures() {
  const support = checkBrowserSupport();
  return support.unsupportedFeatures;
}

export default {
  checkBrowserSupport,
  isFullySupported,
  getUnsupportedFeatures
};
