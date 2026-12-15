package defpackage;

import android.view.View;
public final class ysc implements tf9, uf9 {
    public final etc a;

    public ysc(etc etcVar) {
        this.a = etcVar;
    }

    @Override
    public final boolean c(int i, View view) {
        tmc tmcVar = this.a.b;
        if (tmcVar == null) {
            return false;
        }
        return ((Boolean) tmcVar.f(Integer.valueOf(((ctc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        etc etcVar = this.a;
        dtc dtcVar = etcVar.E;
        if (dtcVar == null || dtcVar.b()) {
            ctc ctcVar = (ctc) view;
            if (i == etcVar.G && etcVar.E != null) {
                return;
            }
            tmc tmcVar = etcVar.m0;
            if (tmcVar != null && ((Boolean) tmcVar.f(Integer.valueOf(ctcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            etcVar.f(ctcVar.a.a, i);
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
