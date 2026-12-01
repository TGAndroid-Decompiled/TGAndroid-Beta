package defpackage;
public final class ykc implements Runnable {
    public final byte a;
    public final whb b;
    public final va3 c;

    public ykc(whb whbVar, va3 va3Var, byte b) {
        this.a = b;
        this.b = whbVar;
        this.c = va3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                whb whbVar = this.b;
                va3 va3Var = this.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) ((zkc) whbVar.c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1015, new gb3(U, va3Var, (byte) 24));
                return;
            default:
                whb whbVar2 = this.b;
                va3 va3Var2 = this.c;
                synchronized (va3Var2) {
                }
                String str2 = jhc.a;
                z74 z74Var = ((u74) ((zkc) whbVar2.c)).a;
                kb3 kb3Var2 = z74Var.s;
                tj R = kb3Var2.R((z27) kb3Var2.d.e);
                kb3Var2.V(R, 1020, new ku2(R, va3Var2, (byte) 17));
                z74Var.S = null;
                return;
        }
    }
}
