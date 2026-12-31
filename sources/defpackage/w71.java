package defpackage;
public final class w71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final o2a c;
    public final long[] d;
    public final x71 e;

    public w71(boolean[] zArr, o2a o2aVar, long[] jArr, x71 x71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o2aVar;
        this.d = jArr;
        this.e = x71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new w71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                x71 x71Var = this.e;
                if (i > 0) {
                    pm.i3(new ct0(x71Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    x71Var.dismiss();
                    return;
                }
        }
    }
}
