package defpackage;
public final class ys5 implements Runnable {
    public final byte a;
    public final at5 b;
    public final p58 c;

    public ys5(at5 at5Var, p58 p58Var, byte b) {
        this.a = b;
        this.b = at5Var;
        this.c = p58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p58 p58Var = this.c;
        at5 at5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ys5(at5Var, p58Var, (byte) 1));
                return;
            default:
                at5Var.i = p58Var.a;
                return;
        }
    }
}
