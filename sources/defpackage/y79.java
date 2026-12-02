package defpackage;
public final class y79 implements Runnable {
    public final byte a;
    public final gp0 b;
    public final o79 c;

    public y79(gp0 gp0Var, o79 o79Var, byte b) {
        this.a = b;
        this.b = gp0Var;
        this.c = o79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o79 o79Var = this.c;
        gp0 gp0Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new y79(gp0Var, o79Var, (byte) 1));
                return;
            default:
                gp0Var.removeView(o79Var);
                return;
        }
    }
}
