package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class y1a extends p1a implements gx3 {
    public final TLRPC.Document c0;
    public final RadialProgress2 d0;
    public final ImageReceiver e0;
    public final Paint f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final RectF o0;
    public final boolean p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public final int u0;

    public y1a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(t2aVar, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = cn.M(16.0f);
        this.k0 = M;
        int M2 = cn.M(9.0f);
        int M3 = cn.M(42.0f);
        this.m0 = M3;
        this.n0 = cn.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        TLRPC.Document s = t2aVar.s(pageblockdocument.document_id);
        this.c0 = s;
        int M4 = cn.M(10.0f) + t2aVar.S;
        this.l0 = M4;
        boolean i3 = fi7.i3(s);
        this.p0 = i3;
        this.u0 = ix3.q(t2aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (i3) {
            M = ((cn.M(86.0f) - M3) / 2) + M4;
            M2 = cn.M(10.0f) + ((cn.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.p0(cn.M(6.0f));
        imageReceiver.C1 = true;
        if (i3) {
            TLRPC.PhotoSize y = ok4.y(s.thumbs, 320, false, null, true);
            imageReceiver.h0(M4, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            imageReceiver.c0(y != null ? xz5.c(y, s) : null, "86_86", wz5.i(s.thumbs), null, t2aVar.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void G(boolean z) {
        m0(true);
    }

    @Override
    public final int J() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.p0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return cn.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        t2a t2aVar = this.a;
        if (z) {
            i2 = cn.M(86.0f) + (this.l0 - t2aVar.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.k0 - t2aVar.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int L() {
        String D;
        String j0;
        int i;
        TLRPC.Document document = this.c0;
        if (document == null) {
            j0 = "";
            D = "";
        } else {
            D = ok4.D(document);
            j0 = cn.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.g0.measureText(D), this.h0.measureText(j0)));
        if (this.p0) {
            i = cn.M(107.0f);
        } else {
            i = this.k0 + this.m0 + this.n0;
        }
        int min = Math.min(this.c, Math.max(cn.M(220.0f), cn.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void S(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.o0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override
    public final void W() {
        this.e0.J();
        ix3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        eg2 eg2Var;
        xf2 xf2Var;
        Drawable drawable;
        int i4;
        TLRPC.Document document = this.c0;
        if (document == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        t2a t2aVar = this.a;
        canvas.translate(-t2aVar.S, 0.0f);
        boolean z = this.p0;
        int i5 = this.l0;
        if (z && !this.e0.g(canvas)) {
            if (t2aVar.D()) {
                i4 = l8c.tc;
            } else {
                i4 = l8c.re;
            }
            int u0 = l8c.u0(i4, t2aVar.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i5, cn.M(10.0f), cn.M(86.0f) + i5, cn.M(96.0f), cn.M(6.0f), cn.M(6.0f), paint);
        } else {
            canvas2 = canvas;
        }
        this.d0.draw(canvas2);
        if (t2aVar.D()) {
            i = l8c.qc;
        } else {
            i = l8c.oe;
        }
        this.g0.setColor(l8c.u0(i, t2aVar.D));
        if (t2aVar.D()) {
            i2 = l8c.dc;
        } else {
            i2 = l8c.Yd;
        }
        this.h0.setColor(l8c.u0(i2, t2aVar.D));
        if (z) {
            i3 = cn.M(97.0f) + i5;
        } else {
            i3 = this.k0 + this.m0 + this.n0;
        }
        int M = cn.M(11.0f);
        int M2 = cn.M(2.0f);
        canvas2.save();
        float f = i3;
        canvas2.translate(f, M);
        this.i0.draw(canvas2);
        canvas2.restore();
        canvas2.save();
        canvas2.translate(f, M2 + this.i0.getHeight() + M);
        this.j0.draw(canvas2);
        canvas2.restore();
        RectF rectF = this.o0;
        if (document != null && (eg2Var = t2aVar.E) != null && (xf2Var = t2aVar.F) != null && xf2Var.V1(eg2Var)) {
            if (t2aVar.D()) {
                h8c h8cVar = t2aVar.D;
                if (h8cVar != null) {
                    drawable = h8cVar.getDrawable("drawableMsgOutMenu");
                } else {
                    drawable = null;
                }
                if (drawable == null) {
                    drawable = l8c.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = l8c.W3;
            }
            int M3 = (this.t0 + this.b.right) - cn.M(32.0f);
            int M4 = cn.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas2);
            rectF.set(M3 - cn.M(8.0f), 0.0f, cn.M(8.0f) + drawable.getIntrinsicWidth() + M3, cn.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas2.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1a.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.u0;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.d0.n(true, min);
        if (this.q0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        t2a t2aVar = this.a;
        int i = t2aVar.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + t2aVar.S + t2aVar.T;
    }

    public final File k0() {
        TLRPC.Document document = this.c0;
        if (document == null) {
            return null;
        }
        t2a t2aVar = this.a;
        ok4.I(t2aVar.a);
        File M = ok4.M(document, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        ok4.I(t2aVar.a);
        return ok4.M(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String D;
        this.t0 = j0();
        if (this.p0) {
            i = cn.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int i3 = i + i2;
        int d = y50.d(48.0f, this.t0 - i3, cn.M(40.0f));
        t2a t2aVar = this.a;
        TextPaint textPaint = this.g0;
        dg9.p(textPaint, cn.M(t2aVar.M - 1));
        this.h0.setTextSize(cn.M(t2aVar.M - 3));
        String str = "";
        TLRPC.Document document = this.c0;
        if (document == null) {
            D = "";
        } else {
            D = ok4.D(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = cn.j0(document.size, false, false);
        }
        this.j0 = new StaticLayout(str, this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        t2a t2aVar = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            radialProgress2.d = l8c.u0(l8c.Sd, t2aVar.D);
        } else {
            if (t2aVar.D()) {
                i = l8c.yc;
            } else {
                i = l8c.Te;
            }
            if (t2aVar.D()) {
                i2 = l8c.zc;
            } else {
                i2 = l8c.Ue;
            }
            if (t2aVar.D()) {
                i3 = l8c.Ab;
            } else {
                i3 = l8c.fd;
            }
            if (t2aVar.D()) {
                i4 = l8c.Bb;
            } else {
                i4 = l8c.gd;
            }
            radialProgress2.f(i, i2, i3, i4);
            if (t2aVar.D()) {
                i5 = l8c.oc;
            } else {
                i5 = l8c.me;
            }
            radialProgress2.d = l8c.u0(i5, t2aVar.D);
        }
        String t = ok4.t(null, this.c0);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            ix3.q(t2aVar.a).v(this);
            this.q0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(t)) {
            ix3.q(t2aVar.a).a(t, null, this);
            float f = 0.0f;
            if (ok4.I(t2aVar.a).V(t)) {
                this.q0 = (byte) 2;
                Float s = wz5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.q0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
