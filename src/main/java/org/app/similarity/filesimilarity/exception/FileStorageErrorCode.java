package org.app.similarity.filesimilarity.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.app.similarity.core.exception.ErrorCode;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;

@Getter
@RequiredArgsConstructor
public enum FileStorageErrorCode implements ErrorCode {
  FILE_EMPTY("ERR_FILE_EMPTY", "error.file.empty", BAD_REQUEST),
  INVALID_FILE_TYPE("ERR_INVALID_FILE_TYPE", "error.file.invalid.type", BAD_REQUEST),
  FILE_NOT_FOUND("ERR_FILE_NOT_FOUND", "error.file.not.found", NOT_FOUND),
  FILE_TOO_LARGE("ERR_FILE_TOO_LARGE", "error.file.too.large", BAD_REQUEST),

  UPLOAD_FILE_FAILED("ERR_UPLOAD_FILE_FAILED", "error.upload.file", BAD_REQUEST),
  FILE_READ_ERROR("ERR_FILE_READ_ERROR", "error.file.read", BAD_REQUEST);

  private final String code;
  private final String messageKey;
  private final HttpStatus httpStatus;
}
