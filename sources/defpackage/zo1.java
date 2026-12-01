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
                jl8 jl8Var = (jl8) bzVar.g2;
                yc2 yc2Var = jl8Var.n;
                if (yc2Var != null && yc2Var.getDelegate() != null) {
                    jl8Var.n.getDelegate().o1(jl8Var.n, false);
                    return;
                }
                return;
        }
    }
}
