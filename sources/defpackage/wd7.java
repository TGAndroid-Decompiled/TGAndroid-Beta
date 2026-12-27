package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class wd7 extends ie7 {
    public final byte E = 0;
    public final Object F;

    public wd7(hx0 hx0Var, hx0 hx0Var2, FrameLayout frameLayout, long j) {
        super(hx0Var2, frameLayout, j, true);
        this.F = hx0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    hx0.h0((hx0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                m22 m22Var = (m22) obj;
                hmb hmbVar = m22Var.P1;
                if (this.e.isEmpty()) {
                    if (hmbVar.getVisibility() != 4) {
                        hmbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    m22Var.u1.O.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public wd7(m22 m22Var, e eVar, uz0 uz0Var, long j) {
        super(eVar, uz0Var, j, false);
        this.F = m22Var;
    }
}
