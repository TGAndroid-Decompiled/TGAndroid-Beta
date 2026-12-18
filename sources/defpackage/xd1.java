package defpackage;
public final class xd1 implements Runnable {
    public final byte a;
    public final yd1 b;
    public final boolean c;

    public xd1(yd1 yd1Var, boolean z, byte b) {
        this.a = b;
        this.b = yd1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        yd1 yd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    yd1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    yd1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
