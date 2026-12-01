package defpackage;
public abstract class xje {
    public static final void a(qy2 qy2Var, Throwable th) {
        try {
            dk dkVar = (dk) qy2Var.get(pi5.b);
            if (dkVar != null) {
                dkVar.c(th);
            } else {
                sje.a(qy2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                eqe.a(runtimeException, th);
                th = runtimeException;
            }
            sje.a(qy2Var, th);
        }
    }
}
