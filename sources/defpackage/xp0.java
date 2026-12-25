package defpackage;
public final class xp0 implements Runnable {
    public final byte a;
    public final bq0 b;

    public xp0(bq0 bq0Var, byte b) {
        this.a = b;
        this.b = bq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bq0 bq0Var = this.b;
        switch (b) {
            case 0:
                bq0Var.dismiss();
                return;
            default:
                bq0Var.onBackPressed();
                return;
        }
    }
}
