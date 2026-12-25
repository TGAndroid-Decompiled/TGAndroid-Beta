package defpackage;
public final class w92 implements Runnable {
    public final byte a;
    public final ta2 b;
    public final int c;

    public w92(ta2 ta2Var, int i, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.w0(i, null);
                return;
            case 1:
                ta2Var.r0(i);
                return;
            default:
                ta2Var.w0(i, null);
                return;
        }
    }
}
