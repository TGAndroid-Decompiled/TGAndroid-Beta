package defpackage;
public final class zfb implements Runnable {
    public final byte a;
    public final nhb b;
    public final boolean c;

    public zfb(nhb nhbVar, boolean z, byte b) {
        this.a = b;
        this.b = nhbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.S = null;
                nhbVar.e = false;
                nhbVar.p(z);
                return;
            case 1:
                nhbVar.d(z);
                return;
            default:
                if (!z) {
                    nhbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
