package defpackage;
public final class zm3 implements Runnable {
    public final byte a;
    public final dn3 b;
    public final int c;

    public zm3(dn3 dn3Var, int i, byte b) {
        this.a = b;
        this.b = dn3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dn3 dn3Var = this.b;
                dn3Var.postOnAnimation(new zm3(dn3Var, this.c, (byte) 1));
                return;
            default:
                dn3 dn3Var2 = this.b;
                int i = this.c;
                if (dn3Var2.e && !dn3Var2.r && i == dn3Var2.F) {
                    dn3Var2.y = true;
                    dn3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
