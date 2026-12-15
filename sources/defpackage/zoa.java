package defpackage;
public final class zoa implements Runnable {
    public final byte a;
    public final qsa b;
    public final boolean c;

    public zoa(qsa qsaVar, boolean z, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    qsaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    qsaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
