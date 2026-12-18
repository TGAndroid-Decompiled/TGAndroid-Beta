package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class wsb extends ox3 {
    public final qtb f0;

    public wsb(qtb qtbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = qtbVar;
    }

    @Override
    public final void k0(boolean z) {
        qtb qtbVar = this.f0;
        qtbVar.s1.b(qtbVar.g1.getText());
        qtbVar.s1.a(false, z, qtbVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        tl9 tl9Var = this.f0.S0;
        if (tl9Var != null) {
            tl9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        qtb qtbVar = this.f0;
        qtbVar.J0.setValue(isDual());
        icc iccVar = qtbVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        iccVar.setContentDescription(on6.M0(i, null));
        qtbVar.e0(qtbVar.B());
    }
}
