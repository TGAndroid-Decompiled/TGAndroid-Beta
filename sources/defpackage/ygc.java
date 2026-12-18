package defpackage;
public final class ygc implements Runnable {
    public final byte a;
    public final khc b;
    public final long c;

    public ygc(khc khcVar, long j, byte b) {
        this.a = b;
        this.b = khcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        khc khcVar = this.b;
        switch (b) {
            case 0:
                khcVar.c.put(j, 0);
                khcVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                khcVar.n(0, j, false);
                return;
        }
    }
}
