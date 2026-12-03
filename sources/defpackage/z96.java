package defpackage;
public final class z96 implements Runnable {
    public final byte a;
    public final da6 b;

    public z96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                da6Var.b();
                return;
            default:
                da6Var.c();
                return;
        }
    }
}
