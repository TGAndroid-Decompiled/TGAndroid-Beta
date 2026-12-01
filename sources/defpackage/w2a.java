package defpackage;

import org.telegram.messenger.MediaController;
public final class w2a implements Runnable {
    public final byte a;
    public final b3a b;

    public w2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 0:
                w2a w2aVar = b3aVar.a0;
                lkc lkcVar = b3aVar.x;
                if (lkcVar != null) {
                    b3aVar.b0 = ((float) lkcVar.S()) / ((float) b3aVar.x.U());
                    a3a a3aVar = b3aVar.O;
                    if (a3aVar != null) {
                        a3aVar.Cc = (b3aVar.x.U() - b3aVar.x.S()) / 1000;
                        b3aVar.O.W3();
                        o3a seekBarWaveform = b3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = b3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yc2 yc2Var = seekBarWaveform.n;
                            if (yc2Var != null) {
                                yc2Var.invalidate();
                            }
                        }
                    }
                    if (b3aVar.x.c0()) {
                        gl.r(w2aVar);
                        gl.e3(w2aVar, 16L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                b3aVar.c();
                return;
            case 2:
                b3aVar.b();
                return;
            default:
                if (b3aVar.d == null) {
                    gl.d3(new w2a(b3aVar, (byte) 2));
                    yc2 yc2Var2 = b3aVar.P;
                    if (yc2Var2 != null) {
                        yc2Var2.setVisibility(0);
                        b3aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                return;
        }
    }
}
