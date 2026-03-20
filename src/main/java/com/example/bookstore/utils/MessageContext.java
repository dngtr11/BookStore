package com.example.bookstore.utils;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.context.support.StaticMessageSource;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
@Slf4j
public class MessageContext {
    private static MessageContext instance;
    private static final String BUNDLE_NAME = "language/message";
    private static final String LIBRARY_BUNDLE_NAME = "message";
    private ResourceBundleMessageSource fileResourceSource = new ResourceBundleMessageSource();
    private StaticMessageSource messageSource = new StaticMessageSource();
    private Map<Locale, Set<String>> localeCompanies = new ConcurrentHashMap<>();

    private static final String COMPANY_KEY = "cid";
    private static final String SEPARATE_KEY = ".";

    public MessageContext() {
        fileResourceSource.setBasenames(BUNDLE_NAME, LIBRARY_BUNDLE_NAME);
        fileResourceSource.setDefaultEncoding("UTF-8");
        messageSource.setParentMessageSource(fileResourceSource);
    }

    public Map<Locale, Set<String>> getLocaleCompanies() {
        return localeCompanies;
    }

    public static void register(String tag, Map<String, String> language) {
        Locale locale = Locale.forLanguageTag(tag);
        getInstance().localeCompanies.put(locale, language.keySet());
        getInstance().messageSource.addMessages(language, locale);
        getInstance().messageSource.setParentMessageSource(getInstance().fileResourceSource);
    }

    public static void register(Map<String, Map<String, String>> languages) {
        languages.forEach((tag, language) -> {
            register(tag, language);
        });
    }

    public static MessageContext getInstance() {
        if (instance == null) {
            instance = new MessageContext();
        }
        return instance;
    }

    public static String getMessage(String key) {
        return getMessage(key, null, LocaleContextHolder.getLocale());
    }

    public static HttpServletRequest getRequest() {
        try {
            RequestAttributes attribs = RequestContextHolder.getRequestAttributes();
            if (attribs != null) {
                HttpServletRequest request = ((ServletRequestAttributes) attribs).getRequest();
                return request;
            }
        } catch (Exception ex) {
            log.error("get request error", ex);
        }
        return null;
    }

    public static String getMessage(String key, Object[] args) {
        return getMessage(key, args, LocaleContextHolder.getLocale());
    }

    public static String getMessage(String key, Locale locale) {
        return getMessage(key, null, locale);
    }


    public static String getMessage(String key, Object[] args, Locale locale) {
        try {
            String cid = getRequest().getHeader(COMPANY_KEY);
            if (cid != null) {
                StringBuffer code = new StringBuffer();
                code.append(cid).append(SEPARATE_KEY).append(key);
                Set<String> keys = getInstance().getLocaleCompanies().get(locale == null ? LocaleContextHolder.getLocale() : locale);
                if (keys != null && keys.contains(code.toString())) {
                    key = code.toString();
                }
            }
            if (getInstance().getMessageSource() != null) {
                return getInstance().getMessageSource().getMessage(key, args, locale);
            }
        } catch (Exception ex) {
            return key;
        }
        return key;
    }

    public StaticMessageSource getMessageSource() {
        return messageSource;
    }
}
