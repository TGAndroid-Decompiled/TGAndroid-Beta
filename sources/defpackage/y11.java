package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class y11 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final h31 b;

    public y11(h31 h31Var, boolean z) {
        this.b = h31Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        d21 d21Var;
        int i9;
        h31 h31Var = this.b;
        l21 l21Var = h31Var.e;
        l21Var.removeOnLayoutChangeListener(this);
        if (h31Var.m) {
            l21Var.onShow();
            e eVar = h31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof hnc)) {
                eVar = ((hnc) eVar).b0();
            }
            FrameLayout frameLayout = h31Var.h;
            if (eVar == null || (d21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof d21) {
                        d21Var = (d21) tag;
                    }
                }
                d21Var = null;
            }
            h31Var.q = d21Var;
            if (d21Var == null && eVar != null) {
                d21Var = new jg0(eVar, (byte) 1);
                h31Var.q = d21Var;
            }
            qua quaVar = h31Var.d;
            if (quaVar == null || !quaVar.f) {
                if (d21Var != null) {
                    i9 = d21Var.e(h31Var.a);
                } else {
                    i9 = 0;
                }
                h31Var.p = i9;
            }
            d21 d21Var2 = h31Var.q;
            if (d21Var2 != null) {
                d21Var2.g(h31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(h31Var);
            }
            if (fg7.e1().getBoolean("view_animations", true) && !h31Var.t) {
                if (l21Var != null && h31Var.r == null) {
                    h31Var.r = l21Var.createTransition();
                }
                l21Var.transitionRunningEnter = true;
                l21Var.delegate = h31Var.q;
                l21Var.invalidate();
                k21 k21Var = h31Var.r;
                Objects.requireNonNull(l21Var);
                k21Var.c(l21Var, new v11(l21Var, (byte) 1), new gs0(this, (byte) 11), new w52((byte) 2, this, z));
                return;
            }
            d21 d21Var3 = h31Var.q;
            l21Var.delegate = d21Var3;
            if (d21Var3 != null && !z) {
                d21Var3.b(l21Var.getHeight());
            }
            h31Var.l();
            l21Var.onEnterTransitionStart();
            l21Var.onEnterTransitionEnd();
            if (h31Var.v) {
                h31Var.i(true);
            }
        }
    }
}
