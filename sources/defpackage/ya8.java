package defpackage;
public final class ya8 implements Runnable {
    public final byte a;
    public final ib8 b;

    public ya8(ib8 ib8Var, byte b) {
        this.a = b;
        this.b = ib8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                ob8 ob8Var = ib8Var.x;
                jb8 jb8Var = ob8Var.K1;
                if (jb8Var != null) {
                    hib hibVar = ((yhb) jb8Var).d;
                    hibVar.Z0 = false;
                    hibVar.U();
                }
                ob8Var.e1(false);
                ob8Var.b3 = true;
                ob8Var.E0.E(true);
                return;
            case 1:
                ob8 ob8Var2 = ib8Var.x;
                ob8Var2.N3 = true;
                ob8Var2.setActive(false);
                return;
            case 2:
                ob8 ob8Var3 = ib8Var.x;
                ob8Var3.N3 = true;
                ob8Var3.setActive(false);
                return;
            default:
                ((yhb) ib8Var.x.K1).g(false);
                return;
        }
    }
}
