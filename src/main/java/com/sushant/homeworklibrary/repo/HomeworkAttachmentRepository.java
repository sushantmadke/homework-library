package com.sushant.homeworklibrary.repo;

import com.sushant.homeworklibrary.models.HomeworkAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HomeworkAttachmentRepository extends JpaRepository<HomeworkAttachment, Long> {
    Optional<HomeworkAttachment>
    findByFileNameAndHomework_HomeworkId(String fileName, Long homeworkId);

}
