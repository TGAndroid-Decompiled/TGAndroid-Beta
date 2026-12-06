package defpackage;
public final class whb implements Runnable {
    public final byte a;
    public final kjb b;
    public final boolean c;

    public whb(kjb kjbVar, boolean z, byte b) {
        this.a = b;
        this.b = kjbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.S = null;
                kjbVar.e = false;
                kjbVar.p(z);
                return;
            case 1:
                kjbVar.d(z);
                return;
            default:
                if (!z) {
                    kjbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
