package defpackage;

import org.telegram.messenger.MediaController;
public final class y4a implements Runnable {
    public final byte a;
    public final d5a b;

    public y4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                y4a y4aVar = d5aVar.a0;
                bnc bncVar = d5aVar.x;
                if (bncVar != null) {
                    d5aVar.b0 = ((float) bncVar.S()) / ((float) d5aVar.x.U());
                    c5a c5aVar = d5aVar.O;
                    if (c5aVar != null) {
                        c5aVar.Fc = (d5aVar.x.U() - d5aVar.x.S()) / 1000;
                        d5aVar.O.X3();
                        q5a seekBarWaveform = d5aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = d5aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            ld2 ld2Var = seekBarWaveform.n;
                            if (ld2Var != null) {
                                ld2Var.invalidate();
                            }
                        }
                    }
                    if (d5aVar.x.c0()) {
                        pl.r(y4aVar);
                        pl.f3(y4aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                d5aVar.c();
                return;
            case 2:
                d5aVar.b();
                return;
            default:
                if (d5aVar.d == null) {
                    pl.e3(new y4a(d5aVar, (byte) 2));
                    ld2 ld2Var2 = d5aVar.P;
                    if (ld2Var2 != null) {
                        ld2Var2.setVisibility(0);
                        d5aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
