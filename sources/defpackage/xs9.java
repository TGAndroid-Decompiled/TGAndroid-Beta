package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class xs9 extends ys9 implements it3, nv7 {
    public final ab7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final p7a c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public final TextPaint f0;
    public StaticLayout g0;
    public StaticLayout h0;
    public StaticLayout i0;
    public String j0;
    public float k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean s0;
    public final RectF t0;
    public byte u0;
    public int v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public final int z0;

    public xs9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(cu9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        this.f0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.l0 = M;
        int M2 = bm.M(9.0f);
        this.m0 = M2;
        int M3 = bm.M(44.0f);
        this.n0 = M3;
        this.r0 = -1;
        this.t0 = new RectF();
        this.v0 = -1;
        ab7 ab7Var = (ab7) cu9Var.m.get(pageblockaudio);
        this.Z = ab7Var;
        if (ab7Var != null) {
            document = ab7Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.z0 = kt3.q(cu9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.o(M - bm.M(2.0f), M2 - bm.M(2.0f), bm.M(2.0f) + M + M3, bm.M(2.0f) + M2 + M3);
        p7a p7aVar = new p7a(null);
        this.c0 = p7aVar;
        p7aVar.h = new tn9(this, (byte) 6);
        n0();
        o0(false);
    }

    @Override
    public final void C(boolean z) {
        o0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final void O(String str) {
        this.b0.n(true, 1.0f);
        o0(true);
    }

    @Override
    public final boolean R() {
        return this.c0.e;
    }

    @Override
    public final void U() {
        float f;
        View view = this.Y;
        if (view != null) {
            this.b0.l(view);
            this.c0.s = this.Y;
        }
        if (MediaController.y().H(this.Z)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.k0 = f;
        o0(false);
        cu9 cu9Var = this.a;
        int i = cu9Var.a;
        int i2 = cu9Var.a;
        rv7.f(i).b(this, rv7.j2);
        rv7.f(i2).b(this, rv7.h2);
        rv7.f(i2).b(this, rv7.i2);
        rv7.f(i2).b(this, rv7.g2);
    }

    @Override
    public final void W() {
        cu9 cu9Var = this.a;
        kt3.q(cu9Var.a).v(this);
        int i = cu9Var.a;
        rv7.f(i).n(this, rv7.j2);
        rv7.f(i).n(this, rv7.h2);
        rv7.f(i).n(this, rv7.i2);
        rv7.f(i).n(this, rv7.g2);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Drawable drawable;
        int i12;
        int i13;
        int i14;
        ab7 ab7Var = this.Z;
        if (ab7Var != null && this.a0 != null) {
            int i15 = this.r0;
            int i16 = this.c;
            cu9 cu9Var = this.a;
            if (i15 != i16 + cu9Var.S + cu9Var.T || this.s0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-cu9Var.S, 0.0f);
            if (cu9Var.D()) {
                i = cyb.yc;
            } else {
                i = cyb.Te;
            }
            if (cu9Var.D()) {
                i2 = cyb.zc;
            } else {
                i2 = cyb.Ue;
            }
            if (cu9Var.D()) {
                i3 = cyb.Ab;
            } else {
                i3 = cyb.fd;
            }
            if (cu9Var.D()) {
                i4 = cyb.Bb;
            } else {
                i4 = cyb.gd;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.f(i, i2, i3, i4);
            if (cu9Var.D()) {
                i5 = cyb.oc;
            } else {
                i5 = cyb.me;
            }
            radialProgress2.d = cyb.u0(i5, cu9Var.D);
            if (cu9Var.D()) {
                i6 = cyb.yc;
            } else {
                i6 = cyb.Te;
            }
            radialProgress2.k(cyb.u0(i6, cu9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.y().H(ab7Var);
            float f = this.k0;
            if (H) {
                if (f != 1.0f) {
                    this.k0 = Math.min(1.0f, f + 0.16f);
                    View view = this.Y;
                    if (view != null) {
                        view.invalidate();
                    }
                }
            } else if (f != 0.0f) {
                this.k0 = Math.max(0.0f, f - 0.16f);
                View view2 = this.Y;
                if (view2 != null) {
                    view2.invalidate();
                }
            }
            if (cu9Var.D()) {
                i7 = cyb.hc;
            } else {
                i7 = cyb.fe;
            }
            int u0 = cyb.u0(i7, cu9Var.D);
            if (cu9Var.D()) {
                i8 = cyb.ic;
            } else {
                i8 = cyb.ge;
            }
            int u02 = cyb.u0(i8, cu9Var.D);
            if (cu9Var.D()) {
                i9 = cyb.kc;
            } else {
                i9 = cyb.ie;
            }
            int u03 = cyb.u0(i9, cu9Var.D);
            if (cu9Var.D()) {
                i10 = cyb.kc;
            } else {
                i10 = cyb.ie;
            }
            int u04 = cyb.u0(i10, cu9Var.D);
            if (cu9Var.D()) {
                i11 = cyb.jc;
            } else {
                i11 = cyb.he;
            }
            int u05 = cyb.u0(i11, cu9Var.D);
            p7a p7aVar = this.c0;
            p7aVar.f(u0, u02, u03, u04, u05);
            float f2 = this.k0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.l0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.o0;
                    canvas.saveLayerAlpha(i19, this.p0, bm.M(24.0f) + i19 + this.q0, bm.M(30.0f) + this.p0, (int) (this.k0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.o0, this.p0);
                p7aVar.b(canvas);
                canvas.restore();
                if (this.i0 != null) {
                    if (cu9Var.D()) {
                        i14 = cyb.fc;
                    } else {
                        i14 = cyb.de;
                    }
                    int u06 = cyb.u0(i14, cu9Var.D);
                    TextPaint textPaint = this.d0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.k0));
                    canvas.save();
                    canvas.translate(bm.M(54.0f) + i18, bm.M(6.0f) + this.p0);
                    this.i0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.k0 < 1.0f && this.h0 != null) {
                if (cu9Var.D()) {
                    i13 = cyb.fc;
                } else {
                    i13 = cyb.de;
                }
                int u07 = cyb.u0(i13, cu9Var.D);
                TextPaint textPaint2 = this.f0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.k0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, bm.M(6.0f) + this.p0);
                this.h0.draw(canvas);
                canvas.restore();
            }
            if (this.g0 != null) {
                if (cu9Var.D()) {
                    i12 = cyb.ec;
                } else {
                    i12 = cyb.ce;
                }
                this.e0.setColor(cyb.u0(i12, cu9Var.D));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, this.p0 - bm.M(16.0f));
                this.g0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.s0;
            RectF rectF = this.t0;
            if (z) {
                if (cu9Var.D()) {
                    yxb yxbVar = cu9Var.D;
                    if (yxbVar != null) {
                        drawable = yxbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = cyb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = cyb.W3;
                }
                int M = (this.r0 + this.b.right) - bm.M(32.0f);
                int M2 = bm.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M, bm.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ab7 ab7Var;
        ab7 ab7Var2 = this.Z;
        if (ab7Var2 != null) {
            if (i == rv7.j2) {
                o0(true);
            } else if (i != rv7.h2 && i != rv7.i2) {
                if (i == rv7.g2 && ab7Var2.f1() == ((Integer) objArr[0]).intValue() && (ab7Var = MediaController.y().v0) != null) {
                    ab7Var2.b0 = ab7Var.b0;
                    ab7Var2.i0 = ab7Var.i0;
                    ab7Var2.j0 = ab7Var.j0;
                    p0();
                }
            } else {
                o0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.z0;
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.b0.n(true, Math.min(1.0f, f));
        int i = this.v0;
        if (i >= 0) {
            if (i == 1) {
                return;
            }
        } else if (this.u0 == 3) {
            return;
        }
        o0(true);
    }

    public final boolean j0() {
        cu9 cu9Var;
        yd2 yd2Var;
        sd2 sd2Var;
        if (this.a0 != null && (yd2Var = (cu9Var = this.a).E) != null && (sd2Var = cu9Var.F) != null && sd2Var.k2(yd2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        ab7 ab7Var;
        if (goa.w0 && (ab7Var = this.Z) != null && ab7Var.K3() && !ab7.V5(ab7Var.k) && !si3.B(ab7.B0(ab7Var.k))) {
            return true;
        }
        return false;
    }

    public final int l0() {
        TLRPC.Document document = this.a0;
        if (document == null) {
            return 0;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) documentAttribute.duration;
            }
        }
        return 0;
    }

    public final int m0() {
        byte b = this.u0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 3;
        }
        return 0;
    }

    public final void n0() {
        float f;
        String str;
        String str2;
        String str3;
        char c;
        char c2;
        cu9 cu9Var = this.a;
        this.r0 = this.c + cu9Var.S + cu9Var.T;
        this.s0 = j0();
        int M = bm.M(50.0f) + this.l0;
        int i = this.n0;
        int i2 = M + i;
        this.o0 = i2;
        int i3 = this.r0 - i2;
        if (this.s0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.q0 = o40.d(f, i3, 0);
        ab7 ab7Var = this.Z;
        if (ab7Var != null) {
            str = ab7Var.x1(false);
        } else {
            str = null;
        }
        if (ab7Var != null) {
            str2 = ab7Var.z1(false);
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = null;
        } else {
            String str4 = str;
            str = str2;
            str3 = str4;
        }
        int M2 = bm.M(50.0f) + this.q0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.m0;
        if (!isEmpty) {
            TextPaint textPaint = this.e0;
            textPaint.setTextSize(bm.M(16.0f));
            textPaint.setTypeface(bm.o());
            c2 = '\n';
            c = ' ';
            this.g0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.e0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.p0 = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.g0 = null;
            this.p0 = ((i - bm.M(30.0f)) / 2) + i4;
        }
        String h0 = bm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder m = o40.m(h0, " · ");
            m.append(str3.replace(c2, c));
            h0 = m.toString();
        }
        TextPaint textPaint2 = this.f0;
        textPaint2.setTextSize(bm.M(16.0f));
        this.h0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.f0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c0.h(this.q0, bm.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs9.o0(boolean):void");
    }

    public final void p0() {
        ab7 ab7Var;
        int l0;
        if (this.a0 != null && (ab7Var = this.Z) != null) {
            p7a p7aVar = this.c0;
            if (!p7aVar.e) {
                p7aVar.g(ab7Var.b0);
            }
            if (MediaController.y().H(ab7Var)) {
                l0 = ab7Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = bm.h0(l0, false, false);
            String str = this.j0;
            if (str == null || !str.equals(h0)) {
                this.j0 = h0;
                TextPaint textPaint = this.d0;
                textPaint.setTextSize(bm.M(16.0f));
                this.i0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            View view = this.Y;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
