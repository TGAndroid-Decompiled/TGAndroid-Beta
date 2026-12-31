package defpackage;
public final class zr8 implements Runnable {
    public final byte a;
    public final fs8 b;

    public zr8(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs8 fs8Var = this.b;
        switch (b) {
            case 0:
                kk2 kk2Var = fs8Var.h;
                if (kk2Var != null) {
                    kk2Var.close();
                    return;
                }
                return;
            default:
                fs8Var.a();
                return;
        }
    }
}
