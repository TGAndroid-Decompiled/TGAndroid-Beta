package defpackage;
public final class vw9 implements Runnable {
    public final byte a;
    public final dk9 b;
    public final Exception c;

    public vw9(dk9 dk9Var, Exception exc, byte b) {
        this.a = b;
        this.b = dk9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                ((fx9) dk9Var.b).h(exc);
                return;
            default:
                fx9 fx9Var = (fx9) dk9Var.b;
                fx9Var.m.a("recording segment interrupted in state=".concat(op9.A(fx9Var.b0)), exc);
                int i = fx9Var.b0;
                if (i == 3) {
                    fx9Var.q();
                    return;
                } else if (i == 2) {
                    fx9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
