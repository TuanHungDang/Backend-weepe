package com.example.weepe_service.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;

import lombok.RequiredArgsConstructor;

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
                            "resource_type", "image"
                    )
            );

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
                                    .gravity("auto")
                    )
                    .generate(publicId);

        } catch (IOException e) {
            throw new RuntimeException("Upload logo lên Cloudinary thất bại", e);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi không xác định khi upload Cloudinary", e);
        }
    }
}
