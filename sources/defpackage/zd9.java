package defpackage;
public final class zd9 implements Runnable {
    public final byte a;
    public final ae9 b;

    public zd9(ae9 ae9Var, byte b) {
        this.a = b;
        this.b = ae9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ae9 ae9Var = this.b;
        switch (b) {
            case 0:
                ce9 ce9Var = ae9Var.b.d;
                if (ce9Var != null) {
                    ce9Var.postRunnable(ce9Var.x);
                    return;
                }
                return;
            case 1:
                ce9 ce9Var2 = ae9Var.b.d;
                if (ce9Var2 != null) {
                    ce9Var2.postRunnable(ce9Var2.x);
                    return;
                }
                return;
            default:
                ee9 ee9Var = ae9Var.b;
                ce9 ce9Var3 = ee9Var.d;
                ce9Var3.getClass();
                ce9Var3.postRunnable(new be9(ce9Var3, (byte) 1));
                ee9Var.d = null;
                return;
        }
    }
}
