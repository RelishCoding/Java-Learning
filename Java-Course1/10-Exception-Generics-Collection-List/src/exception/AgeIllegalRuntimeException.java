package exception;

/**
 * 自定义的运行时异常
 * 1、继承RuntimeException类
 * 2、重写RuntimeException的构造器
 * 3、哪里需要用这个异常返回，哪里就throw
 */
public class AgeIllegalRuntimeException extends RuntimeException {
    public AgeIllegalRuntimeException() {

    }

    public AgeIllegalRuntimeException(String message) {
        super(message);
    }
}
