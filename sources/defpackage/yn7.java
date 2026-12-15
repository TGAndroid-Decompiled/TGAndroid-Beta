package defpackage;
public final class yn7 implements Runnable {
    public final byte a;
    public final ao7 b;

    public yn7(ao7 ao7Var, byte b) {
        this.a = b;
        this.b = ao7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ao7 ao7Var = this.b;
        switch (b) {
            case 0:
                ao7Var.A();
                return;
            case 1:
                ao7Var.a();
                return;
            default:
                ao7Var.p(true);
                return;
        }
    }
}
