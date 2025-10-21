package com.example.weepe_service.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.Uploader;
import com.cloudinary.Url;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CloudinaryServiceTest {

    @Mock
    private Cloudinary cloudinary;

    @Mock
    private Uploader uploader;

    @Mock
    private Url url;

    @InjectMocks
    private CloudinaryService cloudinaryService;

    @BeforeEach
    void setUp() {
        // Mock the chained calls
        when(cloudinary.uploader()).thenReturn(uploader);
        when(cloudinary.url()).thenReturn(url);
        when(url.secure(true)).thenReturn(url);
        when(url.resourceType(anyString())).thenReturn(url);
        when(url.format(anyString())).thenReturn(url);
        when(url.transformation(any())).thenReturn(url);
    }

    @Test
    @DisplayName("Test logoBrand - Success")
    void logoBrand_shouldReturnSecureUrl_whenUploadIsSuccessful() throws IOException {
        // Arrange
        MockMultipartFile logoFile = new MockMultipartFile("file", "test.jpg", "image/jpeg", "test data".getBytes());
        String publicId = "brands/some_public_id";
        String finalUrl = "https://res.cloudinary.com/demo/image/upload/w_300,h_200,c_fill,g_auto/f_webp/" + publicId + ".webp";

        Map<String, String> uploadResult = Map.of("public_id", publicId);

        when(uploader.upload(any(byte[].class), anyMap())).thenReturn(uploadResult);
        when(url.generate(publicId)).thenReturn(finalUrl);

        // Act
        String resultUrl = cloudinaryService.logoBrand(logoFile);

        // Assert
        assertNotNull(resultUrl);
        assertEquals(finalUrl, resultUrl);
        verify(uploader, times(1)).upload(any(byte[].class), anyMap());
        verify(url, times(1)).generate(publicId);
    }

    @Test
    @DisplayName("Test logoBrand - Throws exception for null file")
    void logoBrand_shouldThrowIllegalArgumentException_whenFileIsNull() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            cloudinaryService.logoBrand(null);
        });
    }

    @Test
    @DisplayName("Test logoBrand - Throws exception for empty file")
    void logoBrand_shouldThrowIllegalArgumentException_whenFileIsEmpty() {
        // Arrange
        MockMultipartFile emptyFile = new MockMultipartFile("file", "test.jpg", "image/jpeg", new byte[0]);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            cloudinaryService.logoBrand(emptyFile);
        });
    }

    @Test
    @DisplayName("Test deleteImageByUrl - Success")
    void deleteImageByUrl_shouldCallDestroy_whenUrlIsValid() throws IOException {
        // Arrange
        String imageUrl = "https://res.cloudinary.com/demo/image/upload/v123456789/brands/my_image.webp";
        String publicId = "brands/my_image";
        when(uploader.destroy(eq(publicId), anyMap())).thenReturn(Map.of("result", "ok"));

        // Act
        cloudinaryService.deleteImageByUrl(imageUrl);

        // Assert
        verify(uploader, times(1)).destroy(eq(publicId), anyMap());
    }

    @Test
    @DisplayName("Test deleteImageByUrl - Does not call destroy for invalid URL")
    void deleteImageByUrl_shouldNotCallDestroy_whenUrlIsInvalid() throws IOException {
        // Arrange
        String invalidUrl = "http://invalid-url.com/image.jpg";

        // Act
        cloudinaryService.deleteImageByUrl(invalidUrl);

        // Assert
        verify(uploader, never()).destroy(anyString(), anyMap());
    }
}
