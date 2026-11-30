package defpackage;
public final class wa1 implements ht4 {
    public final byte a;
    public final Object b;

    public wa1(hl7 hl7Var, gl7 gl7Var) {
        this.a = (byte) 1;
        this.b = hl7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                vx2 vx2Var = (vx2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return xbcVar;
            case 1:
                hl7 hl7Var = (hl7) obj4;
                Throwable th = (Throwable) obj;
                xbc xbcVar2 = (xbc) obj2;
                vx2 vx2Var2 = (vx2) obj3;
                hl7.h.set(hl7Var, null);
                hl7Var.f(null);
                return xbcVar;
            default:
                Throwable th2 = (Throwable) obj;
                xbc xbcVar3 = (xbc) obj2;
                vx2 vx2Var3 = (vx2) obj3;
                ((v6a) obj4).b();
                return xbcVar;
        }
    }

    public wa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
