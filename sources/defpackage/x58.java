package defpackage;
public final class x58 implements Runnable {
    public final byte a;
    public final i68 b;

    public x58(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                if (i68Var.H) {
                    i68Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                i68Var.h();
                return;
            default:
                int i = i68.r0;
                i68Var.h();
                return;
        }
    }
}
