package defpackage;
public final class y71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final f6a c;
    public final long[] d;
    public final z71 e;

    public y71(boolean[] zArr, f6a f6aVar, long[] jArr, z71 z71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = f6aVar;
        this.d = jArr;
        this.e = z71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new y71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                z71 z71Var = this.e;
                if (i > 0) {
                    am.g3(new ct0(z71Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    z71Var.dismiss();
                    return;
                }
        }
    }
}
