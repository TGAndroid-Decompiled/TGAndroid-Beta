package defpackage;
public final class y71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final k9a c;
    public final long[] d;
    public final z71 e;

    public y71(boolean[] zArr, k9a k9aVar, long[] jArr, z71 z71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = k9aVar;
        this.d = jArr;
        this.e = z71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.g3(new y71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                z71 z71Var = this.e;
                if (i > 0) {
                    bm.h3(new ys0(z71Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    z71Var.dismiss();
                    return;
                }
        }
    }
}
