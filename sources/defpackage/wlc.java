package defpackage;
public final class wlc implements Runnable {
    public final byte a;
    public final qib b;
    public final pb3 c;

    public wlc(qib qibVar, pb3 pb3Var, byte b) {
        this.a = b;
        this.b = qibVar;
        this.c = pb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qib qibVar = this.b;
                pb3 pb3Var = this.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) ((xlc) qibVar.c)).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1015, new ac3(U, pb3Var, (byte) 24));
                return;
            default:
                qib qibVar2 = this.b;
                pb3 pb3Var2 = this.c;
                synchronized (pb3Var2) {
                }
                String str2 = hic.a;
                u84 u84Var = ((p84) ((xlc) qibVar2.c)).a;
                ec3 ec3Var2 = u84Var.s;
                ck R = ec3Var2.R((t37) ec3Var2.d.e);
                ec3Var2.V(R, 1020, new ev2(R, pb3Var2, (byte) 17));
                u84Var.S = null;
                return;
        }
    }
}
