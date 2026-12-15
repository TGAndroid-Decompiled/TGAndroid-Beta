package defpackage;
public final class xh6 implements Runnable {
    public final byte a;
    public final ii6 b;
    public final int c;

    public xh6(ii6 ii6Var, int i, byte b) {
        this.a = b;
        this.b = ii6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ii6 ii6Var = this.b;
        switch (b) {
            case 0:
                ii6Var.P = false;
                ii6Var.j(i);
                return;
            case 1:
                ii6Var.P = false;
                ii6Var.j(i);
                return;
            case 2:
                ii6Var.Z0(i, null, true, null);
                return;
            default:
                ii6Var.Z0(i, null, true, null);
                return;
        }
    }
}
