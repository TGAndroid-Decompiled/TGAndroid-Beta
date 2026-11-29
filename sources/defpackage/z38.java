package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class z38 extends df0 implements qr3 {
    public RectF H;
    public RadialProgress2 I;
    public TLRPC.TL_wallPaper J;
    public int K;
    public LinearGradient L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public Paint R;
    public lj7 S;
    public int T;
    public ptb U;
    public int V;

    @Override
    public final void A(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            if (z) {
                this.I.setIcon(4, false, true);
            } else {
                v(tL_wallPaper2, true, z);
            }
        }
    }

    @Override
    public final void N(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            v(tL_wallPaper2, false, true);
        }
    }

    @Override
    public int getObserverTag() {
        return this.T;
    }

    @Override
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) && radialProgress2.i.q != 10) {
            v(tL_wallPaper2, false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z38.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hm.L(100.0f), hm.L(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        z38 z38Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            z38Var = this;
            z38Var.i(1, 0L, ep5.c(ad4.w(tL_wallPaper.document.thumbs, hm.L(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            z38Var = this;
            z38Var.setImageDrawable(null);
        }
        z38Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File J;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof pq6) {
                pq6 pq6Var = (pq6) obj;
                TLRPC.Photo photo = pq6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize w = ad4.w(photo.sizes, this.V, true, null, false);
                    ad4.G(i);
                    J = ad4.J(w, null, true, true);
                    str = ad4.r(null, w);
                } else {
                    J = dp5.w(pq6Var.C);
                    str = J.getName();
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
        } else {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String r = ad4.r(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(r)) {
                return;
            }
            ad4.G(i);
            J = ad4.J(tL_wallPaper.document, null, true, true);
            str = r;
        }
        if (J.exists()) {
            sr3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        sr3.q(i).a(str, null, this);
        ad4.G(i).S(str);
        Float s = dp5.z().s(str);
        if (s != null) {
            radialProgress2.o(z2, s.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            v(tL_wallPaper, false, z);
        } else {
            this.I.setIcon(4, false, z);
        }
        super.invalidate();
    }

    @Override
    public final void l(long j, long j2) {
    }
}
