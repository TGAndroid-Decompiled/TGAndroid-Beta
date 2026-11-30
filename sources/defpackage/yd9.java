package defpackage;
public final class yd9 implements Runnable {
    public final byte a;
    public final ee9 b;

    public yd9(ee9 ee9Var, byte b) {
        this.a = b;
        this.b = ee9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee9 ee9Var = this.b;
        switch (b) {
            case 0:
                de9 de9Var = ee9Var.a;
                if (de9Var != null) {
                    de9Var.r();
                    return;
                }
                return;
            case 1:
                ee9Var.c.a(ee9Var.r);
                ce9 ce9Var = ee9Var.d;
                ce9Var.getClass();
                ce9Var.postRunnable(new be9(ce9Var, (byte) 1));
                ee9Var.d = null;
                return;
            default:
                ee9Var.c.q(ee9Var.y);
                return;
        }
    }
}
