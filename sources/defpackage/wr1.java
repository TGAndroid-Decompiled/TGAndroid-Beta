package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wr1 extends z2f {
    public final byte a;
    public final Object b;

    public wr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        y57 y57Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.L9 = !z;
                if (z) {
                    if (cv1Var.w9 != null) {
                        cv1Var.Ac(0.0f);
                        cv1Var.w9 = null;
                    }
                    cv1Var.x9 = false;
                    cv1Var.D9 = false;
                    us1 us1Var = cv1Var.F9;
                    if (us1Var != null) {
                        gl.r(us1Var.I);
                        us1Var.a();
                    }
                }
                cv1Var.cd();
                return;
            case 1:
                t67 t67Var = (t67) obj;
                n67 n67Var = t67Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t67Var.s;
                z67 z67Var = t67Var.d0;
                if (z67Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (n67Var.v - n67Var.u > ce7.s1(z67Var.x).l4.V1.f()) {
                        t67Var.f();
                        return;
                    } else {
                        xob xobVar = n67Var.W;
                        if (xobVar != null) {
                            y57Var = ((ec2) xobVar).getMessageObject();
                        }
                        y57 a = t67Var.a(y57Var);
                        c67 c67Var = z67Var.d;
                        if (c67Var.d == null) {
                            int i = n67Var.u;
                            c67Var.e = i;
                            int i2 = n67Var.v;
                            c67Var.f = i2;
                            c67Var.d = ru1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(t67Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                m88 m88Var = (m88) obj;
                i88 i88Var = m88Var.A1;
                boolean w = m88Var.u0.W.w();
                cfb cfbVar = ((teb) i88Var).d;
                cfbVar.j1 = w;
                cfbVar.U();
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
                    if (aVar2.z()) {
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
