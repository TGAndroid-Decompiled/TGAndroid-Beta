package defpackage;
public final class yma implements Runnable {
    public final byte a;
    public final oqa b;
    public final boolean c;

    public yma(oqa oqaVar, boolean z, byte b) {
        this.a = b;
        this.b = oqaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    oqaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    oqaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
