package defpackage;
public final class z08 implements ru3 {
    public final byte a;
    public final b28 b;
    public final boolean c;

    public z08(b28 b28Var, boolean z, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = z;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                l18 l18Var = b28Var.q1;
                if (mvaVar == b28Var.w1) {
                    b28Var.w1 = null;
                    if (!z2) {
                        l18Var.setVisibility(8);
                        zb8.e(b28Var.z1).g();
                        l18Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                v08 v08Var = b28Var.g1;
                if (mvaVar == b28Var.p1) {
                    b28Var.p1 = null;
                    if (!z2) {
                        v08Var.setVisibility(8);
                    }
                    v08Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
