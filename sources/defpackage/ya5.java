package defpackage;
public final class ya5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ab5 c;
    public final gr7 d;

    public ya5(boolean[] zArr, ab5 ab5Var, gr7 gr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ab5Var;
        this.d = gr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gr7 gr7Var = this.d;
        ab5 ab5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (ab5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        gr7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (ab5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        gr7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
