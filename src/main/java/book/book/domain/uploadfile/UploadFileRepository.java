package book.book.domain.uploadfile;


import book.book.common.YN;
import book.book.domain.uploadfile.entity.UploadFile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UploadFileRepository extends JpaRepository<UploadFile, Long> {

    Optional<UploadFile> findTopByUuidAndDelYn(@Param("uuid") String uuid, @Param("delYn") YN delYn);

    default Optional<UploadFile> findByUUID(String uuid) {
        return findTopByUuidAndDelYn(uuid, YN.N);
    }

}
