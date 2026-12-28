package defpackage;
public final class zd4 implements Runnable {
    public final byte a;
    public final ee4 b;

    public zd4(ee4 ee4Var, byte b) {
        this.a = b;
        this.b = ee4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee4 ee4Var = this.b;
        switch (b) {
            case 0:
                ee4Var.a0 = false;
                ee4Var.W = true;
                ee4Var.h();
                return;
            default:
                ee4Var.post(new zd4(ee4Var, (byte) 0));
                return;
        }
    }
}
