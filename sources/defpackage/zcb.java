package defpackage;
public final class zcb implements Runnable {
    public final byte a;
    public final neb b;
    public final boolean c;

    public zcb(neb nebVar, boolean z, byte b) {
        this.a = b;
        this.b = nebVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.V = null;
                nebVar.e = false;
                nebVar.p(z);
                return;
            case 1:
                nebVar.d(z);
                return;
            default:
                if (!z) {
                    nebVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
