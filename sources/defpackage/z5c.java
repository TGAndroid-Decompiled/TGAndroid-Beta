package defpackage;
public final class z5c implements Runnable {
    public final byte a;
    public final l6c b;
    public final long c;

    public z5c(l6c l6cVar, long j, byte b) {
        this.a = b;
        this.b = l6cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.c.put(j, 0);
                l6cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                l6cVar.n(0, j, false);
                return;
        }
    }
}
