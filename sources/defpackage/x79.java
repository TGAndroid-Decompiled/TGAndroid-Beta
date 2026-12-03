package defpackage;
public final class x79 implements Runnable {
    public final byte a;
    public final gp0 b;
    public final n79 c;

    public x79(gp0 gp0Var, n79 n79Var, byte b) {
        this.a = b;
        this.b = gp0Var;
        this.c = n79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n79 n79Var = this.c;
        gp0 gp0Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new x79(gp0Var, n79Var, (byte) 1));
                return;
            default:
                gp0Var.removeView(n79Var);
                return;
        }
    }
}
