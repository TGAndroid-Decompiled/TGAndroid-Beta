package defpackage;
public final class yga implements Runnable {
    public final byte a;
    public final bia b;

    public yga(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                biaVar.u2 = true;
                vs4 vs4Var = biaVar.s2;
                vs4Var.r.setText("");
                pm.J3(vs4Var.r);
                return;
            default:
                uj6 uj6Var = new uj6((byte) 26);
                if (biaVar.d) {
                    vs4 vs4Var2 = biaVar.s2;
                    if (vs4Var2 != null) {
                        pm.x1(vs4Var2.r);
                    }
                    pm.i3(uj6Var, 300L);
                    return;
                }
                uj6Var.run();
                return;
        }
    }
}
