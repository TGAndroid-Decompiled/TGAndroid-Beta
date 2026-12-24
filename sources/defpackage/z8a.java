package defpackage;

import org.telegram.messenger.MediaController;
public final class z8a implements Runnable {
    public final byte a;
    public final e9a b;

    public z8a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                z8a z8aVar = e9aVar.a0;
                ctc ctcVar = e9aVar.x;
                if (ctcVar != null) {
                    e9aVar.b0 = ((float) ctcVar.S()) / ((float) e9aVar.x.U());
                    d9a d9aVar = e9aVar.O;
                    if (d9aVar != null) {
                        d9aVar.Qc = (e9aVar.x.U() - e9aVar.x.S()) / 1000;
                        e9aVar.O.l4();
                        t9a seekBarWaveform = e9aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = e9aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (e9aVar.x.c0()) {
                        bm.r(z8aVar);
                        bm.h3(z8aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                e9aVar.c();
                return;
            case 2:
                e9aVar.b();
                return;
            default:
                if (e9aVar.d == null) {
                    bm.g3(new z8a(e9aVar, (byte) 2));
                    yd2 yd2Var2 = e9aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        e9aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                return;
        }
    }
}
