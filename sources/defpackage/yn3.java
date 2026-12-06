package defpackage;
public final class yn3 implements Runnable {
    public final byte a;
    public final co3 b;
    public final int c;

    public yn3(co3 co3Var, int i, byte b) {
        this.a = b;
        this.b = co3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                co3 co3Var = this.b;
                co3Var.postOnAnimation(new yn3(co3Var, this.c, (byte) 1));
                return;
            default:
                co3 co3Var2 = this.b;
                int i = this.c;
                if (co3Var2.e && !co3Var2.r && i == co3Var2.F) {
                    co3Var2.y = true;
                    co3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
