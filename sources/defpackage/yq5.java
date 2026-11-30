package defpackage;
public final class yq5 implements Runnable {
    public final byte a;
    public final ar5 b;
    public final h38 c;

    public yq5(ar5 ar5Var, h38 h38Var, byte b) {
        this.a = b;
        this.b = ar5Var;
        this.c = h38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h38 h38Var = this.c;
        ar5 ar5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new yq5(ar5Var, h38Var, (byte) 1));
                return;
            default:
                ar5Var.i = h38Var.a;
                return;
        }
    }
}
