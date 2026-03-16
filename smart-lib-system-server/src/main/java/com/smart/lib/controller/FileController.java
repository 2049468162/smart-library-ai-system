package com.smart.lib.controller;

import com.smart.lib.entity.UserInfo;
import com.smart.lib.service.UserService;
import com.smart.lib.util.Response;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 文件上传控制器
 */
@CrossOrigin
@RestController
@RequestMapping("/file")
public class FileController {
    //图片存放的相对于项目的相对位置
    final static String PIC_PATH = "static/img/";
    final static String DEL_PATH = "src/main/resources/static/";

//    @Autowired
//    UserService userService;

    /**
     * 头像上传接口
     */
    @PostMapping("/uploadAvatar")
    public Response uploadAvatar(MultipartHttpServletRequest multiRequest,
                                 HttpServletRequest request,
                                 @RequestBody UserInfo userInfo) {
        Response uploadResponse = uploadFile(multiRequest, request, "avatar");
//        if (uploadResponse.getCode() == 200) {
//            return userService.updateUserAvatar(userInfo);
//        }
        return uploadResponse;
    }

    /**
     * 个人照片上传接口
     */
    @PostMapping("/uploadPhoto")
    public Response uploadPhoto(MultipartHttpServletRequest multiRequest, HttpServletRequest request) {
        return uploadFile(multiRequest, request, "photo");
    }

    /**
     * 图书封面照片上传
     * */
    @PostMapping("/uploadBookCover")
    public Response uploadBookCover(MultipartHttpServletRequest multiRequest, HttpServletRequest request) {
        return uploadFile(multiRequest, request, "book");
    }

    /**
     * 统一的文件上传处理方法
     */
    private Response uploadFile(MultipartHttpServletRequest multiRequest, HttpServletRequest request, String type) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String datePrefix = dateFormat.format(new Date());
        String savePath = "src/main/resources/" + PIC_PATH + type + "/";

        File folder = new File(savePath + datePrefix);
        if (!folder.isDirectory()) {
            folder.mkdirs();
        }

        try {
            String originalFilename = multiRequest.getFile("file").getOriginalFilename();
            if (originalFilename == null) {
                return new Response(401, "文件名不能为空", null);
            }

            // 验证文件类型
            String fileExt = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            if (!".jpg".equals(fileExt) && !".jpeg".equals(fileExt) && !".png".equals(fileExt)) {
                return new Response(401, "只支持JPG、JPEG和PNG格式的图片", null);
            }

            // 验证文件大小（限制为2MB）
            long fileSize = multiRequest.getFile("file").getSize();
            if (fileSize > 2 * 1024 * 1024) {
                return new Response(401, "文件大小不能超过2MB", null);
            }

            // 生成新的文件名
            String saveName = UUID.randomUUID().toString() + fileExt;
            String absolutePath = folder.getAbsolutePath();

            File fileToSave = new File(absolutePath + File.separator + saveName);
            multiRequest.getFile("file").transferTo(fileToSave);

            // 返回可访问的URL路径
            String returnPath = request.getScheme() + "://"
                    + request.getServerName() + ":" + request.getServerPort()
                    + "/img/" + type + "/" + datePrefix + "/" + saveName;

            return new Response(200, "上传成功", returnPath);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response(401, "上传失败: " + e.getMessage(), null);
        }
    }

    /**
     * 删除已上传的图片
     */
    @PostMapping("/deleteImage")
    public Response deleteImage(@RequestParam String imageUrl) {
        try {
            String[] urlParts = imageUrl.split("/");
            if (urlParts.length < 2) {
                return new Response(401, "无效的图片URL", null);
            }

            String urlImg = String.join("/", urlParts[urlParts.length - 3], 
                                              urlParts[urlParts.length - 2], 
                                              urlParts[urlParts.length - 1]);
            String url = DEL_PATH + "img/" + urlImg;

            File fileToDelete = new File(url);
            if (!fileToDelete.exists()) {
                return new Response(404, "图片不存在", imageUrl);
            }

            if (fileToDelete.delete()) {
                return new Response(200, "删除成功", imageUrl);
            } else {
                return new Response(401, "删除失败", imageUrl);
            }

        } catch (Exception e) {
            return new Response(401, "删除失败: " + e.getMessage(), null);
        }
    }
}
