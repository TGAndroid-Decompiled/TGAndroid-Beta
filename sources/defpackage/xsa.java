package defpackage;
public abstract class xsa {
    public static final int a = 0;

    static {
        Object qg9Var;
        Object qg9Var2;
        Exception exc = new Exception();
        String simpleName = p6d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            qg9Var = qf0.class.getCanonicalName();
        } catch (Throwable th) {
            qg9Var = new qg9(th);
        }
        if (rg9.a(qg9Var) != null) {
            qg9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) qg9Var;
        try {
            qg9Var2 = xsa.class.getCanonicalName();
        } catch (Throwable th2) {
            qg9Var2 = new qg9(th2);
        }
        if (rg9.a(qg9Var2) != null) {
            qg9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) qg9Var2;
    }
}
