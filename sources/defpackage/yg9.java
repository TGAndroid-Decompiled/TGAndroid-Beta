package defpackage;
public final class yg9 implements Runnable {
    public final byte a;
    public final eh9 b;

    public yg9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                dh9 dh9Var = eh9Var.a;
                if (dh9Var != null) {
                    dh9Var.t();
                    return;
                }
                return;
            case 1:
                eh9Var.c.a(eh9Var.r);
                ch9 ch9Var = eh9Var.d;
                ch9Var.getClass();
                ch9Var.postRunnable(new bh9(ch9Var, (byte) 1));
                eh9Var.d = null;
                return;
            default:
                eh9Var.c.q(eh9Var.y);
                return;
        }
    }
}
