package defpackage;
public final class zna implements Runnable {
    public final byte a;
    public final uqa b;
    public final boolean c;

    public zna(uqa uqaVar, boolean z, byte b) {
        this.a = b;
        this.b = uqaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uqaVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    uqaVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
