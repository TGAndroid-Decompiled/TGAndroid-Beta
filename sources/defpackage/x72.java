package defpackage;
public final class x72 implements Runnable {
    public final byte a;
    public final t82 b;
    public final int c;

    public x72(t82 t82Var, int i, byte b) {
        this.a = b;
        this.b = t82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.v0(i, null);
                return;
            case 1:
                t82Var.r0(i);
                return;
            default:
                t82Var.v0(i, null);
                return;
        }
    }
}
