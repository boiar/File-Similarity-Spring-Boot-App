package org.app.similarity.core.lang;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LocaleHelper {

  private final MessageSource messageSource;

  public String get(String key) {
    return get(key, null, key);
  }

  public String get(String key, Object[] args) {
    return get(key, args, key);
  }

  public String get(
          String key,
          Object[] args,
          String defaultMessage
  ) {

    return messageSource.getMessage(
            key,
            args,
            defaultMessage,
            LocaleContextHolder.getLocale()
    );
  }
}
