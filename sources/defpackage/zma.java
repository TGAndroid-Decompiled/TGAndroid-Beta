package defpackage;

import android.content.Context;
public final class zma extends noa {
    public final toa h;

    public zma(toa toaVar, Context context) {
        super(toaVar, context);
        this.h = toaVar;
    }

    @Override
    public final void f() {
        super.f();
        toa toaVar = this.h;
        nna P = toaVar.P(0);
        if (P != null && P.n.getVisibility() == 0) {
            toaVar.L.f();
        }
    }
}
