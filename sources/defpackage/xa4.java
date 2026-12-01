package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class xa4 extends View implements gx5 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public va4 I;
    public eq7 J;
    public wa4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final ua4 S;
    public final ua4 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final vsb a;
    public CharSequence[] a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public final RectF h0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public xa4(Context context, vsb vsbVar) {
        super(context);
        this.b = new ImageReceiver(this);
        this.c = new ImageReceiver(this);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.f = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.h = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.n = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        this.r = textPaint6;
        TextPaint textPaint7 = new TextPaint(1);
        this.s = textPaint7;
        this.w = new Paint(1);
        this.x = new Paint(3);
        this.y = new RectF();
        this.E = new RectF();
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.G = new Path();
        this.K = new wa4();
        this.L = 1.5f;
        this.S = new ua4();
        this.T = new ua4();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = vsbVar;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(15.0f));
        textPaint2.setTextSize(gl.M(12.0f));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint4.setTextSize(gl.M(16.0f));
        textPaint5.setTypeface(gl.o());
        textPaint5.setTextSize(gl.M(15.0f));
        textPaint6.setTypeface(gl.o());
        textPaint6.setTextSize(gl.M(14.0f));
        textPaint7.setTextSize(gl.M(14.0f));
        this.H = context.getDrawable(2131231951).mutate();
        kr7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return j5b.c(yw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, gl.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(gl.S1(rectF2.left, rectF3.left, f), gl.S1(rectF2.top, rectF3.top, f), gl.S1(rectF2.right, rectF3.right, f), gl.S1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (this.M) {
            byte b = this.K.b;
            if (b == 1 || b == 2 || b == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        ua4 ua4Var = this.T;
        ua4 ua4Var2 = this.S;
        if (a) {
            RectF rectF2 = ua4Var2.b;
            RectF rectF3 = ua4Var.b;
            RectF rectF4 = this.E;
            l(f, rectF4, rectF2, rectF3);
            byte b = this.K.b;
            if (b == 2) {
                rectF.set(rectF4.left, rectF4.bottom - gl.M(48.0f), rectF4.right, rectF4.bottom);
                return;
            } else if (b == 3) {
                rectF.set((rectF4.right - gl.M(10.0f)) - (this.c0 + gl.M(32.0f)), rectF4.bottom - gl.M(46.0f), rectF4.right - gl.M(10.0f), rectF4.bottom - gl.M(10.0f));
                return;
            } else {
                rectF.set(rectF4.left + gl.M(10.0f), rectF4.bottom - gl.M(50.0f), rectF4.right - gl.M(10.0f), rectF4.bottom - gl.M(10.0f));
                return;
            }
        }
        l(f, rectF, ua4Var2.d, ua4Var.d);
    }

    public final void d(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + gl.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - gl.M(8.0f)), gl.M(16.0f) + i3, (int) (f2 + gl.M(8.0f)));
        float f5 = gl.p * 0.05f;
        for (int i4 = 0; i4 < 4; i4++) {
            canvas.save();
            float f6 = 0.0f;
            if (i4 == 0) {
                f4 = -f5;
            } else if (i4 == 1) {
                f4 = f5;
            } else {
                f4 = 0.0f;
            }
            if (i4 == 2) {
                f6 = -f5;
            } else if (i4 == 3) {
                f6 = f5;
            }
            canvas.translate(f4, f6);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        canvas.save();
        this.G.rewind();
        this.G.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.G);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.R, (Rect) null, this.E, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        Paint paint3 = this.F;
        paint3.setStrokeWidth(Math.max(1, gl.M(0.66f)));
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public eq7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        int i = this.S.p;
        int i2 = this.T.p;
        return Math.round((1.0f - this.g0) * gl.V1(this.Q, i, i2));
    }

    public float getProgress() {
        return this.Q;
    }

    public wa4 getStyle() {
        return this.K;
    }

    public final void h(Canvas canvas, RectF rectF, int i, float f) {
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) ((i >>> 24) * f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
    }

    public final void i(float f) {
        int i = 0;
        while (true) {
            ua4 ua4Var = this.T;
            RectF[] rectFArr = ua4Var.e;
            int length = rectFArr.length;
            ua4 ua4Var2 = this.S;
            if (i < length) {
                RectF rectF = ua4Var2.e[i];
                RectF rectF2 = rectFArr[i];
                rectF.set(rectF2.left, f, rectF2.right, f);
                i++;
            } else {
                RectF rectF3 = ua4Var2.d;
                RectF rectF4 = ua4Var.d;
                rectF3.set(rectF4.left, f, rectF4.right, f);
                return;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, gl.M(i)));
    }

    public final float m(float f) {
        String str = this.J.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float u;
        float f4;
        ua4 ua4Var = this.T;
        RectF[] rectFArr = ua4Var.e;
        RectF rectF = ua4Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            if (i != length - 1 || i % 2 != 0) {
                z = false;
            }
            float M = ((f2 - f) - gl.M(8.0f)) / 2.0f;
            if (z) {
                u = f;
                f4 = f2;
            } else {
                u = jm9.u(M, gl.M(8.0f), i % 2, f);
                f4 = M + u;
            }
            float M2 = gl.M(10.0f) + f3 + (gl.M(48.0f) * i2);
            ua4Var.e[i].set(u, M2, f4, gl.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = ua4Var.e[length - 1].bottom;
        }
        if (!a()) {
            if (this.K.b == 4) {
                return f3;
            }
            rectF.set(f, gl.M(10.0f) + f3, f2, f3 + gl.M(50.0f));
            return rectF.bottom;
        }
        return f3;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
        this.c.I();
        p();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
        this.c.K();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa4.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int M;
        StaticLayout k;
        int i4;
        int i5;
        int i6;
        float f2;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f4;
        int size = View.MeasureSpec.getSize(i);
        if (this.J == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.K.c) + gl.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + gl.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + gl.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        ua4 ua4Var = this.T;
        RectF[] rectFArr = ua4Var.e;
        RectF rectF = ua4Var.c;
        RectF rectF2 = ua4Var.a;
        RectF rectF3 = ua4Var.b;
        int length2 = rectFArr.length;
        ua4 ua4Var2 = this.S;
        if (length2 != length) {
            ua4Var.e = new RectF[length];
            ua4Var2.e = new RectF[length];
            for (int i13 = 0; i13 < length; i13++) {
                ua4Var.e[i13] = new RectF();
                ua4Var2.e[i13] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z) {
            int M2 = gl.M(12.0f);
            int M3 = gl.M(14.0f);
            int M4 = gl.M(6.0f);
            float f5 = size - (M2 << 1);
            int M5 = gl.M(56.0f);
            float f6 = M3;
            float f7 = f5 - f6;
            float M6 = (f7 - gl.M(52.0f)) - f6;
            if (this.M) {
                i8 = gl.M(12.0f) + M5;
            } else {
                i8 = 0;
            }
            this.U = k(this.J.d, textPaint2, (int) (M6 - i8), 2, 19);
            float max = Math.max(gl.M(40.0f), this.U.getHeight() + gl.M(22.0f));
            if (this.M) {
                max = Math.max(max, M5);
            }
            float f8 = M4 + M3;
            float f9 = max + f8 + f6;
            float f10 = M4;
            ua4Var2.p = (int) (f9 + f10);
            RectF rectF4 = ua4Var2.c;
            RectF rectF5 = ua4Var2.b;
            RectF rectF6 = ua4Var2.a;
            float f11 = M2;
            int i14 = size - M2;
            float f12 = i14;
            rectF4.set(f11, f10, f12, i10 - M4);
            float f13 = M2 + M3;
            rectF6.set(f13, f8, gl.M(40.0f) + i11, gl.M(40.0f) + i9);
            ua4Var2.h = 1.0f;
            ua4Var2.f = rectF6.right + gl.M(12.0f);
            ua4Var2.g = gl.M(10.0f) + i9;
            ua4Var2.k = ua4Var2.f;
            ua4Var2.l = gl.M(22.0f) + i9;
            float f14 = i14 - M3;
            rectF5.set(i12 - M5, f8, f14, i9 + M5);
            float M7 = gl.M(10.0f);
            ua4Var2.o = M7;
            ua4Var2.n = M7;
            if (this.M) {
                f4 = j(f5, 0.75f, 300) + f10;
                rectF3.set(f11, f10, f12, f4);
            } else {
                rectF3.set(rectF5);
                f4 = f10;
            }
            ua4Var.n = gl.M(16.0f);
            ua4Var.o = 0.0f;
            float f15 = f4 + f6;
            rectF2.set(f13, f15, gl.M(40.0f) + i11, gl.M(40.0f) + f15);
            ua4Var.h = 1.0f;
            ua4Var.f = rectF2.right + gl.M(12.0f);
            ua4Var.g = gl.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f5 - (M3 << 1)), 40, 21);
            ua4Var.k = f13;
            float M8 = f15 + gl.M(52.0f);
            ua4Var.l = M8;
            rectF.set(f11, f10, f12, o(f13, f14, M8 + this.V.getHeight()) + f6);
            ua4Var.p = (int) (rectF.bottom + f10);
            i(rectF4.bottom - f6);
            ua4Var2.i = f14 - this.b0;
            if (this.M) {
                ua4Var2.i = (rectF5.left - gl.M(10.0f)) - this.b0;
            }
            ua4Var2.j = rectF6.top + gl.M(10.0f);
            this.d0 = (ua4Var2.i - gl.M(8.0f)) - ua4Var2.f;
            float M9 = (((f7 - gl.M(52.0f)) - f6) - this.b0) - gl.M(8.0f);
            this.e0 = M9;
            ua4Var.i = m(M9) + ua4Var.f + gl.M(8.0f);
            ua4Var.j = ua4Var.g;
            i3 = size;
        } else if (z) {
            int M10 = gl.M(48.0f);
            int M11 = (size - gl.M(66.0f)) - gl.M(14.0f);
            if (this.M) {
                i5 = gl.M(12.0f) + M10;
            } else {
                i5 = 0;
            }
            this.U = k(this.J.d, textPaint2, M11 - i5, 1, 19);
            ua4Var2.p = gl.M(64.0f);
            RectF rectF7 = ua4Var2.b;
            ua4Var2.a.set(gl.M(14.0f), gl.M(12.0f), gl.M(54.0f), gl.M(52.0f));
            ua4Var2.h = 1.0f;
            ua4Var2.f = gl.M(66.0f);
            ua4Var2.g = gl.M(22.0f);
            ua4Var2.k = gl.M(66.0f);
            ua4Var2.l = gl.M(33.0f);
            i3 = size;
            rectF7.set(rw6.y(14.0f, i3, M10), gl.M(8.0f), i3 - gl.M(14.0f), gl.M(8.0f) + M10);
            float M12 = gl.M(8.0f);
            ua4Var2.o = M12;
            ua4Var2.n = M12;
            ua4Var2.m = gl.M(66.0f);
            if (this.M) {
                float f16 = i3;
                float j = j(f16, 0.66f, 360);
                f2 = 0.0f;
                rectF3.set(0.0f, 0.0f, f16, j);
                f3 = j;
            } else {
                f2 = 0.0f;
                rectF3.set(rectF7);
                f3 = 0.0f;
            }
            ua4Var.o = f2;
            ua4Var.n = f2;
            float M13 = f3 + gl.M(12.0f);
            rectF2.set(gl.M(14.0f), M13, gl.M(54.0f), gl.M(40.0f) + M13);
            ua4Var.h = 1.0f;
            ua4Var.f = gl.M(66.0f);
            ua4Var.g = gl.M(10.0f) + M13;
            this.V = k(this.J.d, textPaint, i3 - gl.M(80.0f), 40, 21);
            ua4Var.k = gl.M(66.0f);
            ua4Var.l = M13 + gl.M(22.0f);
            ua4Var.p = gl.M(14.0f) + ((int) o(gl.M(66.0f), i3 - gl.M(14.0f), ua4Var.l + this.V.getHeight()));
            ua4Var.m = gl.M(14.0f);
            i(ua4Var2.p - gl.M(4.0f));
            if (this.M) {
                i7 = M10 + gl.M(12.0f);
            } else {
                i7 = 0;
            }
            this.d0 = ((i6 + i7) - this.b0) - gl.M(8.0f);
            this.e0 = ((i3 - gl.M(80.0f)) - this.b0) - gl.M(8.0f);
            ua4Var2.i = m(this.d0) + gl.M(66.0f) + gl.M(6.0f);
            ua4Var.i = m(this.e0) + gl.M(66.0f) + gl.M(6.0f);
            ua4Var2.j = ua4Var2.g;
            ua4Var.j = ua4Var.g;
        } else {
            i3 = size;
            if (this.M) {
                f = 112.0f;
            } else {
                f = 25.0f;
            }
            this.U = k(this.J.d, textPaint2, i3 - gl.M(f), 3, 19);
            int M14 = gl.M((Math.max(1, k.getLineCount()) * 19) + 42);
            if (this.M) {
                i4 = gl.M(94.0f);
            } else {
                i4 = 0;
            }
            ua4Var2.p = Math.max(M14, i4);
            RectF rectF8 = ua4Var2.b;
            ua4Var2.a.set(gl.M(14.0f), gl.M(10.0f), gl.M(30.0f), gl.M(26.0f));
            ua4Var2.h = 0.8666667f;
            ua4Var2.f = gl.M(36.0f);
            ua4Var2.g = gl.M(18.0f);
            ua4Var2.k = gl.M(14.0f);
            ua4Var2.l = gl.M(31.0f);
            rectF8.set(i3 - gl.M(83.0f), gl.M(10.0f), i3 - gl.M(11.0f), gl.M(82.0f));
            float M15 = gl.M(8.0f);
            ua4Var2.o = M15;
            ua4Var2.n = M15;
            ua4Var2.m = gl.M(14.0f);
            int M16 = i3 - gl.M(74.0f);
            this.V = k(this.J.d, textPaint, M16, 40, 21);
            rectF2.set(gl.M(14.0f), gl.M(12.0f), gl.M(50.0f), gl.M(48.0f));
            ua4Var.h = 1.0f;
            ua4Var.f = gl.M(60.0f);
            ua4Var.g = gl.M(22.0f);
            ua4Var.k = gl.M(60.0f);
            float M17 = gl.M(36.0f);
            ua4Var.l = M17;
            float height = M17 + this.V.getHeight();
            if (this.M) {
                rectF3.set(gl.M(60.0f), gl.M(10.0f) + height, gl.M(60.0f) + M16, height + gl.M(10.0f) + j(M16, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M18 = gl.M(10.0f);
            ua4Var.o = M18;
            ua4Var.n = M18;
            ua4Var.p = gl.M(14.0f) + ((int) o(gl.M(60.0f), gl.M(60.0f) + M16, height));
            ua4Var.m = gl.M(60.0f);
            i(ua4Var2.p - gl.M(4.0f));
            float f17 = this.b0;
            this.d0 = ((M - gl.M(28.0f)) - f17) / ua4Var2.h;
            this.e0 = (M16 - f17) - gl.M(8.0f);
            ua4Var2.i = (m(this.d0) * ua4Var2.h) + ua4Var2.f + gl.M(6.0f);
            ua4Var.i = m(this.e0) + ua4Var.f + gl.M(8.0f);
            ua4Var2.j = ua4Var2.g;
            ua4Var.j = ua4Var.g;
        }
        int i15 = ua4Var2.p;
        int i16 = ua4Var.p;
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * gl.V1(this.Q, i15, i16)));
    }

    public final void p() {
        va4 va4Var = this.I;
        if (va4Var != null) {
            setProgress(((zp7) va4Var).v3.U.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(va4 va4Var) {
        this.I = va4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.Q == max) {
            return;
        }
        this.Q = max;
        requestLayout();
        invalidate();
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.P != z) {
            this.P = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
