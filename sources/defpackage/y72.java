package defpackage;
public final class y72 implements Runnable {
    public final byte a;
    public final v82 b;
    public final int c;

    public y72(v82 v82Var, int i, byte b) {
        this.a = b;
        this.b = v82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.v0(i, null);
                return;
            case 1:
                v82Var.r0(i);
                return;
            default:
                v82Var.v0(i, null);
                return;
        }
    }
}
