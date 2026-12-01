package defpackage;
public final class wo7 implements Runnable {
    public final byte a;
    public final dp7 b;

    public wo7(dp7 dp7Var, byte b) {
        this.a = b;
        this.b = dp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dp7 dp7Var = this.b;
        switch (b) {
            case 0:
                gl.u1(dp7Var.h1);
                return;
            default:
                gl.F3(dp7Var.i1.getEditText());
                return;
        }
    }
}
