package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final fi7 c;
    public final g76 d;

    public w30(a50 a50Var, g76 g76Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.d = g76Var;
        this.c = fi7Var;
    }

    @Override
    public final void run() {
        ArrayList r;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        g76 g76Var = this.d;
        fi7 fi7Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.H0(fi7Var, true, new v30(a50Var, g76Var, (byte) 4), false);
                return;
            case 1:
                long e = hwc.h(a50Var.a).e();
                int i = hwc.w0;
                int i2 = a50Var.a;
                if (i != i2) {
                    a50Var.y2.P0(i2);
                }
                if (fi7Var.i1() < 0) {
                    if (fi7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) fi7Var.I0();
                        r = null;
                    }
                    g76Var.v();
                    ax2.v(null, 2131753863, new d61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                    return;
                }
                r = yz6.r(fi7Var);
                tL_document = null;
                int i3 = a50Var.a;
                if (r != null) {
                    eqa.B(i3).p0(r, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    eqa B = eqa.B(i3);
                    cqa e2 = cqa.e(tL_document, null, fi7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, a50Var.o2, false);
                    e = e;
                    B.q0(e2);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    d61 b0 = d61.b0(R);
                    if (e == hwc.h(a50Var.a).e()) {
                        a0 = xo6.M0(2131750379, null);
                    } else if (e > 0) {
                        a0 = xo6.a0(null, null, 2131750378, km3.s(e));
                    } else {
                        a0 = xo6.a0(null, null, 2131750383, km3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                g76Var.v();
                ax2.v(null, 2131753863, new d61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                return;
            case 2:
                a50Var.G0(fi7Var);
                g76Var.v();
                return;
            case 3:
                g76Var.v();
                a50Var.C0(fi7Var);
                return;
            case 4:
                g76Var.v();
                a50Var.L0(fi7Var);
                return;
            case 5:
                a50Var.H0(fi7Var, false, new w30(a50Var, fi7Var, g76Var, (byte) 8), false);
                return;
            case 6:
                g76Var.v();
                a50Var.C0(fi7Var);
                return;
            case 7:
                g76Var.v();
                a50Var.L0(fi7Var);
                return;
            default:
                kq7 kq7Var = a50Var.o2;
                TLRPC.Document a = kq7Var.a();
                kq7Var.c.remove(fi7Var);
                if (kq7Var.a() != a) {
                    kq7Var.e();
                }
                a50Var.p2.remove(fi7Var);
                a50Var.s1.f();
                g76Var.v();
                a50Var.K0(false);
                ax2.v(null, 2131753865, new d61((FrameLayout) a50Var.b, a50Var.K0), 2131624068, 36);
                return;
        }
    }

    public w30(a50 a50Var, fi7 fi7Var, g76 g76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = fi7Var;
        this.d = g76Var;
    }
}
