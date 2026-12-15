package defpackage;
public final class yjb implements Runnable {
    public final byte a;
    public final nlb b;
    public final boolean c;

    public yjb(nlb nlbVar, boolean z, byte b) {
        this.a = b;
        this.b = nlbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.S = null;
                nlbVar.e = false;
                nlbVar.p(z);
                return;
            case 1:
                nlbVar.d(z);
                return;
            default:
                if (!z) {
                    nlbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
