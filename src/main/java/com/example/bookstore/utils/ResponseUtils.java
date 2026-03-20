//package com.example.bookstore.utils;
//
//import jakarta.persistence.EntityNotFoundException;
//import org.springframework.data.domain.Page;
//import org.springframework.http.ResponseEntity;
//
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//public class ResponseUtils {
//    public static ResponseEntity handlerSuccess(BaseResponse baseResponse) {
//        return ResponseEntity.ok(baseResponse);
//    }
//
//    public static ResponseEntity handlerSuccess(Page pageResponse) {
//        return ResponseEntity.ok(new BaseResponse.builder().success(new PageResponse(pageResponse)).build());
//    }
//
//    public static ResponseEntity handlerSuccess(Object payload, Class dto) {
//        if (dto != null) {
//            return ResponseEntity.ok(new BaseResponse.builder().success(MapperUtils.map(payload, dto)).build());
//        } else {
//            return handlerSuccess(payload);
//        }
//    }
//
//    public static ResponseEntity handlerSuccess(List payload, Class dto) {
//        if (dto != null) {
//            return ResponseEntity.ok(new BaseResponse.builder().success(MapperUtils.map(payload, dto)).build());
//        } else {
//            return handlerSuccess(payload);
//        }
//    }
//
//
//    public static ResponseEntity handlerSuccess(Page pageResponse, Class dto) {
//        if (dto != null) {
//            return ResponseEntity.ok(new BaseResponse.builder().success(new PageResponse(pageResponse, dto)).build());
//        } else {
//            return handlerSuccess(pageResponse);
//        }
//    }
//    public static ResponseEntity handlerException(Throwable exception) {
//
//        if (exception instanceof BusinessException) {
//            return handleBusinessException((BusinessException) exception);
////        } else if (exception instanceof HttpClientErrorException) {
////            return handleHttpClientErrorException((HttpClientErrorException) exception);
//        } else if (exception instanceof EntityNotFoundException) {
//            return entityNotFoundException((EntityNotFoundException) exception);
//        } else {
//            return ResponseEntity.internalServerError().body(new BaseResponse(false, exception.getMessage()));
//        }
//    }
//
//    public static ResponseEntity handleValidationException(ValidationException exception) {
//        boolean hasArgs = (exception.getArgs() != null && exception.getArgs().length > 0);
//        BaseResponse baseResponse = new BaseResponse.builder()
//                .error(BaseState.ResponseCode.INVALID.getCode())
//                .message(!hasArgs ? MessageContext.getMessage(exception.getMessage())
//                        : MessageContext.getMessage(exception.getMessage(), exception.getArgs()))
//                .build();
//        return ResponseEntity.badRequest().body(baseResponse);
//    }
//
//    public static ResponseEntity handleConstraintViolationException(ConstraintViolationException constraintViolationException) {
//        Map<String, Object> mapper = new ConcurrentHashMap<>();
//        constraintViolationException.getConstraintViolations().forEach(constraintViolation -> {
//            String field = constraintViolation.getPropertyPath().toString();
//            String tmp = MessageContext.getMessage(constraintViolation.getMessageTemplate());
//            mapper.put(field, tmp);
//        });
//        BaseResponse baseResponse = new BaseResponse.builder()
//                .error(BaseState.ResponseCode.INVALID.getCode())
//                .data(mapper)
//                .build();
//        return ResponseEntity.badRequest().body(baseResponse);
//    }
//
//    public static ResponseEntity handleValidationException(Object payload) {
//        BaseResponse baseResponse = new BaseResponse.builder().error(BaseState.ResponseCode.INVALID.getCode()).data(payload).build();
//        return ResponseEntity.badRequest().body(baseResponse);
//    }
//
//    public static ResponseEntity handleBusinessException(BusinessException exception) {
//        exception.printStackTrace();
//        boolean hasArgs = (exception.getArgs() != null && exception.getArgs().length > 0);
//        String message = exception.getMessage();
//        if(hasArgs){
//            message = MessageContext.getMessage(message, exception.getArgs());
//        }else{
//            message = MessageContext.getMessage(message);
//        }
//
//        BaseResponse baseResponse = new BaseResponse.builder()
//                .error(getBusinessCode(exception))
//                .message(message)
//                .title(BaseState.getTitle(exception.getTitle()))
//                .build();
//        return ResponseEntity.badRequest().body(baseResponse);
//    }
//
//    private static String getBusinessCode(BusinessException businessException) {
//        String code = businessException.getCode();
//        GlobalExceptionHandler globalExceptionHandler = StaticContextAccessor.getBean(GlobalExceptionHandler.class);
//        StringBuffer buffer = new StringBuffer();
//        buffer.append(globalExceptionHandler.getPrefix());
//        buffer.append(globalExceptionHandler.getSeparate());
//        if (!code.startsWith(buffer.toString())) {
//            buffer.append(code);
//            code = buffer.toString();
//        }
//        return code;
//    }
//}
