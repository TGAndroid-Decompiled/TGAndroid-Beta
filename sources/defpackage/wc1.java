package defpackage;
public final class wc1 implements Runnable {
    public final byte a;
    public final ieb b;

    public wc1(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.n();
                return;
            case 1:
                iebVar.K0 = false;
                iebVar.L0 = Integer.MIN_VALUE;
                iebVar.invalidate();
                iebVar.S0.setVisibility(0);
                iebVar.T0.setVisibility(0);
                return;
            default:
                seb sebVar = iebVar.S1;
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.P = false;
                    hebVar.b();
                    heb hebVar2 = sebVar.Y0;
                    hebVar2.m(0L);
                    mvb mvbVar = hebVar2.G;
                    if (mvbVar != null) {
                        mvbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
