package defpackage;
public final class zh8 implements Runnable {
    public final byte a;
    public final di8 b;

    public zh8(di8 di8Var, byte b) {
        this.a = b;
        this.b = di8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        di8 di8Var = this.b;
        switch (b) {
            case 0:
                di8Var.d();
                return;
            default:
                di8Var.f();
                return;
        }
    }
}
