package book.book.domain.readingdiary.entity;

import book.book.common.BaseEntity;
import book.book.domain.uploadfile.dto.UploadFileDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "READING_DIARY")
@Getter
@Setter
@NoArgsConstructor
public class ReadingDiary extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // H2 AUTO_INCREMENT 대응
    @Column(name = "DIARY_ID")
    private Long diaryId;

    @Column(name = "TITLE", nullable = false, length = 300)
    private String title;

    @Column(name = "AUTHOR", nullable = false, length = 200)
    private String author;

    // DATE
    @Column(name = "READ_DATE", nullable = false)
    private LocalDate readDate;

    // DECIMAL(2,1)
    @Column(name = "RATING", precision = 2, scale = 1)
    private BigDecimal rating;

    @Column(name = "ONE_LINE", length = 255)
    private String oneLine;

    @Column(name = "CONTENT", columnDefinition = "TEXT")
    private String content;

    @Column(name = "attachment_json", columnDefinition = "TEXT")
    @Comment("첨부파일 JSON 리스트")
    @Convert(converter = UploadFileDto.UploadFileDtoListConverter.class)
    private List<UploadFileDto> attachmentJson;
}
