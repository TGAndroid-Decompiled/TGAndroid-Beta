package defpackage;
public final class xl3 implements Runnable {
    public final byte a;
    public final bm3 b;

    public xl3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.X(false);
                return;
            default:
                bm3Var.O(true);
                return;
        }
    }
}
