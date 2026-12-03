package defpackage;
public final class xxb implements Runnable {
    public final byte a;
    public final hyb b;

    public xxb(hyb hybVar, byte b) {
        this.a = b;
        this.b = hybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hyb hybVar = this.b;
        switch (b) {
            case 0:
                fyb fybVar = hybVar.N;
                if (fybVar != null) {
                    long j = fybVar.a;
                    if (j > 0) {
                        hybVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ayb aybVar = hybVar.a;
                if (aybVar != null) {
                    aybVar.S1();
                    return;
                }
                return;
            default:
                ayb aybVar2 = hybVar.a;
                if (aybVar2 != null) {
                    aybVar2.V();
                    return;
                }
                return;
        }
    }
}
