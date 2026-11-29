package defpackage;
public abstract class zmf {
    public static x6f a;

    public static synchronized rmf a(fmf fmfVar) {
        rmf rmfVar;
        synchronized (zmf.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 4);
                a = x6fVar;
            }
            rmfVar = (rmf) x6fVar.c(fmfVar);
        }
        return rmfVar;
    }

    public static synchronized rmf b() {
        rmf a2;
        synchronized (zmf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
