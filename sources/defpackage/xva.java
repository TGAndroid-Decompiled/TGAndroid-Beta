package defpackage;
public final class xva implements Runnable {
    public final byte a;
    public final bxa b;

    public xva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.u2 = true;
                iz4 iz4Var = bxaVar.s2;
                iz4Var.r.setText("");
                an.J3(iz4Var.r);
                return;
            default:
                w07 w07Var = new w07((byte) 22);
                if (bxaVar.d) {
                    iz4 iz4Var2 = bxaVar.s2;
                    if (iz4Var2 != null) {
                        an.x1(iz4Var2.r);
                    }
                    an.i3(w07Var, 300L);
                    return;
                }
                w07Var.run();
                return;
        }
    }
}
