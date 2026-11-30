package defpackage;
public final class xb1 implements Runnable {
    public final byte a;
    public final zdb b;

    public xb1(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zdb zdbVar = this.b;
        switch (b) {
            case 0:
                zdbVar.n();
                return;
            case 1:
                zdbVar.K0 = false;
                zdbVar.L0 = Integer.MIN_VALUE;
                zdbVar.invalidate();
                zdbVar.S0.setVisibility(0);
                zdbVar.T0.setVisibility(0);
                return;
            default:
                jeb jebVar = zdbVar.S1;
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.P = false;
                    ydbVar.b();
                    ydb ydbVar2 = jebVar.Y0;
                    ydbVar2.m(0L);
                    avb avbVar = ydbVar2.G;
                    if (avbVar != null) {
                        avbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
