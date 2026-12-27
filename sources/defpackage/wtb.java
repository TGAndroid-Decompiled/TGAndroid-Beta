package defpackage;
public final class wtb implements Runnable {
    public final byte a;
    public final lvb b;
    public final boolean c;

    public wtb(lvb lvbVar, boolean z, byte b) {
        this.a = b;
        this.b = lvbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.V = null;
                lvbVar.e = false;
                lvbVar.p(z);
                return;
            case 1:
                lvbVar.d(z);
                return;
            default:
                if (!z) {
                    lvbVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
