package defpackage;
public final class w30 implements Runnable {
    public final byte a;
    public final ni2 b;
    public final pi5 c;

    public w30(ni2 ni2Var, pi5 pi5Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = pi5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi5 pi5Var = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                String str = ghc.a;
                kb3 kb3Var = ((t74) ((y30) ni2Var.c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1032, new jb3(U, pi5Var, (byte) 7));
                return;
            default:
                String str2 = ghc.a;
                kb3 kb3Var2 = ((t74) ((y30) ni2Var.c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1031, new gb3(U2, pi5Var, (byte) 20));
                return;
        }
    }
}
