package defpackage;
public final class we9 implements Runnable {
    public final byte a;
    public final cf9 b;

    public we9(cf9 cf9Var, byte b) {
        this.a = b;
        this.b = cf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cf9 cf9Var = this.b;
        switch (b) {
            case 0:
                bf9 bf9Var = cf9Var.a;
                if (bf9Var != null) {
                    bf9Var.F();
                    return;
                }
                return;
            case 1:
                cf9Var.c.a(cf9Var.r);
                af9 af9Var = cf9Var.d;
                af9Var.getClass();
                af9Var.postRunnable(new ze9(af9Var, (byte) 1));
                cf9Var.d = null;
                return;
            default:
                cf9Var.c.q(cf9Var.y);
                return;
        }
    }
}
