package defpackage;
public abstract class zxa {
    public static final int a = 0;

    static {
        Object il9Var;
        Object il9Var2;
        Exception exc = new Exception();
        String simpleName = ecd.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            il9Var = tg0.class.getCanonicalName();
        } catch (Throwable th) {
            il9Var = new il9(th);
        }
        if (jl9.a(il9Var) != null) {
            il9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) il9Var;
        try {
            il9Var2 = zxa.class.getCanonicalName();
        } catch (Throwable th2) {
            il9Var2 = new il9(th2);
        }
        if (jl9.a(il9Var2) != null) {
            il9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) il9Var2;
    }
}
