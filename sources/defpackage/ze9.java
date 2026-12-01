package defpackage;
public final class ze9 implements Runnable {
    public final byte a;
    public final ff9 b;

    public ze9(ff9 ff9Var, byte b) {
        this.a = b;
        this.b = ff9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff9 ff9Var = this.b;
        switch (b) {
            case 0:
                ef9 ef9Var = ff9Var.a;
                if (ef9Var != null) {
                    ef9Var.i();
                    return;
                }
                return;
            case 1:
                ff9Var.c.a(ff9Var.r);
                df9 df9Var = ff9Var.d;
                df9Var.getClass();
                df9Var.postRunnable(new cf9(df9Var, (byte) 1));
                ff9Var.d = null;
                return;
            default:
                ff9Var.c.q(ff9Var.y);
                return;
        }
    }
}
