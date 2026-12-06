package defpackage;
public final class zv9 implements Runnable {
    public final byte a;
    public final sg9 b;
    public final Exception c;

    public zv9(sg9 sg9Var, Exception exc, byte b) {
        this.a = b;
        this.b = sg9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                ((jw9) sg9Var.b).h(exc);
                return;
            default:
                jw9 jw9Var = (jw9) sg9Var.b;
                jw9Var.m.a("recording segment interrupted in state=".concat(to9.A(jw9Var.b0)), exc);
                int i = jw9Var.b0;
                if (i == 3) {
                    jw9Var.q();
                    return;
                } else if (i == 2) {
                    jw9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
