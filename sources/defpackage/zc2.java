package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class zc2 implements Runnable {
    public final byte a;
    public final ld2 b;

    public zc2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                fd2 fd2Var = this.b.ib;
                if (fd2Var != null) {
                    fd2Var.r();
                    return;
                }
                return;
            default:
                ld2 ld2Var = this.b;
                zc2 zc2Var = ld2Var.Mb;
                e97 e97Var = ld2Var.T5;
                if (e97Var != null && (z2 = ld2Var.z2(e97Var)) != ld2Var.k3) {
                    ld2Var.k3 = z2;
                    if (!z2) {
                        pl.f3(zc2Var, 1000L);
                        ld2Var.vb = true;
                        int M = ld2Var.e7 - pl.M(91.0f);
                        ld2Var.h3 = new StaticLayout(TextUtils.ellipsize(ag6.M0(2131753951, null), lvb.H2, M, TextUtils.TruncateAt.END), lvb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        e97 e97Var2 = ld2Var.T5;
                        ld2Var.T5 = null;
                        ld2Var.z3(e97Var2, ld2Var.L, ld2Var.G, ld2Var.F, ld2Var.H, false);
                    }
                }
                if (ld2Var.k3) {
                    ld2Var.invalidate();
                    ld2Var.vb = false;
                    return;
                }
                RectF rectF = ld2Var.f4;
                ld2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (ld2Var.vb) {
                    pl.f3(zc2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
