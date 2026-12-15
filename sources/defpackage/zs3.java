package defpackage;
public final class zs3 implements Runnable {
    public final byte a;
    public final ft3 b;

    public zs3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                ft3Var.b();
                return;
            case 1:
                ft3Var.e = false;
                ct3 ct3Var = ft3Var.s;
                if (ct3Var != null) {
                    ct3Var.a(true);
                    ft3Var.s = null;
                }
                et3 et3Var = ft3Var.n;
                if (et3Var != null) {
                    et3Var.a();
                }
                ft3Var.c = false;
                ft3Var.d();
                return;
            default:
                if (ft3Var.c && ft3Var.r != null) {
                    ft3Var.n.b(2131624012, 3500, ki6.N0("VideoConvertFail"));
                    ft3Var.c = false;
                    ft3Var.d();
                    return;
                }
                return;
        }
    }
}
