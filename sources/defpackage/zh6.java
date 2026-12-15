package defpackage;
public final class zh6 implements Runnable {
    public final byte a;
    public final ki6 b;
    public final int c;

    public zh6(ki6 ki6Var, int i, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                ki6Var.P = false;
                ki6Var.j(i);
                return;
            case 1:
                ki6Var.P = false;
                ki6Var.j(i);
                return;
            case 2:
                ki6Var.Z0(i, null, true, null);
                return;
            default:
                ki6Var.Z0(i, null, true, null);
                return;
        }
    }
}
