package defpackage;
public final class xma implements Runnable {
    public final byte a;
    public final zma b;

    public xma(zma zmaVar, byte b) {
        this.a = b;
        this.b = zmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zma zmaVar = this.b;
        switch (b) {
            case 0:
                zmaVar.post(new xma(zmaVar, (byte) 1));
                return;
            default:
                zmaVar.c0.N0 = true;
                zmaVar.I.clear();
                zmaVar.J.clear();
                zmaVar.K.clear();
                zmaVar.invalidate();
                return;
        }
    }
}
