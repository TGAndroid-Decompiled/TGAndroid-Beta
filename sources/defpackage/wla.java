package defpackage;
public final class wla implements Runnable {
    public final byte a;
    public final yla b;

    public wla(yla ylaVar, byte b) {
        this.a = b;
        this.b = ylaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yla ylaVar = this.b;
        switch (b) {
            case 0:
                ylaVar.post(new wla(ylaVar, (byte) 1));
                return;
            default:
                ylaVar.c0.N0 = true;
                ylaVar.I.clear();
                ylaVar.J.clear();
                ylaVar.K.clear();
                ylaVar.invalidate();
                return;
        }
    }
}
