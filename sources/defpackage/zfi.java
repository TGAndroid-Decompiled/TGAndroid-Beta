package defpackage;
public abstract class zfi {
    public static z0i a;

    public static synchronized hfi a(kei keiVar) {
        hfi hfiVar;
        synchronized (zfi.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 3);
                a = z0iVar;
            }
            hfiVar = (hfi) z0iVar.c(keiVar);
        }
        return hfiVar;
    }
}
