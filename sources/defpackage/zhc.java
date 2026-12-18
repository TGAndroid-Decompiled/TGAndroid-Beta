package defpackage;
public final class zhc implements Runnable {
    public final byte a;
    public final aic b;

    public zhc(aic aicVar, byte b) {
        this.a = b;
        this.b = aicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                aicVar.F = null;
                if (aicVar.G != -1) {
                    aicVar.H.getNotificationCenter().j(aicVar.G);
                    aicVar.G = -1;
                    return;
                }
                return;
            default:
                aicVar.F = null;
                if (aicVar.G != -1) {
                    aicVar.H.getNotificationCenter().j(aicVar.G);
                    aicVar.G = -1;
                    return;
                }
                return;
        }
    }
}
