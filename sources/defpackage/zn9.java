package defpackage;
public final class zn9 implements Runnable {
    public final byte a;
    public final dp9 b;
    public final de9 c;

    public zn9(dp9 dp9Var, de9 de9Var, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = de9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de9 de9Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                dp9Var.setItemAnimator(de9Var);
                return;
            case 1:
                dp9Var.setItemAnimator(de9Var);
                return;
            default:
                dp9Var.setItemAnimator(de9Var);
                return;
        }
    }
}
