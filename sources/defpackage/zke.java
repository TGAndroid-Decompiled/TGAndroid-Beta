package defpackage;
public abstract class zke {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            lk lkVar = (lk) jz2Var.get(jj5.b);
            if (lkVar != null) {
                lkVar.c(th);
            } else {
                uke.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                gre.a(runtimeException, th);
                th = runtimeException;
            }
            uke.a(jz2Var, th);
        }
    }
}
