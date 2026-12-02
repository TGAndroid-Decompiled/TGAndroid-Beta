package defpackage;
public final class z05 implements Runnable {
    public final byte a;
    public final b15 b;
    public final boolean c;

    public z05(b15 b15Var, boolean z, byte b) {
        this.a = b;
        this.b = b15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b15Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    b15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
