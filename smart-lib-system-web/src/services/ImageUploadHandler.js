/**
 * 图片上传处理服务
 * 支持文件选择、拖拽、粘贴上传
 */

/**
 * 支持的图片格式
 */
const SUPPORTED_FORMATS = ['image/png', 'image/jpeg', 'image/jpg', 'image/gif', 'image/bmp'];

/**
 * 最大文件大小(10MB)
 */
const MAX_FILE_SIZE = 10 * 1024 * 1024;

/**
 * 验证图片格式和大小
 * 
 * @param {File} file 图片文件
 * @returns {{valid: boolean, error?: string}}
 */
export function validateImage(file) {
  // 验证文件类型
  if (!SUPPORTED_FORMATS.includes(file.type)) {
    return {
      valid: false,
      error: `不支持的图片格式。支持的格式: PNG, JPG, JPEG, GIF, BMP`
    };
  }
  
  // 验证文件大小
  if (file.size > MAX_FILE_SIZE) {
    return {
      valid: false,
      error: `图片文件过大。最大支持10MB`
    };
  }
  
  return { valid: true };
}

/**
 * 处理文件选择上传
 * 
 * @param {Event} event 文件选择事件
 * @returns {Promise<string | null>} 返回图片的DataURL,失败返回null
 */
export async function handleFileSelect(event) {
  const input = event.target;
  
  if (!input.files || input.files.length === 0) {
    return null;
  }
  
  const file = input.files[0];
  
  // 验证图片
  const validation = validateImage(file);
  if (!validation.valid) {
    throw new Error(validation.error);
  }
  
  // 读取图片
  return await readImageAsDataURL(file);
}

/**
 * 处理拖拽上传
 * 
 * @param {DragEvent} event 拖拽事件
 * @returns {Promise<string | null>} 返回图片的DataURL,失败返回null
 */
export async function handleDrop(event) {
  event.preventDefault();
  
  if (!event.dataTransfer || !event.dataTransfer.files || event.dataTransfer.files.length === 0) {
    return null;
  }
  
  const file = event.dataTransfer.files[0];
  
  // 验证图片
  const validation = validateImage(file);
  if (!validation.valid) {
    throw new Error(validation.error);
  }
  
  // 读取图片
  return await readImageAsDataURL(file);
}

/**
 * 处理粘贴上传
 * 
 * @param {ClipboardEvent} event 粘贴事件
 * @returns {Promise<string | null>} 返回图片的DataURL,失败返回null
 */
export async function handlePaste(event) {
  if (!event.clipboardData || !event.clipboardData.items) {
    return null;
  }
  
  // 查找图片项
  for (let i = 0; i < event.clipboardData.items.length; i++) {
    const item = event.clipboardData.items[i];
    
    if (item.type.indexOf('image') !== -1) {
      const file = item.getAsFile();
      
      if (!file) {
        continue;
      }
      
      // 验证图片
      const validation = validateImage(file);
      if (!validation.valid) {
        throw new Error(validation.error);
      }
      
      // 读取图片
      return await readImageAsDataURL(file);
    }
  }
  
  throw new Error('粘贴内容中没有图片');
}

/**
 * 读取图片文件为DataURL
 * 
 * @param {File} file 图片文件
 * @returns {Promise<string>}
 */
export function readImageAsDataURL(file) {
  return new Promise((resolve, reject) => {
    const reader = new FileReader();
    
    reader.onload = (e) => {
      if (e.target?.result) {
        resolve(e.target.result);
      } else {
        reject(new Error('读取图片失败'));
      }
    };
    
    reader.onerror = () => {
      reject(new Error('读取图片失败'));
    };
    
    reader.readAsDataURL(file);
  });
}

export default {
  validateImage,
  handleFileSelect,
  handleDrop,
  handlePaste,
  readImageAsDataURL
};
