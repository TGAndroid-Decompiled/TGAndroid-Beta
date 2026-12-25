package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class ztb extends uy3 {
    public final uub f0;

    public ztb(uub uubVar, Context context, boolean z) {
        super(context, z);
        this.f0 = uubVar;
    }

    @Override
    public final void k0(boolean z) {
        uub uubVar = this.f0;
        uubVar.s1.b(uubVar.g1.getText());
        uubVar.s1.a(false, z, uubVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        nm9 nm9Var = this.f0.S0;
        if (nm9Var != null) {
            nm9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        uub uubVar = this.f0;
        uubVar.J0.setValue(isDual());
        edc edcVar = uubVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        edcVar.setContentDescription(uo6.M0(i, null));
        uubVar.e0(uubVar.B());
    }
}
