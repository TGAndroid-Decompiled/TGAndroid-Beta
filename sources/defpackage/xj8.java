package defpackage;
public final class xj8 implements Runnable {
    public final byte a;
    public final bk8 b;

    public xj8(bk8 bk8Var, byte b) {
        this.a = b;
        this.b = bk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bk8 bk8Var = this.b;
        switch (b) {
            case 0:
                bk8Var.d();
                return;
            default:
                bk8Var.f();
                return;
        }
    }
}
