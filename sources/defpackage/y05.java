package defpackage;
public final class y05 implements Runnable {
    public final byte a;
    public final a15 b;
    public final boolean c;

    public y05(a15 a15Var, boolean z, byte b) {
        this.a = b;
        this.b = a15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a15 a15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a15Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    a15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
