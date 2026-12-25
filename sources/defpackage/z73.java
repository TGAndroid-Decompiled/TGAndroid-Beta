package defpackage;
public final class z73 implements Runnable {
    public final byte a;
    public final g73 b;
    public final u45 c;

    public z73(g73 g73Var, u45 u45Var, byte b) {
        this.a = b;
        this.b = g73Var;
        this.c = u45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                g73Var.b(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new t45("No provider data returned", (byte) 2);
                }
                g73Var.b(obj);
                return;
            default:
                g73Var.b(obj);
                return;
        }
    }
}
