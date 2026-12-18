package defpackage;
public final class xs8 implements Runnable {
    public final byte a;
    public final bt8 b;

    public xs8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                bt8Var.d();
                return;
            default:
                bt8Var.f();
                return;
        }
    }
}
