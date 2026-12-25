package defpackage;
public final class yr1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final wx1 c;
    public final boolean d;

    public yr1(int i, wx1 wx1Var, boolean z) {
        this.b = i;
        this.c = wx1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        wx1 wx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                wx1Var.vd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    wx1Var.ra();
                    wx1Var.Qc();
                }
                xt2.f(b61.b0(wx1Var), b2, z);
                return;
        }
    }

    public yr1(wx1 wx1Var, boolean z, int i) {
        this.c = wx1Var;
        this.d = z;
        this.b = i;
    }
}
