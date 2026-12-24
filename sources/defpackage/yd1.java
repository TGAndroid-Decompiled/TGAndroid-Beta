package defpackage;
public final class yd1 implements s15 {
    public final byte a;
    public final Object b;

    public yd1(wx7 wx7Var, vx7 vx7Var) {
        this.a = (byte) 1;
        this.b = wx7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                k23 k23Var = (k23) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return nucVar;
            case 1:
                wx7 wx7Var = (wx7) obj4;
                Throwable th = (Throwable) obj;
                nuc nucVar2 = (nuc) obj2;
                k23 k23Var2 = (k23) obj3;
                wx7.h.set(wx7Var, null);
                wx7Var.f(null);
                return nucVar;
            default:
                Throwable th2 = (Throwable) obj;
                nuc nucVar3 = (nuc) obj2;
                k23 k23Var3 = (k23) obj3;
                ((xma) obj4).b();
                return nucVar;
        }
    }

    public yd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
