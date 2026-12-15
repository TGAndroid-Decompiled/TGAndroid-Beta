package defpackage;

import android.view.View;
public final class wsc implements sf9, tf9 {
    public final ctc a;

    public wsc(ctc ctcVar) {
        this.a = ctcVar;
    }

    @Override
    public final boolean c(int i, View view) {
        rmc rmcVar = this.a.b;
        if (rmcVar == null) {
            return false;
        }
        return ((Boolean) rmcVar.f(Integer.valueOf(((atc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ctc ctcVar = this.a;
        btc btcVar = ctcVar.E;
        if (btcVar == null || btcVar.b()) {
            atc atcVar = (atc) view;
            if (i == ctcVar.G && ctcVar.E != null) {
                return;
            }
            rmc rmcVar = ctcVar.m0;
            if (rmcVar != null && ((Boolean) rmcVar.f(Integer.valueOf(atcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            ctcVar.f(atcVar.a.a, i);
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
