package defpackage;
public final class xeb implements Runnable {
    public final byte a;
    public final yeb b;
    public final long c;

    public xeb(yeb yebVar, long j, byte b) {
        this.a = b;
        this.b = yebVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.q.c0(yebVar.b, yebVar.c, this.c, true, true, yebVar.n);
                return;
            default:
                yebVar.q.c0(yebVar.b, yebVar.c, this.c, true, true, yebVar.n);
                return;
        }
    }
}
