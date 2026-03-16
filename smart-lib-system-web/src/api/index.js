import http from '@/axios';

//统一接口信息
//所有的请求全部统一在这里配置
//get请求示例,带参数
export const getUserInfo = (param) => http.get('url',param.id);
//get请求示例，不带参数
export const getUserList = () => http.get('url');
//post请求示例 带参数
export const validateLoginApi = (data) => http.post('url',data);
//post请求示例 不带参数
export const userlogout = () => http.post('url');
//建议使用的方法
//将post对象封装在一个form对象里，直接将对象作为参数传入
export const doMothed = (form) => http.post('url',form);

/**
 * 管理员功能部分
 */
//管理员登录
export const adminLogin = (form) => http.post('/admin/validateAdmin', form);
//获取当前图书馆基础数据
export const getCurrentLibData = () => http.get('/admin/getCurrentLibData');

//学院信息管理 按学院分组
export const getCollegeWithMajors = () => http.get('/colleges/getCollegeWithMajors');
//获取所有学院信息
export const getAllCollegeAndMajors = () => http.get('/colleges/getAllCollegeAndMajors');

/**
 * 学生功能部分
 */
//获取学生分页数据
export const getStudentPagerData = (data) => http.post('/user/getAllUserPagerData', data);
//学生证件照片上传接口
export const uploadPhoto = (data) => http.postFile('/file/uploadPhoto', data);
//添加新学生信息
export const addNewStudent = (data) => http.post('/user/addNewStudentInfo', data);
//通过学生图书证号获取学生及借阅信息
export const getUserBorrowInfoByCardno = (data) => http.post('/user/getUserBorrowInfoByCardno', data);
//学生管理中查询借阅历史记录
export const getUserBorrowHistoryData = (data) => http.post('/user/getUserBorrowHistoryData', data);

/**
 * 图书管理部分
 *  */
//获取图书分类数据
export const getAllBookCategory = () => http.get('/book/getAllBookCategory');
//添加图书分类
export const saveBookCategory = (data) => http.post('/book/addBookCategory', data);
//编辑修改图书分类
export const editBookCategory = (data) => http.post('/book/editBookCategory', data);
//图书封面上传
export const uploadBookCover = (data) => http.postFile('/file/uploadBookCover', data);
//添加图书信息
export const addNewBook = (data) => http.post('/book/addBook', data);
//编辑图书信息
export const editBook = (data) => http.post('/book/editBook', data);
//图书分页数据+查询
export const getBookPagerDataBySearch = (data) => http.post('/book/getBookPagerDataBySearch', data);
//通过ISBN获取图书信息
export const getBookInfoByISBN = (data) => http.post('/book/getBookInfoByISBN', data);

/**
 * 借阅管理部分
 */
//借阅图书
export const borrowBook = (data) => http.post('/book/borrowBook', data);
//归还图书 
export const returnBook = (data) => http.post('/book/returnBook', data);
//查询借阅订单分页数据
export const getBorrowOrderPagerData = (data) => http.post('/book/getBorrowOrderPagerData', data);

/**
 * 数据可视化
 */
//获取图书分类及书籍数量
export const getCategoryPieData = () => http.get('/echart/getCategoryPieData');
//获取本周借阅数据
export const getWeekBorrowData = () => http.get('/echart/getWeekBorrowData');

// 获取月度借阅数据
export const getMonthBorrowData = () => http.get('/echart/getMonthBorrowData');

// 获取年度借阅数据
export const getYearBorrowData = () => http.get('/echart/getYearBorrowData');
// 获取借阅排行榜数据
export const getTop5BorrowedBooks = () => http.get('/echart/getTop5BorrowedBooks');

/**
 * AI助手
 * 知识库功能
 */
// 根据语义分析获取图书信息列表
export const getBookInfoByAIAnalysis = (data) => http.post('/ai/getBookInfoByAIAnalysis', data);

/**
 * AI个性化推荐和问答系统
 */
// 获取个性化推荐
export const getAIRecommendations = (data) => http.post('/api/ai/recommend', data);

// AI问答接口
export const chatWithAI = (data) => {
  return http.post('/api/ai/chat', data);
};

// AI问答流式接口（使用fetch支持POST请求）
export const chatWithAIStream = (data, onMessage, onComplete, onError) => {
  const controller = new AbortController();
  
  console.log('[Stream] 开始流式请求:', data);
  
  fetch('http://localhost:8080/api/ai/chat/stream', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(data),
    signal: controller.signal,
  })
    .then(response => {
      console.log('[Stream] 收到响应:', response.status, response.statusText);
      
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }
      
      const reader = response.body.getReader();
      const decoder = new TextDecoder();
      let buffer = ''; // 缓冲区，用于处理不完整的行
      
      const readStream = () => {
        reader.read().then(({ done, value }) => {
          if (done) {
            console.log('[Stream] 流结束');
            onComplete && onComplete();
            return;
          }
          
          // 解码数据并添加到缓冲区
          buffer += decoder.decode(value, { stream: true });
          console.log('[Stream] 当前缓冲区:', buffer);
          
          // 按行分割，保留最后一个可能不完整的行
          const lines = buffer.split('\n');
          buffer = lines.pop() || ''; // 保存最后一个不完整的行
          
          // 处理完整的行
          for (const line of lines) {
            console.log('[Stream] 处理行:', line);
            if (line.startsWith('data:')) {
              // 兼容 "data: " 和 "data:" 两种格式
              const data = line.startsWith('data: ') 
                ? line.substring(6).trim() 
                : line.substring(5).trim();
              console.log('[Stream] 提取数据:', data);
              if (data === '[DONE]') {
                console.log('[Stream] 收到完成标记');
                onComplete && onComplete();
                return;
              }
              if (data) {
                console.log('[Stream] 调用onMessage:', data);
                onMessage && onMessage(data);
              }
            }
          }
          
          // 继续读取
          readStream();
        }).catch(error => {
          if (error.name !== 'AbortError') {
            console.error('[Stream] 流式读取错误:', error);
            onError && onError(error);
          }
        });
      };
      
      readStream();
    })
    .catch(error => {
      if (error.name !== 'AbortError') {
        console.error('[Stream] 流式请求错误:', error);
        onError && onError(error);
      }
    });
  
  // 返回控制器，用于中断请求
  return controller;
};

// 清空对话历史
export const clearChatContext = (userId) => http.post('/api/ai/chat/clear', { userId });

/**
 * 人流监控功能
 */
// 获取今日人流量数据
export const getTodayTraffic = () => http.get('/api/traffic/today');
// 获取本周人流量数据
export const getWeekTraffic = () => http.get('/api/traffic/week');