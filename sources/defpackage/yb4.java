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
public final class yb4 extends View implements tz5 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public wb4 I;
    public ns7 J;
    public xb4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final vb4 S;
    public final vb4 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final ewb a;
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

    public yb4(Context context, ewb ewbVar) {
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
        this.K = new xb4();
        this.L = 1.5f;
        this.S = new vb4();
        this.T = new vb4();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = ewbVar;
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(15.0f));
        textPaint2.setTextSize(am.M(12.0f));
        textPaint3.setTextSize(am.M(15.0f));
        textPaint4.setTextSize(am.M(16.0f));
        textPaint5.setTypeface(am.o());
        textPaint5.setTextSize(am.M(15.0f));
        textPaint6.setTypeface(am.o());
        textPaint6.setTextSize(am.M(14.0f));
        textPaint7.setTextSize(am.M(14.0f));
        this.H = context.getDrawable(2131231952).mutate();
        ru7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return ku2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return u8b.c(ay3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, am.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(am.U1(rectF2.left, rectF3.left, f), am.U1(rectF2.top, rectF3.top, f), am.U1(rectF2.right, rectF3.right, f), am.U1(rectF2.bottom, rectF3.bottom, f));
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
        vb4 vb4Var = this.T;
        vb4 vb4Var2 = this.S;
        if (a) {
            RectF rectF2 = vb4Var2.b;
            RectF rectF3 = vb4Var.b;
            RectF rectF4 = this.E;
            l(f, rectF4, rectF2, rectF3);
            byte b = this.K.b;
            if (b == 2) {
                rectF.set(rectF4.left, rectF4.bottom - am.M(48.0f), rectF4.right, rectF4.bottom);
                return;
            } else if (b == 3) {
                rectF.set((rectF4.right - am.M(10.0f)) - (this.c0 + am.M(32.0f)), rectF4.bottom - am.M(46.0f), rectF4.right - am.M(10.0f), rectF4.bottom - am.M(10.0f));
                return;
            } else {
                rectF.set(rectF4.left + am.M(10.0f), rectF4.bottom - am.M(50.0f), rectF4.right - am.M(10.0f), rectF4.bottom - am.M(10.0f));
                return;
            }
        }
        l(f, rectF, vb4Var2.d, vb4Var.d);
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void f(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + am.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - am.M(8.0f)), am.M(16.0f) + i3, (int) (f2 + am.M(8.0f)));
        float f5 = am.p * 0.05f;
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
        paint3.setStrokeWidth(Math.max(1, am.M(0.66f)));
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public ns7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        int i = this.S.p;
        int i2 = this.T.p;
        return Math.round((1.0f - this.g0) * am.X1(this.Q, i, i2));
    }

    public float getProgress() {
        return this.Q;
    }

    public xb4 getStyle() {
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
            vb4 vb4Var = this.T;
            RectF[] rectFArr = vb4Var.e;
            int length = rectFArr.length;
            vb4 vb4Var2 = this.S;
            if (i < length) {
                RectF rectF = vb4Var2.e[i];
                RectF rectF2 = rectFArr[i];
                rectF.set(rectF2.left, f, rectF2.right, f);
                i++;
            } else {
                RectF rectF3 = vb4Var2.d;
                RectF rectF4 = vb4Var.d;
                rectF3.set(rectF4.left, f, rectF4.right, f);
                return;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, am.M(i)));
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
        float v;
        float f4;
        vb4 vb4Var = this.T;
        RectF[] rectFArr = vb4Var.e;
        RectF rectF = vb4Var.d;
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
            float M = ((f2 - f) - am.M(8.0f)) / 2.0f;
            if (z) {
                v = f;
                f4 = f2;
            } else {
                v = gp9.v(M, am.M(8.0f), i % 2, f);
                f4 = M + v;
            }
            float M2 = am.M(10.0f) + f3 + (am.M(48.0f) * i2);
            vb4Var.e[i].set(v, M2, f4, am.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = vb4Var.e[length - 1].bottom;
        }
        if (!a()) {
            if (this.K.b == 4) {
                return f3;
            }
            rectF.set(f, am.M(10.0f) + f3, f2, f3 + am.M(50.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb4.onDraw(android.graphics.Canvas):void");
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
        float measureText = this.e.measureText(this.K.c) + am.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + am.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + am.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        vb4 vb4Var = this.T;
        RectF[] rectFArr = vb4Var.e;
        RectF rectF = vb4Var.c;
        RectF rectF2 = vb4Var.a;
        RectF rectF3 = vb4Var.b;
        int length2 = rectFArr.length;
        vb4 vb4Var2 = this.S;
        if (length2 != length) {
            vb4Var.e = new RectF[length];
            vb4Var2.e = new RectF[length];
            for (int i13 = 0; i13 < length; i13++) {
                vb4Var.e[i13] = new RectF();
                vb4Var2.e[i13] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z) {
            int M2 = am.M(12.0f);
            int M3 = am.M(14.0f);
            int M4 = am.M(6.0f);
            float f5 = size - (M2 << 1);
            int M5 = am.M(56.0f);
            float f6 = M3;
            float f7 = f5 - f6;
            float M6 = (f7 - am.M(52.0f)) - f6;
            if (this.M) {
                i8 = am.M(12.0f) + M5;
            } else {
                i8 = 0;
            }
            this.U = k(this.J.d, textPaint2, (int) (M6 - i8), 2, 19);
            float max = Math.max(am.M(40.0f), this.U.getHeight() + am.M(22.0f));
            if (this.M) {
                max = Math.max(max, M5);
            }
            float f8 = M4 + M3;
            float f9 = max + f8 + f6;
            float f10 = M4;
            vb4Var2.p = (int) (f9 + f10);
            RectF rectF4 = vb4Var2.c;
            RectF rectF5 = vb4Var2.b;
            RectF rectF6 = vb4Var2.a;
            float f11 = M2;
            int i14 = size - M2;
            float f12 = i14;
            rectF4.set(f11, f10, f12, i10 - M4);
            float f13 = M2 + M3;
            rectF6.set(f13, f8, am.M(40.0f) + i11, am.M(40.0f) + i9);
            vb4Var2.h = 1.0f;
            vb4Var2.f = rectF6.right + am.M(12.0f);
            vb4Var2.g = am.M(10.0f) + i9;
            vb4Var2.k = vb4Var2.f;
            vb4Var2.l = am.M(22.0f) + i9;
            float f14 = i14 - M3;
            rectF5.set(i12 - M5, f8, f14, i9 + M5);
            float M7 = am.M(10.0f);
            vb4Var2.o = M7;
            vb4Var2.n = M7;
            if (this.M) {
                f4 = j(f5, 0.75f, 300) + f10;
                rectF3.set(f11, f10, f12, f4);
            } else {
                rectF3.set(rectF5);
                f4 = f10;
            }
            vb4Var.n = am.M(16.0f);
            vb4Var.o = 0.0f;
            float f15 = f4 + f6;
            rectF2.set(f13, f15, am.M(40.0f) + i11, am.M(40.0f) + f15);
            vb4Var.h = 1.0f;
            vb4Var.f = rectF2.right + am.M(12.0f);
            vb4Var.g = am.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f5 - (M3 << 1)), 40, 21);
            vb4Var.k = f13;
            float M8 = f15 + am.M(52.0f);
            vb4Var.l = M8;
            rectF.set(f11, f10, f12, o(f13, f14, M8 + this.V.getHeight()) + f6);
            vb4Var.p = (int) (rectF.bottom + f10);
            i(rectF4.bottom - f6);
            vb4Var2.i = f14 - this.b0;
            if (this.M) {
                vb4Var2.i = (rectF5.left - am.M(10.0f)) - this.b0;
            }
            vb4Var2.j = rectF6.top + am.M(10.0f);
            this.d0 = (vb4Var2.i - am.M(8.0f)) - vb4Var2.f;
            float M9 = (((f7 - am.M(52.0f)) - f6) - this.b0) - am.M(8.0f);
            this.e0 = M9;
            vb4Var.i = m(M9) + vb4Var.f + am.M(8.0f);
            vb4Var.j = vb4Var.g;
            i3 = size;
        } else if (z) {
            int M10 = am.M(48.0f);
            int M11 = (size - am.M(66.0f)) - am.M(14.0f);
            if (this.M) {
                i5 = am.M(12.0f) + M10;
            } else {
                i5 = 0;
            }
            this.U = k(this.J.d, textPaint2, M11 - i5, 1, 19);
            vb4Var2.p = am.M(64.0f);
            RectF rectF7 = vb4Var2.b;
            vb4Var2.a.set(am.M(14.0f), am.M(12.0f), am.M(54.0f), am.M(52.0f));
            vb4Var2.h = 1.0f;
            vb4Var2.f = am.M(66.0f);
            vb4Var2.g = am.M(22.0f);
            vb4Var2.k = am.M(66.0f);
            vb4Var2.l = am.M(33.0f);
            i3 = size;
            rectF7.set(xz6.x(14.0f, i3, M10), am.M(8.0f), i3 - am.M(14.0f), am.M(8.0f) + M10);
            float M12 = am.M(8.0f);
            vb4Var2.o = M12;
            vb4Var2.n = M12;
            vb4Var2.m = am.M(66.0f);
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
            vb4Var.o = f2;
            vb4Var.n = f2;
            float M13 = f3 + am.M(12.0f);
            rectF2.set(am.M(14.0f), M13, am.M(54.0f), am.M(40.0f) + M13);
            vb4Var.h = 1.0f;
            vb4Var.f = am.M(66.0f);
            vb4Var.g = am.M(10.0f) + M13;
            this.V = k(this.J.d, textPaint, i3 - am.M(80.0f), 40, 21);
            vb4Var.k = am.M(66.0f);
            vb4Var.l = M13 + am.M(22.0f);
            vb4Var.p = am.M(14.0f) + ((int) o(am.M(66.0f), i3 - am.M(14.0f), vb4Var.l + this.V.getHeight()));
            vb4Var.m = am.M(14.0f);
            i(vb4Var2.p - am.M(4.0f));
            if (this.M) {
                i7 = M10 + am.M(12.0f);
            } else {
                i7 = 0;
            }
            this.d0 = ((i6 + i7) - this.b0) - am.M(8.0f);
            this.e0 = ((i3 - am.M(80.0f)) - this.b0) - am.M(8.0f);
            vb4Var2.i = m(this.d0) + am.M(66.0f) + am.M(6.0f);
            vb4Var.i = m(this.e0) + am.M(66.0f) + am.M(6.0f);
            vb4Var2.j = vb4Var2.g;
            vb4Var.j = vb4Var.g;
        } else {
            i3 = size;
            if (this.M) {
                f = 112.0f;
            } else {
                f = 25.0f;
            }
            this.U = k(this.J.d, textPaint2, i3 - am.M(f), 3, 19);
            int M14 = am.M((Math.max(1, k.getLineCount()) * 19) + 42);
            if (this.M) {
                i4 = am.M(94.0f);
            } else {
                i4 = 0;
            }
            vb4Var2.p = Math.max(M14, i4);
            RectF rectF8 = vb4Var2.b;
            vb4Var2.a.set(am.M(14.0f), am.M(10.0f), am.M(30.0f), am.M(26.0f));
            vb4Var2.h = 0.8666667f;
            vb4Var2.f = am.M(36.0f);
            vb4Var2.g = am.M(18.0f);
            vb4Var2.k = am.M(14.0f);
            vb4Var2.l = am.M(31.0f);
            rectF8.set(i3 - am.M(83.0f), am.M(10.0f), i3 - am.M(11.0f), am.M(82.0f));
            float M15 = am.M(8.0f);
            vb4Var2.o = M15;
            vb4Var2.n = M15;
            vb4Var2.m = am.M(14.0f);
            int M16 = i3 - am.M(74.0f);
            this.V = k(this.J.d, textPaint, M16, 40, 21);
            rectF2.set(am.M(14.0f), am.M(12.0f), am.M(50.0f), am.M(48.0f));
            vb4Var.h = 1.0f;
            vb4Var.f = am.M(60.0f);
            vb4Var.g = am.M(22.0f);
            vb4Var.k = am.M(60.0f);
            float M17 = am.M(36.0f);
            vb4Var.l = M17;
            float height = M17 + this.V.getHeight();
            if (this.M) {
                rectF3.set(am.M(60.0f), am.M(10.0f) + height, am.M(60.0f) + M16, height + am.M(10.0f) + j(M16, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M18 = am.M(10.0f);
            vb4Var.o = M18;
            vb4Var.n = M18;
            vb4Var.p = am.M(14.0f) + ((int) o(am.M(60.0f), am.M(60.0f) + M16, height));
            vb4Var.m = am.M(60.0f);
            i(vb4Var2.p - am.M(4.0f));
            float f17 = this.b0;
            this.d0 = ((M - am.M(28.0f)) - f17) / vb4Var2.h;
            this.e0 = (M16 - f17) - am.M(8.0f);
            vb4Var2.i = (m(this.d0) * vb4Var2.h) + vb4Var2.f + am.M(6.0f);
            vb4Var.i = m(this.e0) + vb4Var.f + am.M(8.0f);
            vb4Var2.j = vb4Var2.g;
            vb4Var.j = vb4Var.g;
        }
        int i15 = vb4Var2.p;
        int i16 = vb4Var.p;
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * am.X1(this.Q, i15, i16)));
    }

    public final void p() {
        wb4 wb4Var = this.I;
        if (wb4Var != null) {
            setProgress(((hs7) wb4Var).F3.V.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(wb4 wb4Var) {
        this.I = wb4Var;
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
