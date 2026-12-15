package defpackage;
public final class wa5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ya5 c;
    public final dr7 d;

    public wa5(boolean[] zArr, ya5 ya5Var, dr7 dr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ya5Var;
        this.d = dr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dr7 dr7Var = this.d;
        ya5 ya5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (ya5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        dr7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (ya5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        dr7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
