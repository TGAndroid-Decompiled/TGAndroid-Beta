package defpackage;
public final class zx0 implements kyc {
    public final byte a;
    public final t04 b;

    public zx0(t04 t04Var, byte b) {
        this.a = b;
        this.b = t04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t04 t04Var = this.b;
        switch (b) {
            case 0:
                cn.x1(t04Var);
                cn.h3((Runnable) obj, 80L);
                return;
            default:
                t04Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
