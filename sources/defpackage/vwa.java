package defpackage;
public final class vwa implements Runnable {
    public final byte a;
    public final xza b;
    public final vy4 c;

    public vwa(xza xzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = vy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy4 vy4Var = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    xzaVar.M0 = true;
                }
                xzaVar.dismiss();
                return;
            default:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    xzaVar.M0 = true;
                }
                xzaVar.dismiss();
                return;
        }
    }
}
