package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class zfb extends jt3 {
    public final ugb c0;

    public zfb(ugb ugbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ugbVar;
    }

    @Override
    public final void k0(boolean z) {
        ugb ugbVar = this.c0;
        ugbVar.p1.b(ugbVar.d1.getText());
        ugbVar.p1.a(false, z, ugbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        la9 la9Var = this.c0.P0;
        if (la9Var != null) {
            la9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        ugb ugbVar = this.c0;
        ugbVar.G0.setValue(isDual());
        syb sybVar = ugbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        sybVar.setContentDescription(ve6.M0(i, null));
        ugbVar.e0(ugbVar.B());
    }
}
