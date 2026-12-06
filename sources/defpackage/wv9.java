package defpackage;
public final class wv9 implements Runnable {
    public final byte a;
    public final jw9 b;
    public final Exception c;

    public wv9(jw9 jw9Var, Exception exc, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                jw9Var.h(exc);
                return;
            case 1:
                jw9Var.h(exc);
                return;
            case 2:
                jw9Var.h(exc);
                return;
            default:
                jw9Var.h(exc);
                return;
        }
    }
}
