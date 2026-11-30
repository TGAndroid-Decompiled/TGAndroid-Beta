package defpackage;
public final class x78 implements Runnable {
    public final byte a;
    public final h88 b;

    public x78(h88 h88Var, byte b) {
        this.a = b;
        this.b = h88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var = h88Var.x;
                i88 i88Var = m88Var.A1;
                if (i88Var != null) {
                    cfb cfbVar = ((teb) i88Var).d;
                    cfbVar.Z0 = false;
                    cfbVar.U();
                }
                m88Var.c1(false);
                m88Var.R2 = true;
                m88Var.u0.E(true);
                return;
            case 1:
                m88 m88Var2 = h88Var.x;
                m88Var2.D3 = true;
                m88Var2.setActive(false);
                return;
            case 2:
                m88 m88Var3 = h88Var.x;
                m88Var3.D3 = true;
                m88Var3.setActive(false);
                return;
            default:
                ((teb) h88Var.x.A1).g(false);
                return;
        }
    }
}
