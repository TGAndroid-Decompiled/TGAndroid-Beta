package defpackage;
public final class yc1 implements Runnable {
    public final byte a;
    public final zc1 b;
    public final boolean c;

    public yc1(zc1 zc1Var, boolean z, byte b) {
        this.a = b;
        this.b = zc1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zc1 zc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    zc1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    zc1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
