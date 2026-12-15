package defpackage;
public final class vx9 implements Runnable {
    public final byte a;
    public final r89 b;
    public final Exception c;

    public vx9(r89 r89Var, Exception exc, byte b) {
        this.a = b;
        this.b = r89Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        r89 r89Var = this.b;
        switch (b) {
            case 0:
                ((fy9) r89Var.b).h(exc);
                return;
            default:
                fy9 fy9Var = (fy9) r89Var.b;
                fy9Var.m.a("recording segment interrupted in state=".concat(ps9.A(fy9Var.b0)), exc);
                int i = fy9Var.b0;
                if (i == 3) {
                    fy9Var.q();
                    return;
                } else if (i == 2) {
                    fy9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
