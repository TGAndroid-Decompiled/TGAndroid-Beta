package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class z3c implements c02, rf7, vv7, lb9 {
    public final y4c a;

    public z3c(y4c y4cVar) {
        this.a = y4cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        y4c y4cVar = this.a;
        y4cVar.V0.j(y4cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        int i = f8dVar.a.f(519).d;
        y4c y4cVar = this.a;
        y4cVar.h1 = i;
        u4c u4cVar = y4cVar.s0;
        if (u4cVar != null) {
            u4cVar.setPadding(0, 0, 0, i);
        }
        b3c b3cVar = y4cVar.n;
        if (b3cVar != null) {
            ((TextView) b3cVar.d).setTranslationY((-y4cVar.h1) - y4cVar.g1);
        }
        y4cVar.h.setTranslationY(((-y4cVar.Y0) - y4cVar.h1) - y4cVar.g1);
        y4cVar.C0();
        return f8d.b;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }
}
