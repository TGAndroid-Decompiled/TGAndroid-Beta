package defpackage;
public final class yd7 implements Runnable {
    public final byte a;
    public final zd7 b;

    public yd7(zd7 zd7Var, byte b) {
        this.a = b;
        this.b = zd7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zd7 zd7Var = this.b;
        switch (b) {
            case 0:
                zd7Var.W = null;
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                zd7Var.W = null;
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
