package defpackage;
public final class wp3 implements Runnable {
    public final byte a;
    public final eq3 b;

    public wp3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.h = true;
                eq3Var.d(null);
                return;
            case 1:
                eq3Var.d(null);
                return;
            case 2:
                eq3Var.d(null);
                return;
            default:
                eq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
