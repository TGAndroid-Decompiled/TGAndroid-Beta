package defpackage;
public abstract class z7b {
    public static final int a = 0;

    static {
        Object cu9Var;
        Object cu9Var2;
        Exception exc = new Exception();
        String simpleName = gpd.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            cu9Var = jh0.class.getCanonicalName();
        } catch (Throwable th) {
            cu9Var = new cu9(th);
        }
        if (du9.a(cu9Var) != null) {
            cu9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) cu9Var;
        try {
            cu9Var2 = z7b.class.getCanonicalName();
        } catch (Throwable th2) {
            cu9Var2 = new cu9(th2);
        }
        if (du9.a(cu9Var2) != null) {
            cu9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) cu9Var2;
    }
}
