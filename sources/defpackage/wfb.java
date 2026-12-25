package defpackage;
public final class wfb implements Runnable {
    public final byte a;
    public final xfb b;
    public final long c;

    public wfb(xfb xfbVar, long j, byte b) {
        this.a = b;
        this.b = xfbVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.q.c0(xfbVar.b, xfbVar.c, this.c, true, true, xfbVar.n);
                return;
            default:
                xfbVar.q.c0(xfbVar.b, xfbVar.c, this.c, true, true, xfbVar.n);
                return;
        }
    }
}
