package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class yub extends wy3 {
    public final svb f0;

    public yub(svb svbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = svbVar;
    }

    @Override
    public final void k0(boolean z) {
        svb svbVar = this.f0;
        svbVar.s1.b(svbVar.g1.getText());
        svbVar.s1.a(false, z, svbVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        nn9 nn9Var = this.f0.S0;
        if (nn9Var != null) {
            nn9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        svb svbVar = this.f0;
        svbVar.J0.setValue(isDual());
        oec oecVar = svbVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        oecVar.setContentDescription(xo6.M0(i, null));
        svbVar.e0(svbVar.B());
    }
}
