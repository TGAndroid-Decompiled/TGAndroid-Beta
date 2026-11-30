package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class w48 extends de0 implements wq3 {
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
    public sj7 S;
    public int T;
    public kub U;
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
    public final void M(String str) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w48.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hl.M(100.0f), hl.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        w48 w48Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            w48Var = this;
            w48Var.i(1, 0L, mp5.c(zc4.x(tL_wallPaper.document.thumbs, hl.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            w48Var = this;
            w48Var.setImageDrawable(null);
        }
        w48Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File K;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof yq6) {
                yq6 yq6Var = (yq6) obj;
                TLRPC.Photo photo = yq6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = zc4.x(photo.sizes, this.V, true, null, false);
                    zc4.H(i);
                    K = zc4.K(x, null, true, true);
                    str = zc4.s(null, x);
                } else {
                    K = lp5.w(yq6Var.C);
                    str = K.getName();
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
            String s = zc4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            zc4.H(i);
            K = zc4.K(tL_wallPaper.document, null, true, true);
            str = s;
        }
        if (K.exists()) {
            yq3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        yq3.q(i).a(str, null, this);
        zc4.H(i).T(str);
        Float s2 = lp5.z().s(str);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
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
