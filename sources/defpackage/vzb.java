package defpackage;
public final class vzb implements Runnable {
    public final byte a;
    public final e0c b;

    public vzb(e0c e0cVar, byte b) {
        this.a = b;
        this.b = e0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e0c e0cVar = this.b;
        switch (b) {
            case 0:
                c0c c0cVar = e0cVar.N;
                if (c0cVar != null) {
                    long j = c0cVar.a;
                    if (j > 0) {
                        e0cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yzb yzbVar = e0cVar.a;
                if (yzbVar != null) {
                    yzbVar.R1();
                    return;
                }
                return;
            default:
                yzb yzbVar2 = e0cVar.a;
                if (yzbVar2 != null) {
                    yzbVar2.U();
                    return;
                }
                return;
        }
    }
}
