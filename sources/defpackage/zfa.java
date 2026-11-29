package defpackage;
public final class zfa implements Runnable {
    public final byte a;
    public final dha b;

    public zfa(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                dhaVar.v2 = true;
                tr4 tr4Var = dhaVar.t2;
                tr4Var.r.setText("");
                hm.E3(tr4Var.r);
                return;
            default:
                qi6 qi6Var = new qi6((byte) 24);
                if (dhaVar.d) {
                    tr4 tr4Var2 = dhaVar.t2;
                    if (tr4Var2 != null) {
                        hm.t1(tr4Var2.r);
                    }
                    hm.d3(qi6Var, 300L);
                    return;
                }
                qi6Var.run();
                return;
        }
    }
}
