package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wr1 extends s4f {
    public final byte a;
    public final Object b;

    public wr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        a77 a77Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.M9 = !z;
                if (z) {
                    if (cv1Var.x9 != null) {
                        cv1Var.Ac(0.0f);
                        cv1Var.x9 = null;
                    }
                    cv1Var.y9 = false;
                    cv1Var.E9 = false;
                    us1 us1Var = cv1Var.G9;
                    if (us1Var != null) {
                        hl.r(us1Var.I);
                        us1Var.a();
                    }
                }
                cv1Var.cd();
                return;
            case 1:
                v77 v77Var = (v77) obj;
                p77 p77Var = v77Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v77Var.s;
                b87 b87Var = v77Var.d0;
                if (b87Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (p77Var.v - p77Var.u > ef7.s1(b87Var.x).l4.W1.f()) {
                        v77Var.f();
                        return;
                    } else {
                        fqb fqbVar = p77Var.W;
                        if (fqbVar != null) {
                            a77Var = ((fc2) fqbVar).getMessageObject();
                        }
                        a77 a = v77Var.a(a77Var);
                        e77 e77Var = b87Var.d;
                        if (e77Var.d == null) {
                            int i = p77Var.u;
                            e77Var.e = i;
                            int i2 = p77Var.v;
                            e77Var.f = i2;
                            e77Var.d = ru1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(v77Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                t98 t98Var = (t98) obj;
                p98 p98Var = t98Var.G1;
                boolean w = t98Var.A0.W.w();
                jgb jgbVar = ((agb) p98Var).d;
                jgbVar.j1 = w;
                jgbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                cv1 cv1Var = (cv1) this.b;
                aVar = ((e) cv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cv1Var).actionBar;
                    if (aVar2.y()) {
                        cv1Var.K5(false);
                    }
                }
                cv1Var.h6();
                cv1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}
