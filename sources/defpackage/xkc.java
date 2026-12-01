package defpackage;
public final class xkc implements Runnable {
    public final byte a = 0;
    public final whb b;
    public final long c;
    public final int d;

    public xkc(whb whbVar, int i, long j) {
        this.b = whbVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                String str = jhc.a;
                kb3 kb3Var = ((u74) ((zkc) whbVar.c)).a.s;
                tj R = kb3Var.R((z27) kb3Var.d.e);
                kb3Var.V(R, 1018, new gb3(R, i, j));
                return;
            default:
                String str2 = jhc.a;
                kb3 kb3Var2 = ((u74) ((zkc) whbVar.c)).a.s;
                tj R2 = kb3Var2.R((z27) kb3Var2.d.e);
                kb3Var2.V(R2, 1021, new gb3(R2, j, i));
                return;
        }
    }

    public xkc(whb whbVar, long j, int i) {
        this.b = whbVar;
        this.c = j;
        this.d = i;
    }
}
