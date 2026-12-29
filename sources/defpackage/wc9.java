package defpackage;
public final class wc9 implements Runnable {
    public final byte a;
    public final fq0 b;
    public final lc9 c;

    public wc9(fq0 fq0Var, lc9 lc9Var, byte b) {
        this.a = b;
        this.b = fq0Var;
        this.c = lc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lc9 lc9Var = this.c;
        fq0 fq0Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new wc9(fq0Var, lc9Var, (byte) 1));
                return;
            default:
                fq0Var.removeView(lc9Var);
                return;
        }
    }
}
