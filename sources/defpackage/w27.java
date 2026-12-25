package defpackage;
public final class w27 implements Runnable {
    public final byte a;
    public final i57 b;
    public final boolean c;
    public final int d;

    public w27(i57 i57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.u0[z ? 1 : 0] = i;
                return;
            default:
                i57Var.A0[z ? 1 : 0] = false;
                i57Var.B0[z ? 1 : 0] = true;
                i57Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
