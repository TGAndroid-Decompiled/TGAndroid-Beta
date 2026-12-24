package defpackage;
public final class we1 implements Runnable {
    public final byte a;
    public final xe1 b;
    public final boolean c;

    public we1(xe1 xe1Var, boolean z, byte b) {
        this.a = b;
        this.b = xe1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xe1 xe1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xe1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    xe1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
