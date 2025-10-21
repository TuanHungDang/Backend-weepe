package com.example.weepe_service.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CloudinaryService {
    private final Cloudinary cloudinary;

    public String logoBrand(MultipartFile logoFile) {
        if (logoFile == null || logoFile.isEmpty()) {
            throw new IllegalArgumentException("File logo is required");
        }

        try {
            Map<?, ?> result = cloudinary.uploader().upload(
                    logoFile.getBytes(),
                    ObjectUtils.asMap(
                            "folder", "brands",
                            "resource_type", "image"));

            Object publicIdObj = result.get("public_id");
            if (publicIdObj == null) {
                throw new IllegalStateException("No public_id returned from Cloudinary");
            }

            String publicId = publicIdObj.toString();

            return cloudinary.url()
                    .secure(true)
                    .resourceType("image")
                    .format("webp")
                    .transformation(
                            new Transformation()
                                    .width(300)
                                    .height(200)
                                    .crop("fill")
                                    .gravity("auto"))
                    .generate(publicId);

        } catch (IOException e) {
            throw new RuntimeException("Upload logo lên Cloudinary thất bại", e);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi không xác định khi upload Cloudinary", e);
        }
    }

    public void deleteImageByUrl(String imageUrl) throws IOException {
        String publicId = extractPublicIdFromUrl(imageUrl);
        if (publicId != null) {
            cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
            log.info("Đã xóa thành công file trên Cloudinary với public_id: {}", publicId);
        }
    }

    private String extractPublicIdFromUrl(String imageUrl) {
        try {
            int versionIndex = imageUrl.indexOf("/v");
            if (versionIndex == -1)
                return null;

            int startIndex = imageUrl.indexOf("/", versionIndex + 3); 
            if (startIndex == -1)
                return null;

            int endIndex = imageUrl.lastIndexOf(".");
            if (endIndex == -1)
                return null;

            return imageUrl.substring(startIndex + 1, endIndex);
        } catch (Exception e) {
            log.error("Không thể trích xuất public_id từ URL: {}", imageUrl, e);
            return null;
        }
    }
}
