package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class xdb extends jt3 {
    public final seb c0;

    public xdb(seb sebVar, Context context, boolean z) {
        super(context, z);
        this.c0 = sebVar;
    }

    @Override
    public final void k0(boolean z) {
        seb sebVar = this.c0;
        sebVar.p1.b(sebVar.d1.getText());
        sebVar.p1.a(false, z, sebVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        k89 k89Var = this.c0.P0;
        if (k89Var != null) {
            k89Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        seb sebVar = this.c0;
        sebVar.G0.setValue(isDual());
        pwb pwbVar = sebVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        pwbVar.setContentDescription(nd6.M0(i, null));
        sebVar.e0(sebVar.B());
    }
}
