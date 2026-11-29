package defpackage;
public final class x76 implements Runnable {
    public final byte a;
    public final c86 b;

    public x76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                c86Var.b();
                return;
            default:
                c86Var.c();
                return;
        }
    }
}
