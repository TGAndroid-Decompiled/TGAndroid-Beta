package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final qh7 c;
    public final d76 d;

    public w30(a50 a50Var, d76 d76Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.d = d76Var;
        this.c = qh7Var;
    }

    @Override
    public final void run() {
        ArrayList s;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        d76 d76Var = this.d;
        qh7 qh7Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.H0(qh7Var, true, new v30(a50Var, d76Var, (byte) 4), false);
                return;
            case 1:
                long e = yuc.h(a50Var.a).e();
                int i = yuc.w0;
                int i2 = a50Var.a;
                if (i != i2) {
                    a50Var.y2.P0(i2);
                }
                if (qh7Var.i1() < 0) {
                    if (qh7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) qh7Var.I0();
                        s = null;
                    }
                    d76Var.v();
                    yw2.v(null, 2131753863, new b61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                    return;
                }
                s = jz6.s(qh7Var);
                tL_document = null;
                int i3 = a50Var.a;
                if (s != null) {
                    epa.B(i3).p0(s, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    epa B = epa.B(i3);
                    cpa e2 = cpa.e(tL_document, null, qh7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, a50Var.o2, false);
                    e = e;
                    B.q0(e2);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    b61 b0 = b61.b0(R);
                    if (e == yuc.h(a50Var.a).e()) {
                        a0 = uo6.M0(2131750378, null);
                    } else if (e > 0) {
                        a0 = uo6.a0(null, null, 2131750377, im3.s(e));
                    } else {
                        a0 = uo6.a0(null, null, 2131750382, im3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                d76Var.v();
                yw2.v(null, 2131753863, new b61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                return;
            case 2:
                a50Var.G0(qh7Var);
                d76Var.v();
                return;
            case 3:
                d76Var.v();
                a50Var.C0(qh7Var);
                return;
            case 4:
                d76Var.v();
                a50Var.L0(qh7Var);
                return;
            case 5:
                a50Var.H0(qh7Var, false, new w30(a50Var, qh7Var, d76Var, (byte) 8), false);
                return;
            case 6:
                d76Var.v();
                a50Var.C0(qh7Var);
                return;
            case 7:
                d76Var.v();
                a50Var.L0(qh7Var);
                return;
            default:
                xp7 xp7Var = a50Var.o2;
                TLRPC.Document a = xp7Var.a();
                xp7Var.c.remove(qh7Var);
                if (xp7Var.a() != a) {
                    xp7Var.e();
                }
                a50Var.p2.remove(qh7Var);
                a50Var.s1.f();
                d76Var.v();
                a50Var.K0(false);
                yw2.v(null, 2131753865, new b61((FrameLayout) a50Var.b, a50Var.K0), 2131624068, 36);
                return;
        }
    }

    public w30(a50 a50Var, qh7 qh7Var, d76 d76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = qh7Var;
        this.d = d76Var;
    }
}
