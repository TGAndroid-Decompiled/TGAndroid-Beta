package defpackage;
public final class wf8 implements Runnable {
    public final byte a;
    public final ag8 b;

    public wf8(ag8 ag8Var, byte b) {
        this.a = b;
        this.b = ag8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag8 ag8Var = this.b;
        switch (b) {
            case 0:
                ag8Var.d();
                return;
            default:
                ag8Var.f();
                return;
        }
    }
}
