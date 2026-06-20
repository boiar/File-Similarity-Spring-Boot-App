package org.app.similarity.filesimilarity.exception;


import org.app.similarity.core.exception.BaseException;

public class FileStorageException extends BaseException {

  public FileStorageException(FileStorageErrorCode errorCode) {
    super(errorCode);
  }

  public FileStorageException(FileStorageErrorCode errorCode, Object... args) {
    super(errorCode, args);
  }
}
