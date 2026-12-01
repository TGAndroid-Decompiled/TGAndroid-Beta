package defpackage;
public final class w30 implements Runnable {
    public final byte a;
    public final ni2 b;
    public final qi5 c;

    public w30(ni2 ni2Var, qi5 qi5Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = qi5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi5 qi5Var = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                String str = jhc.a;
                kb3 kb3Var = ((u74) ((y30) ni2Var.c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1032, new jb3(U, qi5Var, (byte) 7));
                return;
            default:
                String str2 = jhc.a;
                kb3 kb3Var2 = ((u74) ((y30) ni2Var.c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1031, new gb3(U2, qi5Var, (byte) 20));
                return;
        }
    }
}
