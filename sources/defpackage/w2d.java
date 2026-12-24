package defpackage;
public final class w2d implements Runnable {
    public final byte a;
    public final s8b b;
    public final ye3 c;

    public w2d(s8b s8bVar, ye3 ye3Var, byte b) {
        this.a = b;
        this.b = s8bVar;
        this.c = ye3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s8b s8bVar = this.b;
                ye3 ye3Var = this.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) ((x2d) s8bVar.c)).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1015, new jf3(U, ye3Var, (byte) 28));
                return;
            default:
                s8b s8bVar2 = this.b;
                ye3 ye3Var2 = this.c;
                synchronized (ye3Var2) {
                }
                String str2 = ayc.a;
                ae4 ae4Var = ((ud4) ((x2d) s8bVar2.c)).a;
                nf3 nf3Var2 = ae4Var.s;
                pl R = nf3Var2.R((fd7) nf3Var2.d.e);
                nf3Var2.V(R, 1020, new wq2(R, ye3Var2, (byte) 18));
                ae4Var.S = null;
                return;
        }
    }
}
