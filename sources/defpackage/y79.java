package defpackage;
public final class y79 implements Runnable {
    public final byte a;
    public final hp0 b;
    public final o79 c;

    public y79(hp0 hp0Var, o79 o79Var, byte b) {
        this.a = b;
        this.b = hp0Var;
        this.c = o79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o79 o79Var = this.c;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y79(hp0Var, o79Var, (byte) 1));
                return;
            default:
                hp0Var.removeView(o79Var);
                return;
        }
    }
}
