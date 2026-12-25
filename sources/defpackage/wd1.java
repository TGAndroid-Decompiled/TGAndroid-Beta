package defpackage;
public final class wd1 implements q15 {
    public final byte a;
    public final Object b;

    public wd1(ix7 ix7Var, hx7 hx7Var) {
        this.a = (byte) 1;
        this.b = ix7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                i23 i23Var = (i23) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return etcVar;
            case 1:
                ix7 ix7Var = (ix7) obj4;
                Throwable th = (Throwable) obj;
                etc etcVar2 = (etc) obj2;
                i23 i23Var2 = (i23) obj3;
                ix7.h.set(ix7Var, null);
                ix7Var.f(null);
                return etcVar;
            default:
                Throwable th2 = (Throwable) obj;
                etc etcVar3 = (etc) obj2;
                i23 i23Var3 = (i23) obj3;
                ((xla) obj4).b();
                return etcVar;
        }
    }

    public wd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
