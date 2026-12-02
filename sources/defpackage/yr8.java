package defpackage;
public final class yr8 implements Runnable {
    public final byte a;
    public final ds8 b;

    public yr8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = ds8Var.h;
                if (tl2Var != null) {
                    tl2Var.close();
                    return;
                }
                return;
            default:
                ds8Var.a();
                return;
        }
    }
}
