package defpackage;
public final class wn4 implements Runnable {
    public final byte a;
    public final do4 b;

    public wn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                do4Var.t();
                if (do4Var.b.g()) {
                    pm.i3(this, 500L);
                    return;
                }
                return;
            default:
                if (do4Var.b.D()) {
                    pm.i3(this, 1500L);
                    return;
                }
                do4Var.y = false;
                do4Var.q(false);
                do4Var.A = false;
                return;
        }
    }
}
