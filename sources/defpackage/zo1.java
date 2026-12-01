package defpackage;
public final class zo1 implements Runnable {
    public final byte a;
    public final bz b;

    public zo1(bz bzVar, byte b) {
        this.a = b;
        this.b = bzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz bzVar = this.b;
        switch (b) {
            case 0:
                gl.F3(bzVar);
                return;
            default:
                nl8 nl8Var = (nl8) bzVar.g2;
                yc2 yc2Var = nl8Var.n;
                if (yc2Var != null && yc2Var.getDelegate() != null) {
                    nl8Var.n.getDelegate().o1(nl8Var.n, false);
                    return;
                }
                return;
        }
    }
}
