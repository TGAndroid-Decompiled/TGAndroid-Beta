package defpackage;
public final class yp7 implements Runnable {
    public final byte a;
    public final eq7 b;

    public yp7(eq7 eq7Var, byte b) {
        this.a = b;
        this.b = eq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq7 eq7Var = this.b;
        switch (b) {
            case 0:
                pl.v1(eq7Var.h1);
                return;
            default:
                pl.G3(eq7Var.i1.getEditText());
                return;
        }
    }
}
