package defpackage;
public final class wt6 implements Runnable {
    public final byte a;
    public final sw6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public wt6(sw6 sw6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = j;
        this.d = j2;
        this.e = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.e;
        long j = this.d;
        long j2 = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                sw6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                sw6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
