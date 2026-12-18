package defpackage;
public final class xbc implements Runnable {
    public final byte a;
    public final ecc b;

    public xbc(ecc eccVar, byte b) {
        this.a = b;
        this.b = eccVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ecc eccVar = this.b;
        switch (b) {
            case 0:
                eccVar.b(false);
                return;
            case 1:
                eccVar.c();
                return;
            default:
                eccVar.b(false);
                return;
        }
    }
}
