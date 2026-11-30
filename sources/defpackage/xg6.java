package defpackage;
public final class xg6 implements Runnable {
    public final byte a = 1;
    public final ak6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public xg6(ak6 ak6Var, int i, boolean z, boolean z2) {
        this.b = ak6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.K1(z3, z2, z);
                return;
            default:
                boolean z4 = ak6Var.K;
                ak6Var.K = z3;
                ak6Var.K1(z2, z, true);
                ak6Var.K = z4;
                return;
        }
    }

    public xg6(ak6 ak6Var, boolean z, boolean z2, boolean z3) {
        this.b = ak6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
