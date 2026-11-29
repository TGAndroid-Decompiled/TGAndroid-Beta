package defpackage;
public final class wb1 implements mt4 {
    public final byte a;
    public final Object b;

    public wb1(cm7 cm7Var, bm7 bm7Var) {
        this.a = (byte) 1;
        this.b = cm7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                sy2 sy2Var = (sy2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return iccVar;
            case 1:
                cm7 cm7Var = (cm7) obj4;
                Throwable th = (Throwable) obj;
                icc iccVar2 = (icc) obj2;
                sy2 sy2Var2 = (sy2) obj3;
                cm7.h.set(cm7Var, null);
                cm7Var.f(null);
                return iccVar;
            default:
                Throwable th2 = (Throwable) obj;
                icc iccVar3 = (icc) obj2;
                sy2 sy2Var3 = (sy2) obj3;
                ((c7a) obj4).b();
                return iccVar;
        }
    }

    public wb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
