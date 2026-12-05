package defpackage;
public final class zp1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final bw1 c;
    public final boolean d;

    public zp1(int i, bw1 bw1Var, boolean z) {
        this.b = i;
        this.c = bw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        bw1 bw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                bw1Var.hd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    bw1Var.ja();
                    bw1Var.Dc();
                }
                xq2.f(c41.b0(bw1Var), b2, z);
                return;
        }
    }

    public zp1(bw1 bw1Var, boolean z, int i) {
        this.c = bw1Var;
        this.d = z;
        this.b = i;
    }
}
