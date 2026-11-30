package defpackage;
public final class yx7 implements zs3 {
    public final byte a;
    public final az7 b;
    public final boolean c;

    public yx7(az7 az7Var, boolean z, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = z;
    }

    @Override
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                ky7 ky7Var = az7Var.g1;
                if (hsaVar == az7Var.m1) {
                    az7Var.m1 = null;
                    if (!z2) {
                        ky7Var.setVisibility(8);
                        y88.e(az7Var.p1).g();
                        ky7Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                ux7 ux7Var = az7Var.W0;
                if (hsaVar == az7Var.f1) {
                    az7Var.f1 = null;
                    if (!z2) {
                        ux7Var.setVisibility(8);
                    }
                    ux7Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
