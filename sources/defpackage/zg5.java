package defpackage;
public final class zg5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final bh5 c;
    public final xy7 d;

    public zg5(boolean[] zArr, bh5 bh5Var, xy7 xy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = bh5Var;
        this.d = xy7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xy7 xy7Var = this.d;
        bh5 bh5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (bh5Var.m) {
                        cn.h3(this, 1000L);
                        return;
                    } else {
                        xy7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (bh5Var.m) {
                        cn.h3(this, 1000L);
                        return;
                    } else {
                        xy7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
