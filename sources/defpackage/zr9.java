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
public final class zr9 extends qr9 implements ss3 {
    public final TLRPC.Document Z;
    public final RadialProgress2 a0;
    public final ImageReceiver b0;
    public final Paint c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public StaticLayout f0;
    public StaticLayout g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final RectF l0;
    public final boolean m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public final int r0;

    public zr9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(us9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = am.M(16.0f);
        this.h0 = M;
        int M2 = am.M(9.0f);
        int M3 = am.M(42.0f);
        this.j0 = M3;
        this.k0 = am.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = us9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = am.M(10.0f) + us9Var.S;
        this.i0 = M4;
        boolean X2 = ca7.X2(s);
        this.m0 = X2;
        this.r0 = us3.q(us9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (X2) {
            M = ((am.M(86.0f) - M3) / 2) + M4;
            M2 = am.M(10.0f) + ((am.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(am.M(6.0f));
        imageReceiver.A1 = true;
        if (X2) {
            TLRPC.PhotoSize x = gf4.x(s.thumbs, 320, false, null, true);
            imageReceiver.i0(M4, am.M(10.0f), am.M(86.0f), am.M(86.0f));
            imageReceiver.d0(x != null ? vs5.c(x, s) : null, "86_86", us5.i(s.thumbs), null, us9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void C(boolean z) {
        m0(true);
    }

    @Override
    public final int J() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.m0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return am.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        us9 us9Var = this.a;
        if (z) {
            i2 = am.M(86.0f) + (this.i0 - us9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.h0 - us9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int L() {
        String C;
        String j0;
        int i;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = gf4.C(document);
            j0 = am.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0)));
        if (this.m0) {
            i = am.M(107.0f);
        } else {
            i = this.h0 + this.j0 + this.k0;
        }
        int min = Math.min(this.c, Math.max(am.M(220.0f), am.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void O(String str) {
        this.a0.o(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.b0;
        if (view != null) {
            this.a0.m(view);
            imageReceiver.p0(this.Y);
        }
        imageReceiver.I();
        m0(false);
    }

    @Override
    public final void W() {
        this.b0.K();
        us3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        int i3;
        td2 td2Var;
        nd2 nd2Var;
        int i4;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        us9 us9Var = this.a;
        canvas.translate(-us9Var.S, 0.0f);
        Drawable drawable = null;
        boolean z = this.m0;
        int i5 = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            if (us9Var.D()) {
                i4 = jwb.zc;
            } else {
                i4 = jwb.xe;
            }
            int w0 = jwb.w0(i4, us9Var.D);
            Paint paint = this.c0;
            paint.setColor(w0);
            canvas.drawRoundRect(i5, am.M(10.0f), am.M(86.0f) + i5, am.M(96.0f), am.M(6.0f), am.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        if (us9Var.D()) {
            i = jwb.wc;
        } else {
            i = jwb.ue;
        }
        this.d0.setColor(jwb.w0(i, us9Var.D));
        if (us9Var.D()) {
            i2 = jwb.jc;
        } else {
            i2 = jwb.ee;
        }
        this.e0.setColor(jwb.w0(i2, us9Var.D));
        if (z) {
            i3 = am.M(97.0f) + i5;
        } else {
            i3 = this.h0 + this.j0 + this.k0;
        }
        int M = am.M(11.0f);
        int M2 = am.M(2.0f);
        canvas.save();
        float f = i3;
        canvas.translate(f, M);
        this.f0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, M2 + this.f0.getHeight() + M);
        this.g0.draw(canvas);
        canvas.restore();
        RectF rectF = this.l0;
        if (document != null && (td2Var = us9Var.E) != null && (nd2Var = us9Var.F) != null && nd2Var.W1(td2Var)) {
            if (us9Var.D()) {
                ewb ewbVar = us9Var.D;
                if (ewbVar != null) {
                    drawable = ewbVar.getDrawable("drawableMsgOutMenu");
                }
                if (drawable == null) {
                    drawable = jwb.Q0("drawableMsgOutMenu");
                }
            } else {
                drawable = jwb.c4;
            }
            int M3 = (this.q0 + this.b.right) - am.M(32.0f);
            int M4 = am.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas);
            rectF.set(M3 - am.M(8.0f), 0.0f, am.M(8.0f) + drawable.getIntrinsicWidth() + M3, am.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.r0;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.a0.o(true, min);
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        us9 us9Var = this.a;
        int i = us9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + us9Var.S + us9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        us9 us9Var = this.a;
        gf4.H(us9Var.a);
        File L = gf4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        gf4.H(us9Var.a);
        return gf4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String C;
        this.q0 = j0();
        if (this.m0) {
            i = am.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int i3 = i + i2;
        int d = j10.d(48.0f, this.q0 - i3, am.M(40.0f));
        us9 us9Var = this.a;
        TextPaint textPaint = this.d0;
        gp9.p(textPaint, am.M(us9Var.M - 1));
        this.e0.setTextSize(am.M(us9Var.M - 3));
        String str = "";
        TLRPC.Document document = this.Z;
        if (document == null) {
            C = "";
        } else {
            C = gf4.C(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = am.j0(document.size, false, false);
        }
        this.g0 = new StaticLayout(str, this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        us9 us9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
            radialProgress2.d = jwb.w0(jwb.Yd, us9Var.D);
        } else {
            if (us9Var.D()) {
                i = jwb.Ec;
            } else {
                i = jwb.Ze;
            }
            if (us9Var.D()) {
                i2 = jwb.Fc;
            } else {
                i2 = jwb.af;
            }
            if (us9Var.D()) {
                i3 = jwb.Gb;
            } else {
                i3 = jwb.ld;
            }
            if (us9Var.D()) {
                i4 = jwb.Hb;
            } else {
                i4 = jwb.md;
            }
            radialProgress2.g(i, i2, i3, i4);
            if (us9Var.D()) {
                i5 = jwb.uc;
            } else {
                i5 = jwb.se;
            }
            radialProgress2.d = jwb.w0(i5, us9Var.D);
        }
        String s = gf4.s(null, this.Z);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            us3.q(us9Var.a).v(this);
            this.n0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(s)) {
            us3.q(us9Var.a).a(s, null, this);
            float f = 0.0f;
            if (gf4.H(us9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = us5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.o(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.n0 = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
