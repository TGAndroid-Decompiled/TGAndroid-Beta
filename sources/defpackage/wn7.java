package defpackage;
public final class wn7 implements Runnable {
    public final byte a;
    public final yn7 b;

    public wn7(yn7 yn7Var, byte b) {
        this.a = b;
        this.b = yn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yn7 yn7Var = this.b;
        switch (b) {
            case 0:
                yn7Var.A();
                return;
            case 1:
                yn7Var.a();
                return;
            default:
                yn7Var.p(true);
                return;
        }
    }
}
