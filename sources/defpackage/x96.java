package defpackage;
public final class x96 implements Runnable {
    public final byte a;
    public final ba6 b;

    public x96(ba6 ba6Var, byte b) {
        this.a = b;
        this.b = ba6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                ba6Var.b();
                return;
            default:
                ba6Var.c();
                return;
        }
    }
}
