package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class wfb extends it3 {
    public final rgb c0;

    public wfb(rgb rgbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = rgbVar;
    }

    @Override
    public final void k0(boolean z) {
        rgb rgbVar = this.c0;
        rgbVar.p1.b(rgbVar.d1.getText());
        rgbVar.p1.a(false, z, rgbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        ia9 ia9Var = this.c0.P0;
        if (ia9Var != null) {
            ia9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        rgb rgbVar = this.c0;
        rgbVar.G0.setValue(isDual());
        pyb pybVar = rgbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        pybVar.setContentDescription(ue6.M0(i, null));
        rgbVar.e0(rgbVar.B());
    }
}
