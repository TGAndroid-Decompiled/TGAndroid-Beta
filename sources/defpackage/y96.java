package defpackage;
public final class y96 implements Runnable {
    public final byte a;
    public final ca6 b;

    public y96(ca6 ca6Var, byte b) {
        this.a = b;
        this.b = ca6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                ca6Var.b();
                return;
            default:
                ca6Var.c();
                return;
        }
    }
}
