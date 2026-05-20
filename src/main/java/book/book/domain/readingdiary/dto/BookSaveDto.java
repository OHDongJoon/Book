package book.book.domain.readingdiary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class BookSaveDto {

    private Long diaryId;

    @NotBlank(message = "제목을 입력해주세요.")
    private String title;

    @NotBlank(message = "저자를 입력해주세요.")
    private String author;

    @NotNull(message = "읽은 날짜를 입력해주세요.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate readDate;

    private BigDecimal rating;

    private String oneLine;

    private String content;

    private List<String> attachmentUuids = new ArrayList<>();
}
