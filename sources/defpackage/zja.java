package defpackage;
public final class zja implements Runnable {
    public final byte a;
    public final bka b;

    public zja(bka bkaVar, byte b) {
        this.a = b;
        this.b = bkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bka bkaVar = this.b;
        switch (b) {
            case 0:
                bkaVar.post(new zja(bkaVar, (byte) 1));
                return;
            default:
                bkaVar.c0.N0 = true;
                bkaVar.I.clear();
                bkaVar.J.clear();
                bkaVar.K.clear();
                bkaVar.invalidate();
                return;
        }
    }
}
