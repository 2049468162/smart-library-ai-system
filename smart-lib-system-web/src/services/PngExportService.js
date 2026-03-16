/**
 * PNG导出服务
 * 使用html2canvas将HTML元素导出为PNG图片
 */
import html2canvas from 'html2canvas';

/**
 * 导出HTML元素为PNG图片
 * 
 * @param {HTMLElement} element 要导出的HTML元素
 * @param {string} filename 导出的文件名
 * @returns {Promise<void>}
 */
export async function exportToPng(element, filename) {
  try {
    // 使用html2canvas生成canvas
    // scale=3 实现约300 DPI的效果
    const canvas = await html2canvas(element, {
      scale: 3,
      useCORS: true,
      allowTaint: false,
      backgroundColor: '#ffffff',
      logging: false
    });
    
    // 将canvas转换为blob
    const blob = await new Promise((resolve, reject) => {
      canvas.toBlob((blob) => {
        if (blob) {
          resolve(blob);
        } else {
          reject(new Error('Canvas转换为Blob失败'));
        }
      }, 'image/png');
    });
    
    // 创建下载链接
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = filename;
    
    // 触发下载
    document.body.appendChild(link);
    link.click();
    
    // 清理
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
    
  } catch (error) {
    console.error('PNG导出失败:', error);
    throw new Error('PNG导出失败: ' + (error instanceof Error ? error.message : '未知错误'));
  }
}

/**
 * 生成借阅证PNG文件名
 * 格式: LibraryCard_{学号}_{时间戳}.png
 * 
 * @param {string} studentNo 学号
 * @returns {string} 文件名
 */
export function generateLibraryCardFilename(studentNo) {
  const timestamp = new Date().getTime();
  return `LibraryCard_${studentNo}_${timestamp}.png`;
}

/**
 * 生成图书条形码PNG文件名
 * 格式: Barcode_{ISBN或图书ID}_{时间戳}.png
 * 
 * @param {string} identifier ISBN或图书ID
 * @returns {string} 文件名
 */
export function generateBarcodeFilename(identifier) {
  const timestamp = new Date().getTime();
  return `Barcode_${identifier}_${timestamp}.png`;
}

export default {
  exportToPng,
  generateLibraryCardFilename,
  generateBarcodeFilename
};
