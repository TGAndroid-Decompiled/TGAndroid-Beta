package defpackage;
public final class za5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final bb5 c;
    public final hr7 d;

    public za5(boolean[] zArr, bb5 bb5Var, hr7 hr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = bb5Var;
        this.d = hr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hr7 hr7Var = this.d;
        bb5 bb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (bb5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        hr7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (bb5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        hr7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
