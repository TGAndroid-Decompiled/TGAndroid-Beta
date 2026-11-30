package defpackage;
public final class wa1 implements mt4 {
    public final byte a;
    public final Object b;

    public wa1(jm7 jm7Var, im7 im7Var) {
        this.a = (byte) 1;
        this.b = jm7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                xx2 xx2Var = (xx2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return edcVar;
            case 1:
                jm7 jm7Var = (jm7) obj4;
                Throwable th = (Throwable) obj;
                edc edcVar2 = (edc) obj2;
                xx2 xx2Var2 = (xx2) obj3;
                jm7.h.set(jm7Var, null);
                jm7Var.f(null);
                return edcVar;
            default:
                Throwable th2 = (Throwable) obj;
                edc edcVar3 = (edc) obj2;
                xx2 xx2Var3 = (xx2) obj3;
                ((c8a) obj4).b();
                return edcVar;
        }
    }

    public wa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
