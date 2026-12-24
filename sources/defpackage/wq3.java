package defpackage;
public final class wq3 implements Runnable {
    public final byte a;
    public final fr3 b;

    public wq3(fr3 fr3Var, byte b) {
        this.a = b;
        this.b = fr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fr3 fr3Var = this.b;
        switch (b) {
            case 0:
                fr3Var.h = true;
                fr3Var.d(null);
                return;
            case 1:
                fr3Var.d(null);
                return;
            case 2:
                fr3Var.d(null);
                return;
            default:
                fr3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
