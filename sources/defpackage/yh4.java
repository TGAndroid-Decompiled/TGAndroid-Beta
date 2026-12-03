package defpackage;
public final class yh4 implements Runnable {
    public final byte a;
    public final ai4 b;

    public yh4(ai4 ai4Var, byte b) {
        this.a = b;
        this.b = ai4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ai4 ai4Var = this.b;
        switch (b) {
            case 0:
                ai4Var.d();
                return;
            case 1:
                ai4Var.a();
                return;
            default:
                ai4Var.b(ai4Var.E);
                return;
        }
    }
}
