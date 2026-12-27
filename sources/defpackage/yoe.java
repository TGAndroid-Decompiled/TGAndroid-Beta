package defpackage;

import android.view.View;
public final class yoe implements do9, eo9 {
    public final epe a;

    public yoe(epe epeVar) {
        this.a = epeVar;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        epe epeVar = this.a;
        dpe dpeVar = epeVar.H;
        if (dpeVar == null || dpeVar.b()) {
            cpe cpeVar = (cpe) view;
            if (i == epeVar.J && epeVar.H != null) {
                return;
            }
            khe kheVar = epeVar.p0;
            if (kheVar != null && ((Boolean) kheVar.h(Integer.valueOf(cpeVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            epeVar.f(cpeVar.a.a, i);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        khe kheVar = this.a.b;
        if (kheVar == null) {
            return false;
        }
        return ((Boolean) kheVar.h(Integer.valueOf(((cpe) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
