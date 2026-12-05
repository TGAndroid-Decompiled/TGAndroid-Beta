package defpackage;
public abstract class wrf {
    public static ubf a;

    public static synchronized orf a(crf crfVar) {
        orf orfVar;
        synchronized (wrf.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 4);
                a = ubfVar;
            }
            orfVar = (orf) ubfVar.c(crfVar);
        }
        return orfVar;
    }

    public static synchronized orf b() {
        orf a2;
        synchronized (wrf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
