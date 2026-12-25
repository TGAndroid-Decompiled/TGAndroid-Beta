package defpackage;
public final class yx0 implements cxc {
    public final byte a;
    public final r04 b;

    public yx0(r04 r04Var, byte b) {
        this.a = b;
        this.b = r04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                cn.x1(r04Var);
                cn.h3((Runnable) obj, 80L);
                return;
            default:
                r04Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
