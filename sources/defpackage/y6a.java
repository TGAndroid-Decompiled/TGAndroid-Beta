package defpackage;

import org.telegram.messenger.MediaController;
public final class y6a implements Runnable {
    public final byte a;
    public final d7a b;

    public y6a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 0:
                y6a y6aVar = d7aVar.a0;
                mpc mpcVar = d7aVar.x;
                if (mpcVar != null) {
                    d7aVar.b0 = ((float) mpcVar.S()) / ((float) d7aVar.x.U());
                    c7a c7aVar = d7aVar.O;
                    if (c7aVar != null) {
                        c7aVar.Jc = (d7aVar.x.U() - d7aVar.x.S()) / 1000;
                        d7aVar.O.a4();
                        s7a seekBarWaveform = d7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = d7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (d7aVar.x.c0()) {
                        bm.r(y6aVar);
                        bm.g3(y6aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                d7aVar.c();
                return;
            case 2:
                d7aVar.b();
                return;
            default:
                if (d7aVar.d == null) {
                    bm.f3(new y6a(d7aVar, (byte) 2));
                    yd2 yd2Var2 = d7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        d7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                return;
        }
    }
}
