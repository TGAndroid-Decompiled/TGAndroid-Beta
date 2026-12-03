package defpackage;
public final class xr8 implements Runnable {
    public final byte a;
    public final cs8 b;

    public xr8(cs8 cs8Var, byte b) {
        this.a = b;
        this.b = cs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cs8 cs8Var = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = cs8Var.h;
                if (tl2Var != null) {
                    tl2Var.close();
                    return;
                }
                return;
            default:
                cs8Var.a();
                return;
        }
    }
}
