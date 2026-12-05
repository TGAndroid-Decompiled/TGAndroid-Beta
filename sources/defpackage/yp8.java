package defpackage;
public final class yp8 implements Runnable {
    public final byte a;
    public final bq8 b;

    public yp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                bq8Var.a(true);
                return;
            default:
                bq8Var.d();
                return;
        }
    }
}
