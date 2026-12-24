package defpackage;
public final class y92 implements Runnable {
    public final byte a;
    public final va2 b;
    public final int c;

    public y92(va2 va2Var, int i, byte b) {
        this.a = b;
        this.b = va2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.w0(i, null);
                return;
            case 1:
                va2Var.r0(i);
                return;
            default:
                va2Var.w0(i, null);
                return;
        }
    }
}
