package defpackage;
public final class yja implements Runnable {
    public final byte a;
    public final aka b;

    public yja(aka akaVar, byte b) {
        this.a = b;
        this.b = akaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aka akaVar = this.b;
        switch (b) {
            case 0:
                akaVar.post(new yja(akaVar, (byte) 1));
                return;
            default:
                akaVar.c0.N0 = true;
                akaVar.I.clear();
                akaVar.J.clear();
                akaVar.K.clear();
                akaVar.invalidate();
                return;
        }
    }
}
