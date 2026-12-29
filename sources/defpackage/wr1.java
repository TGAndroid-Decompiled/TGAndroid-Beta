package defpackage;
public final class wr1 implements vm7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wr1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        u41 u41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = ((xr1) obj).b;
                if (i > 0 && yv1Var.getParentActivity() != null) {
                    v41 b0 = v41.b0(yv1Var);
                    if (this.b) {
                        u41Var = u41.K;
                    } else {
                        u41Var = u41.M;
                    }
                    b0.m(u41Var, i, 0, 0, yv1Var.Na).j();
                    return;
                }
                return;
            default:
                f51 f51Var = (f51) obj;
                yv1 yv1Var2 = ((xr1) f51Var.c).b;
                if (i >= 50) {
                    bxb bxbVar = yv1Var2.e;
                    k2d k2dVar = yv1Var2.f;
                    boolean z = this.b;
                    qk.r(yv1Var2, true, bxbVar, k2dVar, false, false, false, z, new md1(f51Var, z));
                    return;
                }
                yv1Var2.Sa(yv1Var2.w4, true);
                return;
        }
    }
}
