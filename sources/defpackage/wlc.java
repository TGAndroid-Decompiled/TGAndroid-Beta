package defpackage;
public final class wlc implements Runnable {
    public final byte a;
    public final qib b;
    public final ob3 c;

    public wlc(qib qibVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = qibVar;
        this.c = ob3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qib qibVar = this.b;
                ob3 ob3Var = this.c;
                String str = hic.a;
                dc3 dc3Var = ((o84) ((xlc) qibVar.c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                return;
            default:
                qib qibVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                String str2 = hic.a;
                t84 t84Var = ((o84) ((xlc) qibVar2.c)).a;
                dc3 dc3Var2 = t84Var.s;
                bk R = dc3Var2.R((s37) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                return;
        }
    }
}
