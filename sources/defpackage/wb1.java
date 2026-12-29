package defpackage;
public final class wb1 implements gw3 {
    public final byte a;
    public final cc1 b;

    public wb1(cc1 cc1Var, byte b) {
        this.a = b;
        this.b = cc1Var;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        cc1 cc1Var = this.b;
        switch (b) {
            case 0:
                if (cc1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                cc1Var.g0 = f3;
                cc1Var.fragmentView.invalidate();
                return;
            default:
                cc1Var.J = f / 500.0f;
                cc1Var.fragmentView.invalidate();
                return;
        }
    }
}
