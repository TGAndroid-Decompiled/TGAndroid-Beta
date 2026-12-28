package defpackage;
public final class zo3 implements Runnable {
    public final byte a;
    public final dp3 b;
    public final int c;

    public zo3(dp3 dp3Var, int i, byte b) {
        this.a = b;
        this.b = dp3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dp3 dp3Var = this.b;
                dp3Var.postOnAnimation(new zo3(dp3Var, this.c, (byte) 1));
                return;
            default:
                dp3 dp3Var2 = this.b;
                int i = this.c;
                if (dp3Var2.e && !dp3Var2.r && i == dp3Var2.I) {
                    dp3Var2.y = true;
                    dp3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
