package defpackage;
public final class zga implements Runnable {
    public final byte a;
    public final dia b;

    public zga(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                diaVar.v2 = true;
                tr4 tr4Var = diaVar.t2;
                tr4Var.r.setText("");
                hl.F3(tr4Var.r);
                return;
            default:
                zi6 zi6Var = new zi6((byte) 24);
                if (diaVar.d) {
                    tr4 tr4Var2 = diaVar.t2;
                    if (tr4Var2 != null) {
                        hl.u1(tr4Var2.r);
                    }
                    hl.e3(zi6Var, 300L);
                    return;
                }
                zi6Var.run();
                return;
        }
    }
}
