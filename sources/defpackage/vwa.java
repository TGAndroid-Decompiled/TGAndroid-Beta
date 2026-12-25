package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public class vwa extends FrameLayout implements ex3, r28, w6c {
    public int H;
    public yn I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public yn N;
    public float O;
    public float P;
    public StaticLayout Q;
    public qh7 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final dl2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final z6c g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public dxc m0;
    public int n;
    public float n0;
    public nt4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public yn y;

    public vwa(int i, z6c z6cVar, Context context) {
        super(context);
        float f;
        this.r = cn.M(9.0f);
        this.H = cn.M(29.0f);
        this.M = cn.M(29.0f);
        int i2 = yuc.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = z6cVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, z6cVar);
        this.a0 = radialProgress2;
        radialProgress2.f(d7c.Te, d7c.Ue, d7c.fd, d7c.gd);
        this.U = gx3.q(i2).k();
        setWillNotDraw(false);
        dl2 dl2Var = new dl2(22, z6cVar, context);
        this.b = dl2Var;
        dl2Var.setVisibility(4);
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        boolean z = uo6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(dl2Var, eff.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(cn.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new iw3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(cn.M(13.0f));
        if (z6cVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(cn.o());
            textPaint3.setTextSize(cn.M(15.0f));
            textPaint3.setColor(d7c.u0(d7c.A6, z6cVar));
        }
    }

    private int getIconForCurrentState() {
        byte b = this.V;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 4) {
            return 3;
        }
        return 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.W;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    @Override
    public final void G(boolean z) {
        g(true, z);
    }

    @Override
    public final void S(String str) {
        this.a0.n(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.V;
        int i = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b == 0) {
            if (this.W == 0) {
                this.R.P = true;
                mk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            }
            if (d(this.R)) {
                if (this.f == 2 && this.W != 1) {
                    this.W = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.V = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.x().P(this.R, true)) {
                this.V = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.n(false, 0.0f);
            this.R.P = true;
            mk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            mk4.I(i).g(this.R.I0());
            this.V = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        StaticLayout staticLayout;
        float f5;
        float f6;
        int i2;
        z6c z6cVar = this.g0;
        if (this.b0) {
            this.e0.setColor(d7c.u0(d7c.u6, z6cVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (uo6.a0) {
                f6 = 24.0f;
            } else {
                f6 = cn.C;
            }
            int M = cn.M(f6);
            if (uo6.a0) {
                i2 = 0;
            } else {
                i2 = this.d0;
            }
            canvas.translate(M + i2, i3);
            this.c0.draw(canvas);
            canvas.restore();
        }
        float f8 = 0.0f;
        if (this.s != null) {
            int alpha = d7c.Z2.getAlpha();
            float f9 = this.k0;
            if (f9 != 1.0f) {
                d7c.Z2.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (uo6.a0) {
                f3 = 24.0f;
            } else {
                f3 = cn.C;
            }
            int M2 = cn.M(f3);
            if (uo6.a0 && (staticLayout = this.c0) != null) {
                int width = staticLayout.getWidth();
                if (uo6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + cn.M(f5);
            }
            float f10 = M2 + i4;
            if (uo6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            co.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                d7c.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(d7c.u0(d7c.A6, z6cVar));
            canvas.save();
            if (uo6.a0) {
                f = 24.0f;
            } else {
                f = cn.C;
            }
            float M3 = cn.M(f);
            if (uo6.a0) {
                f2 = this.Q.getWidth() - this.P;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            d7c.a3.setColor(d7c.u0(d7c.t6, z6cVar));
            int alpha2 = d7c.a3.getAlpha();
            float f11 = this.k0;
            if (f11 != 1.0f) {
                d7c.a3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!uo6.a0) {
                f7 = cn.C;
            }
            float M4 = cn.M(f7);
            if (uo6.a0) {
                f8 = this.L.getWidth() - this.K;
            }
            canvas.translate((M4 + f8) - this.J, this.H);
            this.L.draw(canvas);
            co.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                d7c.a3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = d7c.Ud;
        } else {
            i = d7c.Td;
        }
        int u0 = d7c.u0(i, z6cVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (uo6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - cn.M(72.0f)) - getPaddingRight(), getHeight() - 1, d7c.V0(z6cVar));
            } else {
                canvas.drawLine(cn.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, d7c.V0(z6cVar));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z = this.h0;
        float f = this.i0;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.i0 = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.i0 = f + 0.10666667f;
            invalidate();
        }
        this.i0 = Utilities.i(this.i0, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - cn.M(12.0f)) - d7c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - d7c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (d7c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (d7c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = d7c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, d7c.W0.getIntrinsicHeight() + measuredHeight);
        d7c.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(qh7 qh7Var) {
        dxc dxcVar = this.m0;
        if (dxcVar != null && ((Boolean) dxcVar.a(qh7Var)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g(false, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.j0;
        if (z) {
            float f = this.k0;
            if (f != 1.0f) {
                this.k0 = f + 0.10666667f;
                invalidate();
                this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
                if (this.n0 == 1.0f && this.o0 != null) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.n0) * 255.0f), 31);
                    this.o0.setViewType(4);
                    this.o0.updateColors();
                    this.o0.f();
                    this.o0.draw(canvas);
                    canvas.restore();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.n0 * 255.0f), 31);
                    b(canvas);
                    super.dispatchDraw(canvas);
                    c(canvas);
                    canvas.restore();
                    return;
                }
                b(canvas);
                c(canvas);
                super.dispatchDraw(canvas);
            }
        }
        if (!z) {
            float f2 = this.k0;
            if (f2 != 0.0f) {
                this.k0 = f2 - 0.10666667f;
                invalidate();
            }
        }
        this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
        if (this.n0 == 1.0f) {
        }
        b(canvas);
        c(canvas);
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        dl2 dl2Var = this.b;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, z2);
    }

    public final void f(qh7 qh7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.R = qh7Var;
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            photoSize = mk4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = qh7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.e0(bitmap);
            } else {
                String v0 = qh7Var.v0(true);
                if (!TextUtils.isEmpty(v0)) {
                    radialProgress2.g(v0);
                } else {
                    radialProgress2.h(null, null, null);
                }
            }
        } else {
            radialProgress2.h(photoSize, I0, qh7Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String W0 = this.R.W0();
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        qh7 qh7Var = this.R;
        if (!qh7Var.y0 && !qh7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (xwa.v0 && qh7Var.U3() && ((int) qh7.E0(this.R.k)) != 0) {
            if (z3) {
                b = 1;
            } else {
                b = 2;
            }
            this.f = b;
            z3 = true;
        } else {
            this.f = (byte) 0;
            this.W = -1;
            b = 0;
        }
        int i2 = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b != 0) {
            if (this.R.a4()) {
                i = d7c.yc;
            } else {
                i = d7c.Te;
            }
            radialProgress2.k(d7c.u0(i, this.g0));
            boolean H = MediaController.x().H(this.R);
            if (H && (!H || !MediaController.x().G())) {
                this.V = (byte) 1;
            } else {
                this.V = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                gx3.q(i2).v(this);
                this.W = -1;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            gx3.q(i2).a(W0, this.R, this);
            if (!mk4.I(i2).V(W0)) {
                this.W = 0;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.W = 1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            Float s = sz5.z().s(W0);
            if (s != null) {
                radialProgress2.n(z2, s.floatValue());
            } else {
                radialProgress2.n(z2, 0.0f);
            }
        } else if (z3) {
            gx3.q(i2).v(this);
            boolean H2 = MediaController.x().H(this.R);
            if (H2 && (!H2 || !MediaController.x().G())) {
                this.V = (byte) 1;
            } else {
                this.V = (byte) 0;
            }
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        } else {
            gx3.q(i2).a(W0, this.R, this);
            if (!mk4.I(i2).V(W0)) {
                this.V = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            } else {
                this.V = (byte) 4;
                Float s2 = sz5.z().s(W0);
                if (s2 != null) {
                    radialProgress2.n(z2, s2.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        }
    }

    public qh7 getMessage() {
        return this.R;
    }

    @Override
    public int getObserverTag() {
        return this.U;
    }

    @Override
    public final void i(long j, long j2) {
        this.a0.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.f != 0) {
            if (this.W != 1) {
                g(false, true);
            }
        } else if (this.V != 4) {
            g(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.d();
        g(false, false);
        int i = this.T;
        v28.f(i).b(this, v28.h2);
        v28.f(i).b(this, v28.i2);
        v28.f(i).b(this, v28.j2);
        this.y = co.update(0, this, this.y, this.s);
        this.I = co.update(0, this, this.I, this.L);
        this.N = co.update(0, this, this.N, this.Q);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        gx3.q(i).v(this);
        this.a0.e();
        v28.f(i).n(this, v28.h2);
        v28.f(i).n(this, v28.i2);
        v28.f(i).n(this, v28.j2);
        co.release(this, this.y);
        co.release(this, this.I);
        co.release(this, this.N);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.U3()) {
            accessibilityNodeInfo.setText(uo6.a0("AccDescrMusicInfo", null, 2131754827, this.R.A1(true), this.R.C1(true)));
        } else if (this.s != null && this.L != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.L.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        if (iconForCurrentState != 1) {
            if (iconForCurrentState != 2) {
                if (iconForCurrentState != 3) {
                    M0 = uo6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = uo6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = uo6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = uo6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == 16) {
            a();
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setCheckForButtonPress(boolean z) {
        this.S = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(nt4 nt4Var) {
        this.o0 = nt4Var;
    }

    public void setNeedPlayMessageListener(dxc dxcVar) {
        this.m0 = dxcVar;
    }

    @Override
    public final void updateColors() {
        qh7 qh7Var;
        int i;
        try {
            TextPaint textPaint = this.l0;
            z6c z6cVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(d7c.u0(d7c.A6, z6cVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (qh7Var = this.R) != null) {
                if (qh7Var.a4()) {
                    i = d7c.yc;
                } else {
                    i = d7c.Te;
                }
                radialProgress2.k(d7c.u0(i, z6cVar));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
