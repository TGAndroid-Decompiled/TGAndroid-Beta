package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class xkb extends qv3 {
    public final rlb f0;

    public xkb(rlb rlbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = rlbVar;
    }

    @Override
    public final void k0(boolean z) {
        rlb rlbVar = this.f0;
        rlbVar.s1.b(rlbVar.g1.getText());
        rlbVar.s1.a(false, z, rlbVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        vf9 vf9Var = this.f0.S0;
        if (vf9Var != null) {
            vf9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        rlb rlbVar = this.f0;
        rlbVar.J0.setValue(isDual());
        tre treVar = rlbVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        treVar.setContentDescription(fj6.M0(i, null));
        rlbVar.e0(rlbVar.B());
    }
}
