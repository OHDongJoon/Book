package book.book.domain.uploadfile.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class UploadFileDto {

    private Long id;

    private String uuid;

    private String uploadName;

    private String originalName;

    private String extension;

    private String path;

    private String realUrl;

    private Long size;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime regDate;


    @Converter
    public static class UploadFileDtoConverter implements AttributeConverter<UploadFileDto, String> {

        private final ObjectMapper objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        @Override
        public String convertToDatabaseColumn(UploadFileDto attribute) {
            if (attribute == null) return null;

            try {
                return objectMapper.writeValueAsString(attribute);
            } catch (JsonProcessingException e) {
                return null;
            }
        }

        @Override
        public UploadFileDto convertToEntityAttribute(String dbData) {
            if (dbData == null) return null;

            try {
                return objectMapper.readValue(dbData, new com.fasterxml.jackson.core.type.TypeReference<>() {});
            } catch (IOException e) {
                return null;
            }
        }

    }

    @Converter
    public static class UploadFileDtoListConverter implements AttributeConverter<List<UploadFileDto>, String> {

        private final ObjectMapper objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        @Override
        public String convertToDatabaseColumn(List<UploadFileDto> attribute) {
            if (attribute == null) return "[]";

            try {
                return objectMapper.writeValueAsString(attribute);
            } catch (JsonProcessingException e) {
                return "[]";
            }
        }

        @Override
        public List<UploadFileDto> convertToEntityAttribute(String dbData) {
            if (dbData == null) return new ArrayList<>();

            try {
                return objectMapper.readValue(dbData, new TypeReference<>() {});
            } catch (IOException e) {
                return new ArrayList<>();
            }
        }

    }

}
