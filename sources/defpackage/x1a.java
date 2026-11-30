package defpackage;

import org.telegram.messenger.MediaController;
public final class x1a implements Runnable {
    public final byte a;
    public final c2a b;

    public x1a(c2a c2aVar, byte b) {
        this.a = b;
        this.b = c2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c2a c2aVar = this.b;
        switch (b) {
            case 0:
                x1a x1aVar = c2aVar.a0;
                jjc jjcVar = c2aVar.x;
                if (jjcVar != null) {
                    c2aVar.b0 = ((float) jjcVar.S()) / ((float) c2aVar.x.U());
                    b2a b2aVar = c2aVar.O;
                    if (b2aVar != null) {
                        b2aVar.Cc = (c2aVar.x.U() - c2aVar.x.S()) / 1000;
                        c2aVar.O.W3();
                        p2a seekBarWaveform = c2aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = c2aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            fc2 fc2Var = seekBarWaveform.n;
                            if (fc2Var != null) {
                                fc2Var.invalidate();
                            }
                        }
                    }
                    if (c2aVar.x.c0()) {
                        hl.r(x1aVar);
                        hl.e3(x1aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                c2aVar.c();
                return;
            case 2:
                c2aVar.b();
                return;
            default:
                if (c2aVar.d == null) {
                    hl.d3(new x1a(c2aVar, (byte) 2));
                    fc2 fc2Var2 = c2aVar.P;
                    if (fc2Var2 != null) {
                        fc2Var2.setVisibility(0);
                        c2aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
