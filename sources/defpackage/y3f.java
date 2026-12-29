package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class y3f extends FrameLayout {
    public final Paint H;
    public final no4 I;
    public final String J;
    public final RectF K;
    public final RectF L;
    private final Path M;
    private final Path N;
    private final Path O;
    public final PathMeasure P;
    public final m61 Q;
    public final sn R;
    public final sn S;
    public final sn T;
    public final sn U;
    public long V;
    public float W;
    public final String a;
    public long a0;
    public final String[] b;
    public boolean b0;
    public final String[] c;
    public boolean c0;
    public String d;
    public boolean d0;
    public String e;
    public float e0;
    public boolean f;
    public Runnable f0;
    public final View g0;
    public boolean h;
    public lne h0;
    public Drawable i0;
    public final ki2 n;
    public kz3 r;
    public final TextPaint s;
    public final TextPaint w;
    public final Paint x;
    public final Paint y;

    public y3f(Context context, String str, String[] strArr, boolean z, boolean z2) {
        super(context);
        String str2;
        int i;
        float f;
        this.s = new TextPaint(1);
        this.w = new TextPaint(1);
        this.x = new Paint(1);
        this.y = new Paint(1);
        this.H = new Paint(1);
        this.I = new no4(this, (byte) 3);
        this.J = fj6.M0(2131744749, null);
        this.K = new RectF();
        this.L = new RectF();
        this.M = new Path();
        this.N = new Path();
        this.O = new Path();
        this.P = new PathMeasure();
        this.Q = new m61(this);
        i63 i63Var = i63.h;
        this.R = new sn(this, 0L, 420L, i63Var);
        this.S = new sn(this, 0L, 420L, i63Var);
        this.T = new sn(this, 0L, 300L, i63Var);
        this.U = new sn(this, 0L, 380L, i63Var);
        setWillNotDraw(false);
        this.a = str;
        this.b = strArr;
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArr) {
            if (!"core".equals(str3)) {
                arrayList.add(str3);
            }
        }
        this.c = (String[]) arrayList.toArray(new String[0]);
        this.f = z;
        String H0 = h2f.H0(str, null, null);
        if (H0 != null) {
            str2 = h2f.B0(H0);
        } else {
            str2 = str;
        }
        this.d = str2;
        if (z2 && qi6.x(str) != null) {
            View view = new View(context);
            this.g0 = view;
            view.setImportantForAccessibility(2);
            addView(view, new FrameLayout.LayoutParams(0, 0));
        }
        f();
        this.s.setTextSize(nm.M(16.0f));
        this.w.setTextSize(nm.M(14.0f));
        this.w.setTypeface(nm.o());
        this.y.setStyle(Paint.Style.STROKE);
        this.y.setStrokeCap(Paint.Cap.ROUND);
        this.y.setStrokeWidth(nm.O(2.0f));
        this.I.w(nm.M(14.0f));
        this.I.m(0.3f, 400L, 6.0f, i63.h);
        no4 no4Var = this.I;
        no4Var.B = 0.2f;
        no4Var.K = true;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        no4Var.b = i;
        ki2 ki2Var = new ki2(26, null, context);
        this.n = ki2Var;
        ki2Var.setDrawUnchecked(false);
        ki2Var.b(-1, -1, yle.xi);
        ki2Var.setDrawBackgroundAsArc(-1);
        ki2Var.setImportantForAccessibility(2);
        addView(ki2Var, euh.d(26, 26.0f, (fj6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        e();
        sn snVar = this.R;
        float f2 = 1.0f;
        if (b()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        snVar.f(true, f);
        sn snVar2 = this.S;
        if (!this.c0 && !d() && (b() || !this.d0)) {
            f2 = 0.0f;
        }
        snVar2.f(true, f2);
        this.T.f(true, this.e0);
    }

    public final float a() {
        int i;
        int i2 = 0;
        if (this.r != null) {
            i = nm.M(26.0f);
        } else {
            i = 0;
        }
        float measureText = this.w.measureText(this.J) + nm.M(28.0f);
        TextPaint textPaint = this.s;
        textPaint.setTextSize(nm.M(16.0f));
        float measureText2 = textPaint.measureText(this.d);
        if (getWidth() > 0) {
            int A = zt6.A(21.0f, getWidth(), i);
            if (this.g0 != null) {
                i2 = nm.M(18.0f);
            }
            float M = (((A - i2) - nm.M(21.0f)) - measureText) - nm.M(17.0f);
            if (measureText2 > M && M > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, M / measureText2) * nm.M(16.0f));
                return textPaint.measureText(this.d);
            }
        }
        return measureText2;
    }

    public final boolean b() {
        if (this.b0 && !this.c0 && !d()) {
            return false;
        }
        return true;
    }

    public final String c() {
        if (this.c0) {
            return fj6.a0(null, null, 2131744738, Integer.valueOf(Math.round(this.e0 * 100.0f)));
        }
        if (this.b0) {
            return fj6.M0(2131744739, null);
        }
        long m = qi6.m(this.b);
        if (m > 0) {
            return nm.j0(m, false, false);
        }
        return "";
    }

    public final boolean d() {
        if (this.V != 0 && SystemClock.uptimeMillis() - this.V < 1500) {
            return true;
        }
        return false;
    }

    public final void e() {
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        qw9 qw9Var;
        f();
        boolean z5 = this.c0;
        boolean z6 = this.b0;
        String[] strArr = this.b;
        boolean b = qi6.b(strArr);
        this.b0 = b;
        boolean z7 = true;
        if (!b && qi6.d(this.c)) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        long[] p = qi6.p(strArr);
        long j = p[1];
        if (j > 0) {
            f = ((float) p[0]) / ((float) j);
        } else {
            f = 0.0f;
        }
        this.e0 = f;
        if (z5 && !this.c0 && this.b0 && isAttachedToWindow()) {
            this.V = SystemClock.uptimeMillis();
            postDelayed(new axe(this, (byte) 10), 1520L);
        }
        if (this.c0) {
            this.V = 0L;
        }
        if (z6 && !this.b0) {
            this.V = 0L;
            this.d0 = false;
            this.U.f(true, 0.0f);
            this.S.f(true, 0.0f);
        }
        if (!this.c0 && !d()) {
            if (b()) {
                this.d0 = false;
            }
        } else {
            this.d0 = true;
        }
        if (this.b0 && this.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (isAttachedToWindow() && !d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.n.a(z2, z3);
        String c = c();
        if (isAttachedToWindow() && !fj6.a0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.I.t(c, z4, true);
        boolean z8 = this.b0;
        if (getBackground() == null) {
            z7 = false;
        }
        if (z8 != z7) {
            if (z8) {
                qw9Var = yle.L0(false);
            } else {
                qw9Var = null;
            }
            setBackground(qw9Var);
        }
        invalidate();
    }

    public final void f() {
        String[] strArr;
        View view = this.g0;
        kz3 kz3Var = null;
        String str = this.a;
        if (view != null) {
            int v = qi6.v(str);
            String w = qi6.w(v, str);
            if (!w.equals(this.d)) {
                this.d = w;
                requestLayout();
                invalidate();
            }
            if (str == null) {
                strArr = null;
            } else {
                strArr = (String[]) qi6.d.get(str);
            }
            if (strArr != null && v >= 0 && v < strArr.length) {
                str = strArr[v];
            }
        }
        if (str != null && str.equals(this.e)) {
            return;
        }
        this.e = str;
        String r = nq3.r(str);
        if (r != null) {
            kz3Var = oz3.g(r);
        }
        this.r = kz3Var;
        if (r != null) {
            oz3.k(r);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        float M;
        float f3;
        int M2;
        int width;
        boolean z;
        boolean z2;
        boolean z3;
        float f4;
        float M3;
        float width2;
        RectF rectF;
        float M4;
        int M5;
        boolean z4 = fj6.a0;
        int v0 = yle.v0(null, yle.xi, false);
        float M6 = nm.M(32.0f);
        int i2 = yle.A6;
        int v02 = yle.v0(null, i2, false);
        TextPaint textPaint = this.s;
        textPaint.setColor(v02);
        if (this.r != null) {
            i = nm.M(26.0f);
        } else {
            i = 0;
        }
        float M7 = nm.M(29.0f);
        if (this.r != null) {
            int M8 = nm.M(20.0f);
            if (z4) {
                M5 = zt6.A(21.0f, getWidth(), M8);
            } else {
                M5 = nm.M(21.0f);
            }
            f = 5.5f;
            f2 = 2.0f;
            int round = Math.round((M7 - nm.M(5.5f)) - (M8 / 2.0f));
            this.r.setBounds(M5, round, M5 + M8, M8 + round);
            this.r.draw(canvas);
            if (!this.r.a()) {
                postInvalidateDelayed(100L);
            }
        } else {
            f = 5.5f;
            f2 = 2.0f;
        }
        float a = a();
        String str = this.d;
        if (z4) {
            M = zt6.A(21.0f, getWidth(), i) - a;
        } else {
            M = nm.M(21.0f) + i;
        }
        canvas.drawText(str, M, M7, textPaint);
        if (this.g0 != null) {
            Drawable drawable = this.i0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131230875).mutate();
                this.i0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(yle.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            if (z4) {
                M4 = (zt6.A(21.0f, getWidth(), i) - a) - nm.M(11.0f);
            } else {
                M4 = nm.M(21.0f) + i + a + nm.M(11.0f);
            }
            int M9 = nm.M(16.0f);
            float f5 = M9 / f2;
            float f6 = M4 - f5;
            float M10 = (M7 - nm.M(f)) - f5;
            this.i0.setBounds(Math.round(f6), Math.round(M10), Math.round(f6) + M9, Math.round(M10) + M9);
            this.i0.draw(canvas);
        }
        int v03 = yle.v0(null, yle.t6, false);
        no4 no4Var = this.I;
        no4Var.u(v03);
        if (b()) {
            f3 = 130.0f;
        } else {
            f3 = 64.0f;
        }
        float M11 = nm.M(f3);
        if (z4) {
            M2 = (int) M11;
        } else {
            M2 = nm.M(21.0f);
        }
        int M12 = nm.M(33.0f);
        if (z4) {
            width = getWidth() - nm.M(21.0f);
        } else {
            width = (int) (getWidth() - M11);
        }
        no4Var.setBounds(M2, M12, width, nm.M(24.0f) + nm.M(33.0f));
        no4Var.draw(canvas);
        float e = this.R.e(!b());
        if (!this.c0 && !d() && (b() || !this.d0)) {
            z = false;
        } else {
            z = true;
        }
        float e2 = this.S.e(z);
        float f7 = this.T.f(false, this.e0);
        if (this.V != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float e3 = this.U.e(z2);
        this.n.setAlpha(e);
        if (e < 1.0f) {
            TextPaint textPaint2 = this.w;
            String str2 = this.J;
            float measureText = textPaint2.measureText(str2);
            float M13 = nm.M(30.0f);
            float V1 = nm.V1(nm.M(28.0f) + measureText, M13, e2);
            if (z4) {
                width2 = nm.M(17.0f) + V1;
            } else {
                width2 = getWidth() - nm.M(17.0f);
            }
            float f8 = M13 / f2;
            z3 = z4;
            RectF rectF2 = this.K;
            rectF2.set(width2 - V1, M6 - f8, width2, M6 + f8);
            float f9 = 1.0f - (e * e);
            float a2 = this.Q.a(0.08f) * (1.0f - e);
            canvas.save();
            canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            int q1 = yle.q1(f9, v0);
            Paint paint = this.x;
            paint.setColor(q1);
            canvas.drawRoundRect(rectF2, f8, f8, paint);
            int v04 = yle.v0(null, yle.Bi, false);
            canvas.save();
            this.M.rewind();
            this.M.addRoundRect(rectF2, f8, f8, Path.Direction.CW);
            canvas.clipPath(this.M);
            float M14 = nm.M(16.0f);
            if (e2 < 1.0f) {
                textPaint2.setColor(yle.q1((1.0f - e2) * f9, v04));
                canvas.save();
                canvas.translate(0.0f, (-e2) * M14);
                rectF = rectF2;
                canvas.scale(1.0f, 1.0f - (0.4f * e2), rectF2.centerX(), rectF2.centerY());
                canvas.drawText(str2, rectF.centerX() - (measureText / f2), rectF.centerY() + nm.M(5.0f), textPaint2);
                canvas.restore();
            } else {
                rectF = rectF2;
            }
            int i3 = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
            if (i3 > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                long j = this.a0;
                if (j != 0) {
                    this.W = ((((float) (uptimeMillis - j)) * 0.36f) + this.W) % 360.0f;
                }
                this.a0 = uptimeMillis;
                float M15 = nm.M(8.0f);
                float z5 = sh4.z(1.0f, e2, M14, rectF.centerY());
                float centerX = rectF.centerX() - M15;
                float f10 = z5 - M15;
                float centerX2 = rectF.centerX() + M15;
                float f11 = z5 + M15;
                RectF rectF3 = this.L;
                rectF3.set(centerX, f10, centerX2, f11);
                if (e3 < 1.0f) {
                    canvas.save();
                    float f12 = 1.0f - (e3 * 0.5f);
                    canvas.scale(f12, f12, rectF3.centerX(), rectF3.centerY());
                    int q12 = yle.q1((1.0f - e3) * e2 * f9, v04);
                    Paint paint2 = this.y;
                    paint2.setColor(q12);
                    canvas.drawArc(rectF3, this.W - 90.0f, Math.max(0.1f, Math.min(0.9f, f7)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (e3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.N.rewind();
                    this.N.moveTo(centerX3 - nm.M(f), nm.M(0.5f) + centerY);
                    this.N.lineTo(centerX3 - nm.M(1.75f), nm.M(4.25f) + centerY);
                    this.N.lineTo(centerX3 + nm.M(5.75f), centerY - nm.M(3.75f));
                    Path path = this.N;
                    PathMeasure pathMeasure = this.P;
                    pathMeasure.setPath(path, false);
                    this.O.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * e3, this.O, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.H;
                    oq1.r(paint3, style, 2.33f);
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(yle.q1(f9, v04));
                    canvas.drawPath(this.O, paint3);
                }
            }
            canvas.restore();
            canvas.restore();
            f4 = 0.0f;
            if (i3 > 0 || e > 0.0f || e3 > 0.0f) {
                invalidate();
            }
        } else {
            z3 = z4;
            f4 = 0.0f;
            this.a0 = 0L;
        }
        if (this.f) {
            if (z3) {
                M3 = f4;
            } else {
                M3 = nm.M(21.0f);
            }
            float height = getHeight() - 1;
            int width3 = getWidth();
            if (z3) {
                width3 -= nm.M(21.0f);
            }
            canvas.drawLine(M3, height, width3, getHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.d);
        String c = c();
        if (c.length() > 0) {
            sb.append(", ");
            sb.append((CharSequence) c);
        }
        accessibilityNodeInfo.setText(sb);
        if (this.b0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(this.b0);
        if (this.b0 && this.h) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setChecked(z);
        if (this.g0 != null && this.h0 != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, fj6.M0(2131744759, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.g0;
        if (view != null) {
            if (this.r != null) {
                i5 = nm.M(26.0f);
            } else {
                i5 = 0;
            }
            int a = (int) (a() + nm.M(18.0f));
            int M2 = nm.M(34.0f);
            int round = Math.round((nm.M(29.0f) - nm.M(5.5f)) - (M2 / 2.0f));
            if (fj6.a0) {
                M = ((getWidth() - nm.M(21.0f)) - i5) - a;
            } else {
                M = nm.M(21.0f) + i5;
            }
            view.layout(M - nm.M(6.0f), round, nm.M(6.0f) + M + a, M2 + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3f.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        lne lneVar;
        if (i == 2131296269 && this.g0 != null && (lneVar = this.h0) != null) {
            lneVar.run();
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setChecked(boolean z) {
        this.h = z;
        e();
    }

    public void setDivider(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        requestLayout();
    }
}
