package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class zkb extends av3 {
    public final ulb c0;

    public zkb(ulb ulbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ulbVar;
    }

    @Override
    public final void k0(boolean z) {
        ulb ulbVar = this.c0;
        ulbVar.p1.b(ulbVar.d1.getText());
        ulbVar.p1.a(false, z, ulbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        ve9 ve9Var = this.c0.P0;
        if (ve9Var != null) {
            ve9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        ulb ulbVar = this.c0;
        ulbVar.G0.setValue(isDual());
        w3c w3cVar = ulbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        w3cVar.setContentDescription(hi6.M0(i, null));
        ulbVar.e0(ulbVar.B());
    }
}
