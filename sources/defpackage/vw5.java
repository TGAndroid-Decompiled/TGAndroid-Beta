package defpackage;
public final class vw5 implements Runnable {
    public final byte a;
    public final xw5 b;
    public final rb8 c;

    public vw5(xw5 xw5Var, rb8 rb8Var, byte b) {
        this.a = b;
        this.b = xw5Var;
        this.c = rb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb8 rb8Var = this.c;
        xw5 xw5Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new vw5(xw5Var, rb8Var, (byte) 1));
                return;
            default:
                xw5Var.i = rb8Var.a;
                return;
        }
    }
}
