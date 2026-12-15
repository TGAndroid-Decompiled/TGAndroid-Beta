package defpackage;
public final class woa implements Runnable {
    public final byte a;
    public final nsa b;
    public final boolean c;

    public woa(nsa nsaVar, boolean z, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    nsaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    nsaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
