package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class x3c implements c02, rf7, uv7, kb9 {
    public final w4c a;

    public x3c(w4c w4cVar) {
        this.a = w4cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.J0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        w4c w4cVar = this.a;
        w4cVar.V0.j(w4cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        return this.a.I0(view, f);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        int i = e8dVar.a.f(519).d;
        w4c w4cVar = this.a;
        w4cVar.h1 = i;
        s4c s4cVar = w4cVar.s0;
        if (s4cVar != null) {
            s4cVar.setPadding(0, 0, 0, i);
        }
        z2c z2cVar = w4cVar.n;
        if (z2cVar != null) {
            ((TextView) z2cVar.d).setTranslationY((-w4cVar.h1) - w4cVar.g1);
        }
        w4cVar.h.setTranslationY(((-w4cVar.Y0) - w4cVar.h1) - w4cVar.g1);
        w4cVar.B0();
        return e8d.b;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }
}
