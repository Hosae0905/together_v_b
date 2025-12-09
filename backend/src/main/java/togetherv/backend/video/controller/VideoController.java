package togetherv.backend.video.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
@RequestMapping("/togetherv/v1")
public class VideoController {

    // TODO: 비디오 업로드 기능 구현

    /**
     * 파일 업로드 기능
     * 프론트에서 영상 파일(mp4)을 보내주면 해당 파일을 받아서 인코딩 진행 후 DB에 저장
     *
     * [추가적으로 진행할 사항]
     * - 프론트에서 영상 파일을 받아 해당 파일 정보를 log로 찍어보기
     * - ffmpeg 프레임워크를 적용해보기
     * - 영상 파일을 인코딩하여 DB에 저장하기
     */
    @PostMapping("/upload")
    public void postUploadVideo(@RequestPart MultipartFile uploadFile) {
        log.info("API 조회 성공");
        String originalFilename = uploadFile.getOriginalFilename();
        log.info("파일 이름 = {}", originalFilename);
    }
}
