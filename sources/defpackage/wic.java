package defpackage;
public final class wic implements Runnable {
    public final byte a;
    public final ufb b;
    public final xa3 c;

    public wic(ufb ufbVar, xa3 xa3Var, byte b) {
        this.a = b;
        this.b = ufbVar;
        this.c = xa3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ufb ufbVar = this.b;
                xa3 xa3Var = this.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((xic) ufbVar.c)).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1015, new ib3(U, xa3Var, (byte) 24));
                return;
            default:
                ufb ufbVar2 = this.b;
                xa3 xa3Var2 = this.c;
                synchronized (xa3Var2) {
                }
                String str2 = ifc.a;
                v74 v74Var = ((q74) ((xic) ufbVar2.c)).a;
                mb3 mb3Var2 = v74Var.s;
                uk R = mb3Var2.R((s17) mb3Var2.d.e);
                mb3Var2.V(R, 1020, new uh2(R, xa3Var2, (byte) 19));
                v74Var.S = null;
                return;
        }
    }
}
