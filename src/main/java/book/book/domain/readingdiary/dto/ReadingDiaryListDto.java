package book.book.domain.readingdiary.dto;

import book.book.domain.readingdiary.entity.ReadingDiary;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class ReadingDiaryListDto {

    private final Long diaryId;
    private final String title;
    private final String author;
    private final LocalDate readDate;
    private final BigDecimal rating;
    private final String oneLine;
    private final LocalDateTime createdAt;

    public ReadingDiaryListDto(ReadingDiary diary) {
        this.diaryId = diary.getDiaryId();
        this.title = diary.getTitle();
        this.author = diary.getAuthor();
        this.readDate = diary.getReadDate();
        this.rating = diary.getRating();
        this.oneLine = diary.getOneLine();
        this.createdAt = diary.getCreatedAt();
    }
}
