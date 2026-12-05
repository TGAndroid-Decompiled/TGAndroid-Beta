package defpackage;
public final class zg9 implements Runnable {
    public final byte a;
    public final ah9 b;

    public zg9(ah9 ah9Var, byte b) {
        this.a = b;
        this.b = ah9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ah9 ah9Var = this.b;
        switch (b) {
            case 0:
                ch9 ch9Var = ah9Var.b.d;
                if (ch9Var != null) {
                    ch9Var.postRunnable(ch9Var.x);
                    return;
                }
                return;
            case 1:
                ch9 ch9Var2 = ah9Var.b.d;
                if (ch9Var2 != null) {
                    ch9Var2.postRunnable(ch9Var2.x);
                    return;
                }
                return;
            default:
                eh9 eh9Var = ah9Var.b;
                ch9 ch9Var3 = eh9Var.d;
                ch9Var3.getClass();
                ch9Var3.postRunnable(new bh9(ch9Var3, (byte) 1));
                eh9Var.d = null;
                return;
        }
    }
}
