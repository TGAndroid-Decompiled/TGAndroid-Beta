package defpackage;
public abstract class xef {
    public static ubf a;

    public static synchronized cef a(hdf hdfVar) {
        cef cefVar;
        synchronized (xef.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 1);
                a = ubfVar;
            }
            cefVar = (cef) ubfVar.c(hdfVar);
        }
        return cefVar;
    }

    public abstract void b(Exception exc);
}
