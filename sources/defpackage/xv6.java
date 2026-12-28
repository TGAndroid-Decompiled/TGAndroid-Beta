package defpackage;
public final class xv6 implements Runnable {
    public final byte a;
    public final sy6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public xv6(sy6 sy6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = sy6Var;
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
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
