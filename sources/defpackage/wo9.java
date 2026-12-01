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
public final class wo9 extends xo9 implements qr3, kr7 {
    public final z77 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final m3a c0;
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

    public wo9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(bq9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.h0 = M;
        int M2 = gl.M(9.0f);
        this.i0 = M2;
        int M3 = gl.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        z77 z77Var = (z77) bq9Var.m.get(pageblockaudio);
        this.Z = z77Var;
        if (z77Var != null) {
            document = z77Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = sr3.q(bq9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        m3a m3aVar = new m3a(null);
        this.c0 = m3aVar;
        m3aVar.h = new tj9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override
    public final void B(boolean z) {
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
        bq9 bq9Var = this.a;
        int i = bq9Var.a;
        int i2 = bq9Var.a;
        or7.f(i).b(this, or7.h2);
        or7.f(i2).b(this, or7.f2);
        or7.f(i2).b(this, or7.g2);
        or7.f(i2).b(this, or7.e2);
    }

    @Override
    public final void W() {
        bq9 bq9Var = this.a;
        sr3.q(bq9Var.a).v(this);
        int i = bq9Var.a;
        or7.f(i).n(this, or7.h2);
        or7.f(i).n(this, or7.f2);
        or7.f(i).n(this, or7.g2);
        or7.f(i).n(this, or7.e2);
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
            bq9 bq9Var = this.a;
            if (i11 != i12 + bq9Var.S + bq9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-bq9Var.S, 0.0f);
            if (bq9Var.D()) {
                i = etb.Ec;
            } else {
                i = etb.Ze;
            }
            if (bq9Var.D()) {
                i2 = etb.Fc;
            } else {
                i2 = etb.af;
            }
            if (bq9Var.D()) {
                i3 = etb.Gb;
            } else {
                i3 = etb.ld;
            }
            if (bq9Var.D()) {
                i4 = etb.Hb;
            } else {
                i4 = etb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (bq9Var.D()) {
                i5 = etb.uc;
            } else {
                i5 = etb.se;
            }
            radialProgress2.d = etb.v0(i5, bq9Var.D);
            radialProgress2.draw(canvas);
            if (bq9Var.D()) {
                i6 = etb.nc;
            } else {
                i6 = etb.le;
            }
            int v0 = etb.v0(i6, bq9Var.D);
            if (bq9Var.D()) {
                i7 = etb.oc;
            } else {
                i7 = etb.me;
            }
            int v02 = etb.v0(i7, bq9Var.D);
            if (bq9Var.D()) {
                i8 = etb.qc;
            } else {
                i8 = etb.oe;
            }
            int v03 = etb.v0(i8, bq9Var.D);
            if (bq9Var.D()) {
                i9 = etb.qc;
            } else {
                i9 = etb.oe;
            }
            int v04 = etb.v0(i9, bq9Var.D);
            if (bq9Var.D()) {
                i10 = etb.pc;
            } else {
                i10 = etb.ne;
            }
            int v05 = etb.v0(i10, bq9Var.D);
            m3a m3aVar = this.c0;
            m3aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            m3aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + i13, gl.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + i13, this.l0 - gl.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (bq9Var.D()) {
                    atb atbVar = bq9Var.D;
                    if (atbVar != null) {
                        drawable = atbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = etb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = etb.c4;
                }
                int M = (this.n0 + this.b.right) - gl.M(32.0f);
                int M2 = gl.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M, gl.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.Z;
        if (z77Var2 != null) {
            if (i == or7.h2) {
                m0(true);
            } else if (i != or7.f2 && i != or7.g2) {
                if (i == or7.e2 && z77Var2.e1() == ((Integer) objArr[0]).intValue() && (z77Var = MediaController.z().v0) != null) {
                    z77Var2.b0 = z77Var.b0;
                    z77Var2.i0 = z77Var.i0;
                    z77Var2.j0 = z77Var.j0;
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
        bq9 bq9Var;
        yc2 yc2Var;
        sc2 sc2Var;
        if (this.a0 != null && (yc2Var = (bq9Var = this.a).E) != null && (sc2Var = bq9Var.F) != null && sc2Var.Z1(yc2Var)) {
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
        bq9 bq9Var = this.a;
        this.n0 = this.c + bq9Var.S + bq9Var.T;
        this.o0 = j0();
        int M = gl.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = m00.d(f, i3, 0);
        z77 z77Var = this.Z;
        if (z77Var != null) {
            str = z77Var.w1(false);
        } else {
            str = null;
        }
        if (z77Var != null) {
            str2 = z77Var.y1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - gl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(nf4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new edc(gl.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(gl.M(16.0f));
            int M2 = gl.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, etb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = gl.M(11.0f) + ((i - gl.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, gl.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = ud4.s(null, document);
        byte b = 1;
        if (document == null) {
            L = null;
        } else {
            ud4.H(i);
            L = ud4.L(document, null, true, true);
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
        z77 z77Var = this.Z;
        if (z2) {
            sr3.q(i).v(this);
            if (MediaController.z().H(z77Var) && !MediaController.z().G()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            sr3.q(i).a(s, null, this);
            if (wja.x0 && z77Var != null && z77Var.I3() && !z77.Q5(z77Var.k) && !bh3.B(z77.B0(z77Var.k))) {
                if (!MediaController.z().H(z77Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!ud4.H(i).U(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = hq5.z().s(s);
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
        z77 z77Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (z77Var = this.Z) != null) {
            m3a m3aVar = this.c0;
            if (!m3aVar.e) {
                m3aVar.g(z77Var.b0);
            }
            if (MediaController.z().H(z77Var)) {
                i = z77Var.i0;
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
            String h0 = gl.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(gl.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            bq9 bq9Var = this.a;
            if (bq9Var.D()) {
                i2 = etb.Wc;
            } else {
                i2 = etb.Vc;
            }
            textPaint.setColor(etb.v0(i2, bq9Var.D));
            View view = this.Y;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
