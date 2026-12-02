package defpackage;
public final class yxb implements Runnable {
    public final byte a;
    public final iyb b;

    public yxb(iyb iybVar, byte b) {
        this.a = b;
        this.b = iybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iyb iybVar = this.b;
        switch (b) {
            case 0:
                gyb gybVar = iybVar.N;
                if (gybVar != null) {
                    long j = gybVar.a;
                    if (j > 0) {
                        iybVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                byb bybVar = iybVar.a;
                if (bybVar != null) {
                    bybVar.S1();
                    return;
                }
                return;
            default:
                byb bybVar2 = iybVar.a;
                if (bybVar2 != null) {
                    bybVar2.V();
                    return;
                }
                return;
        }
    }
}
