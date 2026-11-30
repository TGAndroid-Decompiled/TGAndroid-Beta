package defpackage;
public final class yvb implements Runnable {
    public final byte a;
    public final hwb b;

    public yvb(hwb hwbVar, byte b) {
        this.a = b;
        this.b = hwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hwb hwbVar = this.b;
        switch (b) {
            case 0:
                fwb fwbVar = hwbVar.N;
                if (fwbVar != null) {
                    long j = fwbVar.a;
                    if (j > 0) {
                        hwbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bwb bwbVar = hwbVar.a;
                if (bwbVar != null) {
                    bwbVar.S1();
                    return;
                }
                return;
            default:
                bwb bwbVar2 = hwbVar.a;
                if (bwbVar2 != null) {
                    bwbVar2.V();
                    return;
                }
                return;
        }
    }
}
