package book.book.domain.uploadfile.entity;


import book.book.common.BaseEntity;
import book.book.common.YN;
import book.book.domain.uploadfile.dto.UploadFileDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Comment;

@Entity
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
@Table(name = "upload_file")
public class UploadFile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "upload_file_id")
    @Comment("파일 일련번호")
    private Long id;

    @Comment("파일 UUID")
    private String uuid;

    @Comment("파일 저장된 이름")
    private String uploadName;

    @Comment("파일 원본 이름")
    private String originalName;

    @Comment("파일 확장자 (. 제외)")
    private String extension;

    @Comment("파일 경로")
    private String path;

    @Comment("실제 URL")
    private String realUrl;

    @Comment("s3 URL")
    @Column(name = "s3_url")
    private String s3Url;

    @Column(name = "file_size")
    @Comment("파일 크기")
    private Long size;

    @Comment("업로드 파일의 출처")
    private String source;

    @Comment("표시 여부")
    private YN viewYn;


    public void setViewYn(YN viewYn) {
        this.viewYn = viewYn;
    }

    public UploadFileDto toDto() {
        return new UploadFileDto(
                this.id,
                this.uuid,
                this.uploadName,
                this.originalName,
                this.extension,
                this.path,
                this.realUrl,
                this.size,
                this.createdAt
        );
    }

}
