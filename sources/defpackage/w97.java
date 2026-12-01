package defpackage;
public final class w97 implements Runnable {
    public final byte a;
    public final x97 b;

    public w97(x97 x97Var, byte b) {
        this.a = b;
        this.b = x97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x97 x97Var = this.b;
        switch (b) {
            case 0:
                x97Var.W = null;
                if (r11.a) {
                    zd4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                x97Var.W = null;
                if (r11.a) {
                    zd4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
