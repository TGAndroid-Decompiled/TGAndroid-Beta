package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class wr9 extends xr9 implements us3, zu7 {
    public final pa7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final o6a c0;
    public final TextPaint d0;
    public StaticLayout e0;
    public StaticLayout f0;
    public String g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public final RectF p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public final int t0;

    public wr9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(bt9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.h0 = M;
        int M2 = bm.M(9.0f);
        this.i0 = M2;
        int M3 = bm.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        pa7 pa7Var = (pa7) bt9Var.m.get(pageblockaudio);
        this.Z = pa7Var;
        if (pa7Var != null) {
            document = pa7Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = ws3.q(bt9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        o6a o6aVar = new o6a(null);
        this.c0 = o6aVar;
        o6aVar.h = new qj9(this, (byte) 7);
        l0();
        m0(false);
    }

    @Override
    public final void C(boolean z) {
        m0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override
    public final boolean R() {
        return this.c0.e;
    }

    @Override
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        bt9 bt9Var = this.a;
        int i = bt9Var.a;
        int i2 = bt9Var.a;
        dv7.f(i).b(this, dv7.j2);
        dv7.f(i2).b(this, dv7.h2);
        dv7.f(i2).b(this, dv7.i2);
        dv7.f(i2).b(this, dv7.g2);
    }

    @Override
    public final void W() {
        bt9 bt9Var = this.a;
        ws3.q(bt9Var.a).v(this);
        int i = bt9Var.a;
        dv7.f(i).n(this, dv7.j2);
        dv7.f(i).n(this, dv7.h2);
        dv7.f(i).n(this, dv7.i2);
        dv7.f(i).n(this, dv7.g2);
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
        Drawable drawable;
        if (this.Z != null && this.a0 != null) {
            int i11 = this.n0;
            int i12 = this.c;
            bt9 bt9Var = this.a;
            if (i11 != i12 + bt9Var.S + bt9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-bt9Var.S, 0.0f);
            if (bt9Var.D()) {
                i = nwb.Ec;
            } else {
                i = nwb.Ze;
            }
            if (bt9Var.D()) {
                i2 = nwb.Fc;
            } else {
                i2 = nwb.af;
            }
            if (bt9Var.D()) {
                i3 = nwb.Gb;
            } else {
                i3 = nwb.ld;
            }
            if (bt9Var.D()) {
                i4 = nwb.Hb;
            } else {
                i4 = nwb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (bt9Var.D()) {
                i5 = nwb.uc;
            } else {
                i5 = nwb.se;
            }
            radialProgress2.d = nwb.w0(i5, bt9Var.D);
            radialProgress2.draw(canvas);
            if (bt9Var.D()) {
                i6 = nwb.nc;
            } else {
                i6 = nwb.le;
            }
            int w0 = nwb.w0(i6, bt9Var.D);
            if (bt9Var.D()) {
                i7 = nwb.oc;
            } else {
                i7 = nwb.me;
            }
            int w02 = nwb.w0(i7, bt9Var.D);
            if (bt9Var.D()) {
                i8 = nwb.qc;
            } else {
                i8 = nwb.oe;
            }
            int w03 = nwb.w0(i8, bt9Var.D);
            if (bt9Var.D()) {
                i9 = nwb.qc;
            } else {
                i9 = nwb.oe;
            }
            int w04 = nwb.w0(i9, bt9Var.D);
            if (bt9Var.D()) {
                i10 = nwb.pc;
            } else {
                i10 = nwb.ne;
            }
            int w05 = nwb.w0(i10, bt9Var.D);
            o6a o6aVar = this.c0;
            o6aVar.f(w0, w02, w03, w04, w05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            o6aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(bm.M(54.0f) + i13, bm.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(bm.M(54.0f) + i13, this.l0 - bm.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (bt9Var.D()) {
                    iwb iwbVar = bt9Var.D;
                    if (iwbVar != null) {
                        drawable = iwbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = nwb.Q0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = nwb.c4;
                }
                int M = (this.n0 + this.b.right) - bm.M(32.0f);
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
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pa7 pa7Var;
        pa7 pa7Var2 = this.Z;
        if (pa7Var2 != null) {
            if (i == dv7.j2) {
                m0(true);
            } else if (i != dv7.h2 && i != dv7.i2) {
                if (i == dv7.g2 && pa7Var2.f1() == ((Integer) objArr[0]).intValue() && (pa7Var = MediaController.z().v0) != null) {
                    pa7Var2.b0 = pa7Var.b0;
                    pa7Var2.i0 = pa7Var.i0;
                    pa7Var2.j0 = pa7Var.j0;
                    n0();
                }
            } else {
                m0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.t0;
    }

    @Override
    public final void h(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.b0.o(true, Math.min(1.0f, f));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        bt9 bt9Var;
        vd2 vd2Var;
        pd2 pd2Var;
        if (this.a0 != null && (vd2Var = (bt9Var = this.a).E) != null && (pd2Var = bt9Var.F) != null && pd2Var.X1(vd2Var)) {
            return true;
        }
        return false;
    }

    public final int k0() {
        byte b = this.q0;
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

    public final void l0() {
        float f;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        bt9 bt9Var = this.a;
        this.n0 = this.c + bt9Var.S + bt9Var.T;
        this.o0 = j0();
        int M = bm.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = k10.d(f, i3, 0);
        pa7 pa7Var = this.Z;
        if (pa7Var != null) {
            str = pa7Var.x1(false);
        } else {
            str = null;
        }
        if (pa7Var != null) {
            str2 = pa7Var.z1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - bm.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(bh4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new pgc(bm.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(bm.M(16.0f));
            int M2 = bm.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, nwb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, bm.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = hf4.s(null, document);
        byte b = 1;
        if (document == null) {
            L = null;
        } else {
            hf4.H(i);
            L = hf4.L(document, null, true, true);
        }
        if (L != null && L.exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        pa7 pa7Var = this.Z;
        if (z2) {
            ws3.q(i).v(this);
            if (MediaController.z().H(pa7Var) && !MediaController.z().G()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ws3.q(i).a(s, null, this);
            if (bna.w0 && pa7Var != null && pa7Var.J3() && !pa7.S5(pa7Var.k) && !gi3.B(pa7.B0(pa7Var.k))) {
                if (!MediaController.z().H(pa7Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!hf4.H(i).U(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = vs5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                    radialProgress2.o(z, f);
                    radialProgress2.setIcon(k0(), true, z);
                }
            }
        }
        n0();
    }

    public final void n0() {
        pa7 pa7Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (pa7Var = this.Z) != null) {
            o6a o6aVar = this.c0;
            if (!o6aVar.e) {
                o6aVar.g(pa7Var.b0);
            }
            if (MediaController.z().H(pa7Var)) {
                i = pa7Var.i0;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 < document.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) documentAttribute.duration;
                            break;
                        }
                        i3++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = bm.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(bm.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            bt9 bt9Var = this.a;
            if (bt9Var.D()) {
                i2 = nwb.Wc;
            } else {
                i2 = nwb.Vc;
            }
            textPaint.setColor(nwb.w0(i2, bt9Var.D));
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
