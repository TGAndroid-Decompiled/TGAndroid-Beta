package defpackage;
public final class wf implements Runnable {
    public final byte a;
    public final rfc b;
    public final long c;

    public wf(rfc rfcVar, long j, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(Long.valueOf(j));
                return;
            default:
                rfcVar.a(Long.valueOf(j));
                return;
        }
    }
}
