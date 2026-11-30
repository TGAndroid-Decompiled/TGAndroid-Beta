package defpackage;
public final class xb1 implements Runnable {
    public final byte a;
    public final gfb b;

    public xb1(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                gfbVar.n();
                return;
            case 1:
                gfbVar.K0 = false;
                gfbVar.L0 = Integer.MIN_VALUE;
                gfbVar.invalidate();
                gfbVar.S0.setVisibility(0);
                gfbVar.T0.setVisibility(0);
                return;
            default:
                qfb qfbVar = gfbVar.S1;
                ffb ffbVar = qfbVar.Y0;
                if (ffbVar != null) {
                    ffbVar.P = false;
                    ffbVar.b();
                    ffb ffbVar2 = qfbVar.Y0;
                    ffbVar2.m(0L);
                    hwb hwbVar = ffbVar2.G;
                    if (hwbVar != null) {
                        hwbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
