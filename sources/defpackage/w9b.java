package defpackage;
public abstract class w9b {
    public static final int a = 0;

    static {
        Object tv9Var;
        Object tv9Var2;
        Exception exc = new Exception();
        String simpleName = vrd.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            tv9Var = ki0.class.getCanonicalName();
        } catch (Throwable th) {
            tv9Var = new tv9(th);
        }
        if (uv9.a(tv9Var) != null) {
            tv9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) tv9Var;
        try {
            tv9Var2 = w9b.class.getCanonicalName();
        } catch (Throwable th2) {
            tv9Var2 = new tv9(th2);
        }
        if (uv9.a(tv9Var2) != null) {
            tv9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) tv9Var2;
    }
}
