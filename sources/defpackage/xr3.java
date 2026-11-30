package defpackage;
public final class xr3 implements Runnable {
    public final byte a;
    public final zr3 b;
    public final as3 c;

    public xr3(zr3 zr3Var, as3 as3Var, byte b) {
        this.a = b;
        this.b = zr3Var;
        this.c = as3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        as3 as3Var = this.c;
        zr3 zr3Var = this.b;
        switch (b) {
            case 0:
                as3Var.I(zr3Var.a, zr3Var.b);
                return;
            default:
                as3Var.y(zr3Var.a, zr3Var.b);
                return;
        }
    }
}
