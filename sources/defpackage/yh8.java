package defpackage;
public final class yh8 implements Runnable {
    public final byte a;
    public final ci8 b;

    public yh8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ci8Var.d();
                return;
            default:
                ci8Var.f();
                return;
        }
    }
}
