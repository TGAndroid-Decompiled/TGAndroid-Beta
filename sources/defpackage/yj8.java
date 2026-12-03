package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
public final class yj8 {
    public static Paint B;
    public static final RectF C = new RectF();
    public int A;
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    private final Path j;
    public final Matrix k;
    public final RectF l;
    public final RectF m;
    public final Rect n;
    public final ArrayList o;
    public final ArrayList p;
    public final RectF q;
    public final RectF r;
    public final RectF s;
    public xj8 t;
    public boolean u;
    public float v;
    public float w;
    public vj8 x;
    public BitmapShader y;
    public int z;

    public yj8() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.c = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.d = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.e = textPaint5;
        this.f = new Paint(3);
        Paint paint = new Paint();
        this.g = paint;
        this.h = new Paint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.j = new Path();
        this.k = new Matrix();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Rect();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        textPaint.setTextSize(ol.M(10.5f));
        textPaint.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(15.0f));
        textPaint3.setTextSize(ol.M(22.0f));
        textPaint4.setTextSize(ol.M(16.0f));
        textPaint4.setTypeface(ol.o());
        textPaint5.setTextSize(ol.M(12.0f));
        textPaint5.setColor(-16777216);
        paint.setFilterBitmap(false);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ol.M(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void c(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        RectF rectF = C;
        rectF.set(f, f2, f3 + f, f4 + f2);
        canvas.drawRoundRect(rectF, f5, f5, B);
    }

    public final void a(Bitmap bitmap, float f, float f2, float f3, float f4) {
        wj8 wj8Var = new wj8();
        wj8Var.a = bitmap;
        wj8Var.b.set(f, f2, f3 + f, f4 + f2);
        this.p.add(wj8Var);
    }

    public final xj8 b(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, Layout.Alignment alignment, boolean z) {
        int i2;
        if (!TextUtils.isEmpty(charSequence) && i > 0) {
            CharSequence ellipsize = TextUtils.ellipsize(charSequence.toString().replace('\n', ' '), textPaint, i, TextUtils.TruncateAt.END);
            if (z) {
                i2 = Math.min(i, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            } else {
                i2 = i;
            }
            ?? obj = new Object();
            obj.a = new StaticLayout(ellipsize, textPaint, Math.max(1, i2), alignment, 1.0f, 0.0f, false);
            obj.b = f;
            obj.c = f2;
            this.o.add(obj);
            return obj;
        }
        return null;
    }

    public final void d(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        if (this.x == null) {
            return;
        }
        int i = (int) (255.0f * f3);
        canvas.save();
        canvas.translate(f, f2);
        float f4 = rectF.left - f;
        float f5 = rectF.top - f2;
        float f6 = rectF.right - f;
        float f7 = rectF.bottom - f2;
        RectF rectF2 = this.l;
        rectF2.set(f4, f5, f6, f7);
        int i2 = this.x.b;
        Paint paint = this.h;
        paint.setColor(i2);
        paint.setAlpha(i);
        canvas.drawRect(rectF2, paint);
        BitmapShader bitmapShader = this.y;
        Paint paint2 = this.f;
        if (bitmapShader != null) {
            Bitmap bitmap = this.x.n;
            float max = Math.max(rectF2.width() / bitmap.getWidth(), rectF2.height() / bitmap.getHeight());
            Matrix matrix = this.k;
            matrix.setScale(max, max);
            matrix.postTranslate(((rectF2.width() - (bitmap.getWidth() * max)) / 2.0f) + rectF2.left, ((rectF2.height() - (bitmap.getHeight() * max)) / 2.0f) + rectF2.top);
            this.y.setLocalMatrix(matrix);
            paint2.setShader(this.y);
            paint2.setAlpha(i);
            canvas.drawRect(rectF2, paint2);
            paint2.setShader(null);
        }
        RectF rectF3 = this.s;
        int i3 = 0;
        if (!rectF3.isEmpty()) {
            float f8 = rectF2.left;
            float f9 = rectF3.top;
            float f10 = rectF2.right;
            float f11 = rectF3.bottom;
            RectF rectF4 = this.m;
            rectF4.set(f8, f9, f10, f11);
            int width = this.x.l.getWidth();
            int height = this.x.l.getHeight();
            Rect rect = this.n;
            rect.set(0, 0, width, height);
            int min = (int) Math.min(rect.height(), rect.width() * (rectF4.height() / rectF4.width()));
            int height2 = (rect.height() - min) / 2;
            rect.top = height2;
            rect.bottom = height2 + min;
            paint2.setAlpha(i);
            canvas.drawBitmap(this.x.l, rect, rectF4, paint2);
        }
        paint2.setAlpha(i);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i4 >= arrayList.size()) {
                break;
            }
            wj8 wj8Var = (wj8) arrayList.get(i4);
            canvas.drawBitmap(wj8Var.a, (Rect) null, wj8Var.b, paint2);
            i4++;
        }
        int i5 = this.x.d;
        TextPaint textPaint = this.a;
        textPaint.setColor(i5);
        int i6 = this.x.c;
        TextPaint textPaint2 = this.b;
        textPaint2.setColor(i6);
        int i7 = this.x.c;
        TextPaint textPaint3 = this.c;
        textPaint3.setColor(i7);
        int i8 = this.x.c;
        TextPaint textPaint4 = this.d;
        textPaint4.setColor(i8);
        textPaint.setAlpha((int) (textPaint.getAlpha() * f3));
        textPaint2.setAlpha(i);
        textPaint3.setAlpha(i);
        textPaint4.setAlpha(i);
        while (true) {
            ArrayList arrayList2 = this.o;
            if (i3 >= arrayList2.size()) {
                break;
            }
            xj8 xj8Var = (xj8) arrayList2.get(i3);
            canvas.save();
            canvas.translate(xj8Var.b, xj8Var.c);
            xj8Var.a.draw(canvas);
            canvas.restore();
            i3++;
        }
        if (this.u) {
            int i9 = this.x.c;
            Paint paint3 = this.i;
            paint3.setColor(i9);
            paint3.setAlpha(i);
            float M = ol.M(12.0f);
            this.j.rewind();
            this.j.moveTo(this.v - M, this.w);
            this.j.lineTo(this.v + M, this.w);
            this.j.moveTo((this.v + M) - ol.M(6.0f), this.w - ol.M(6.0f));
            this.j.lineTo(this.v + M, this.w);
            this.j.lineTo((this.v + M) - ol.M(6.0f), this.w + ol.M(6.0f));
            canvas.drawPath(this.j, paint3);
        }
        RectF rectF5 = this.q;
        if (!rectF5.isEmpty()) {
            paint.setColor(-1);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF5, ol.M(6.0f), ol.M(6.0f), paint);
            Paint paint4 = this.g;
            paint4.setAlpha(i);
            canvas.drawBitmap(this.x.q, (Rect) null, this.r, paint4);
            if (this.t != null) {
                this.e.setAlpha(i);
                canvas.save();
                xj8 xj8Var2 = this.t;
                canvas.translate(xj8Var2.b, xj8Var2.c);
                this.t.a.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final float e(uj8[] uj8VarArr, float f, int i, int i2, float f2, float f3) {
        TextPaint textPaint;
        int i3;
        TextPaint textPaint2;
        Layout.Alignment alignment;
        float f4;
        float f5;
        yj8 yj8Var = this;
        int min = Math.min(uj8VarArr.length, 4);
        if (min == 0) {
            return f;
        }
        int M = ol.M(10.0f);
        float[] fArr = new float[min];
        int i4 = 0;
        int i5 = 0;
        float f6 = 0.0f;
        while (true) {
            textPaint = yj8Var.b;
            i3 = i4;
            textPaint2 = yj8Var.a;
            if (i5 >= min) {
                break;
            }
            uj8 uj8Var = uj8VarArr[i5];
            String str = (String) uj8Var.b;
            if (str != null) {
                f4 = textPaint2.measureText(str);
            } else {
                f4 = 0.0f;
            }
            String str2 = (String) uj8Var.c;
            if (str2 != null) {
                f5 = textPaint.measureText(str2);
            } else {
                f5 = 0.0f;
            }
            float ceil = (float) Math.ceil(Math.max(f4, f5));
            fArr[i5] = ceil;
            f6 += ceil;
            i5++;
            i4 = i3;
        }
        int i6 = min - 1;
        float f7 = i2 - (M * i6);
        float f8 = M;
        byte b = 1;
        if (f6 > f7) {
            float f9 = f7 / f6;
            for (int i7 = i3; i7 < min; i7++) {
                fArr[i7] = (float) Math.floor(fArr[i7] * f9);
            }
        } else if (min > 1) {
            f8 += (f7 - f6) / i6;
        }
        float f10 = f8;
        float f11 = i;
        int i8 = i3;
        while (i8 < min) {
            uj8 uj8Var2 = uj8VarArr[i8];
            int i9 = (int) fArr[i8];
            if (min == b) {
                i9 = i2;
            }
            byte b2 = uj8Var2.a;
            if (b2 == b) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (b2 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (b2 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (min > b && i8 == i6) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (min > 2 && i8 > 0) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            yj8Var.b((String) uj8Var2.b, textPaint2, i9, f11, f, alignment2, false);
            b((String) uj8Var2.c, textPaint, i9, f11, f + f2, alignment2, false);
            f11 += fArr[i8] + f10;
            i8++;
            yj8Var = this;
            textPaint2 = textPaint2;
            b = 1;
        }
        return f + f2 + f3 + ol.M(12.0f);
    }

    public final int f(vj8 vj8Var, int i) {
        BitmapShader bitmapShader;
        Bitmap bitmap;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float max;
        float f9;
        float f10;
        float f11;
        boolean z;
        boolean z2;
        float f12;
        int i2;
        int i3;
        int i4;
        yj8 yj8Var;
        float f13;
        float f14;
        Bitmap bitmap2;
        float f15;
        float M;
        Bitmap bitmap3;
        float f16;
        float M2;
        float min;
        float f17;
        float f18;
        float f19;
        boolean z3;
        float measureText;
        int i5;
        float f20;
        float f21;
        float f22;
        float f23;
        int i6;
        if (this.x == vj8Var && this.z == i) {
            return this.A;
        }
        this.x = vj8Var;
        this.z = i;
        if (vj8Var.n != null) {
            Bitmap bitmap4 = vj8Var.n;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
        } else {
            bitmapShader = null;
        }
        this.y = bitmapShader;
        ArrayList arrayList = this.o;
        arrayList.clear();
        this.p.clear();
        this.t = null;
        this.u = false;
        RectF rectF = this.s;
        rectF.setEmpty();
        RectF rectF2 = this.q;
        rectF2.setEmpty();
        int M3 = ol.M(12.0f);
        int i7 = this.z;
        int i8 = i7 - (M3 << 1);
        float f24 = M3;
        float f25 = i7 - M3;
        TextPaint textPaint = this.a;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f26 = fontMetrics.descent - fontMetrics.ascent;
        TextPaint textPaint2 = this.b;
        Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
        float f27 = fontMetrics2.descent - fontMetrics2.ascent;
        uj8[] uj8VarArr = this.x.f;
        float M4 = ol.M(28.0f);
        if (this.x.k != null) {
            f = 12.0f;
            float width = bitmap.getWidth() / this.x.k.getHeight();
            f4 = M4 * width;
            f2 = 0.0f;
            float f28 = i8 * 0.5f;
            if (f4 > f28) {
                f4 = f28;
                f3 = f28 / width;
            } else {
                f3 = M4;
            }
        } else {
            f = 12.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        String str = this.x.e;
        TextPaint textPaint3 = this.d;
        if (str != null) {
            if (f4 > f2) {
                f5 = f25;
                i6 = ol.M(8.0f);
            } else {
                f5 = f25;
                i6 = 0;
            }
            f6 = textPaint3.measureText(this.x.e) + i6;
        } else {
            f5 = f25;
            f6 = f2;
        }
        float f29 = f6 + f4;
        TextPaint textPaint4 = textPaint3;
        int min2 = Math.min(2, uj8VarArr.length);
        if (min2 == 0) {
            f7 = f24;
            f8 = M4;
            max = f2;
        } else {
            float f30 = i8;
            f7 = f24;
            f8 = M4;
            max = Math.max(f30 / 4.0f, ((f30 - Math.min(f29, f30 * 0.5f)) - (ol.M(f) * min2)) / min2);
        }
        int length = uj8VarArr.length - 1;
        float f31 = f2;
        while (length >= 0 && length >= uj8VarArr.length - 2) {
            uj8 uj8Var = uj8VarArr[length];
            int i9 = (int) max;
            float f32 = max;
            String str2 = (String) uj8Var.b;
            if (str2 != null) {
                f22 = textPaint.measureText(str2);
            } else {
                f22 = f2;
            }
            int i10 = length;
            String str3 = (String) uj8Var.c;
            if (str3 != null) {
                f23 = textPaint2.measureText(str3);
            } else {
                f23 = f2;
            }
            float max2 = Math.max(f22, f23);
            float f33 = i9;
            TextPaint textPaint5 = textPaint;
            TextPaint textPaint6 = textPaint2;
            float min3 = Math.min(f33, (float) Math.ceil(max2));
            float f34 = f5 - min3;
            int i11 = (int) min3;
            float f35 = f31;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            uj8[] uj8VarArr2 = uj8VarArr;
            float f36 = f7;
            b((String) uj8Var.b, textPaint5, i11, f34, f36, alignment, false);
            b((String) uj8Var.c, textPaint6, i11, f34, f36 + f26, alignment, false);
            f31 = Math.max(f35, f26 + f27);
            f5 = f34 - ol.M(f);
            length = i10 - 1;
            textPaint2 = textPaint6;
            f4 = f4;
            uj8VarArr = uj8VarArr2;
            M3 = M3;
            max = f32;
            textPaint4 = textPaint4;
            f3 = f3;
            f7 = f36;
            textPaint = textPaint5;
        }
        TextPaint textPaint7 = textPaint;
        float f37 = f3;
        TextPaint textPaint8 = textPaint4;
        float f38 = f7;
        float f39 = f31;
        float f40 = f4;
        int i12 = M3;
        float f41 = f8;
        if (this.x.k != null) {
            float f42 = f40 / f37;
            float max3 = Math.max(ol.M(40.0f), f5 - f38);
            if (f40 > max3) {
                f21 = max3 / f42;
                f20 = max3;
            } else {
                f20 = f40;
                f21 = f37;
            }
            a(this.x.k, f38, ((Math.max(f39, f41) - f21) / 2.0f) + f38, f20, f21);
            f9 = f38;
            f11 = f20 + ol.M(8.0f) + f9;
            f10 = Math.max(f39, f21);
        } else {
            f9 = f38;
            f10 = f39;
            f11 = f9;
        }
        if (this.x.e != null) {
            Paint.FontMetrics fontMetrics3 = textPaint8.getFontMetrics();
            float f43 = fontMetrics3.descent - fontMetrics3.ascent;
            float max4 = Math.max(f10, f43);
            b(this.x.e, textPaint8, (int) (f5 - f11), f11, cq1.z(max4, f43, 2.0f, f9), Layout.Alignment.ALIGN_NORMAL, true);
            f10 = max4;
        }
        float M5 = f10 + ol.M(f) + f9;
        vj8 vj8Var2 = this.x;
        uj8[] uj8VarArr3 = vj8Var2.g;
        if (vj8Var2.l != null && ((i5 = vj8Var2.a) == 2 || i5 == 3 || i5 == 4)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && vj8Var2.a == 1 && uj8VarArr3.length >= 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f12 = (i8 - ol.M(48.0f)) / 2.0f;
        } else {
            f12 = i8;
        }
        if (!z && !z2 && this.x.m != null) {
            f12 -= ol.M(74.0f);
        }
        if (z2) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        float M6 = ol.M(22.0f);
        float M7 = ol.M(15.0f);
        float f44 = f12;
        TextPaint textPaint9 = this.c;
        textPaint9.setTextSize(M6);
        int i13 = 0;
        boolean z4 = z2;
        while (i13 < Math.min(i2, uj8VarArr3.length)) {
            String str4 = (String) uj8VarArr3[i13].c;
            if (str4 != null) {
                if (textPaint9.measureText(str4) > f44) {
                    z3 = z;
                    M6 = Math.min(M6, Math.max(M7, (float) Math.floor((M6 * f44) / measureText)));
                    i13++;
                    z = z3;
                }
            }
            z3 = z;
            i13++;
            z = z3;
        }
        boolean z5 = z;
        textPaint9.setTextSize(M6);
        Paint.FontMetrics fontMetrics4 = textPaint7.getFontMetrics();
        float f45 = fontMetrics4.descent - fontMetrics4.ascent;
        Paint.FontMetrics fontMetrics5 = textPaint9.getFontMetrics();
        float f46 = fontMetrics5.descent - fontMetrics5.ascent;
        if (z5) {
            float min4 = Math.min(this.z * (this.x.l.getHeight() / this.x.l.getWidth()), ol.M(150.0f));
            rectF.set(f2, M5, this.z, M5 + min4);
            float max5 = Math.max(ol.M(8.0f), ((min4 - f45) - f46) - ol.M(10.0f)) + M5;
            if (uj8VarArr3.length > 0) {
                uj8 uj8Var2 = uj8VarArr3[0];
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                f19 = f9;
                i4 = 3;
                b((String) uj8Var2.b, textPaint7, i8, f19, max5, alignment2, false);
                b((String) uj8Var2.c, textPaint9, i8, f19, max5 + f45, alignment2, false);
                i3 = i8;
            } else {
                f19 = f9;
                i3 = i8;
                i4 = 3;
            }
            yj8Var = this;
            f14 = min4 + ol.M(10.0f) + M5;
            f13 = f19;
        } else {
            float f47 = f9;
            i3 = i8;
            i4 = 3;
            if (z4) {
                int D = np8.D(48.0f, i3, 2);
                uj8 uj8Var3 = uj8VarArr3[0];
                uj8 uj8Var4 = uj8VarArr3[1];
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                b((String) uj8Var3.b, textPaint7, D, f47, M5, alignment3, false);
                String str5 = (String) uj8Var3.c;
                float f48 = M5 + f45;
                yj8Var = this;
                yj8Var.b(str5, textPaint9, D, f47, f48, alignment3, false);
                f13 = f47;
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_OPPOSITE;
                yj8Var.b((String) uj8Var4.b, textPaint7, D, (yj8Var.z - i12) - D, M5, alignment4, false);
                yj8Var.b((String) uj8Var4.c, textPaint9, D, (yj8Var.z - i12) - D, f48, alignment4, false);
                yj8Var.u = true;
                yj8Var.v = yj8Var.z / 2.0f;
                yj8Var.w = (f46 / 2.0f) + f48;
                M = f45 + f46 + ol.M(f) + M5;
            } else {
                yj8Var = this;
                f13 = f47;
                if (uj8VarArr3.length > 0) {
                    float f49 = i3;
                    float f50 = f45 + f46;
                    if (yj8Var.x.m != null) {
                        float width2 = bitmap2.getWidth() / yj8Var.x.m.getHeight();
                        float min5 = Math.min(ol.M(64.0f), ol.M(64.0f) * width2);
                        float f51 = min5 / width2;
                        yj8Var.a(yj8Var.x.m, (yj8Var.z - i12) - min5, M5, min5, f51);
                        f15 = M5;
                        f49 -= min5 + ol.M(10.0f);
                        f50 = Math.max(f50, f51);
                    } else {
                        f15 = M5;
                    }
                    uj8 uj8Var5 = uj8VarArr3[0];
                    int i14 = (int) f49;
                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                    b((String) uj8Var5.b, textPaint7, i14, f13, f15, alignment5, false);
                    float f52 = f15;
                    yj8Var = this;
                    yj8Var.b((String) uj8Var5.c, textPaint9, i14, f13, f52 + f45, alignment5, false);
                    f13 = f13;
                    M = f50 + ol.M(f) + f52;
                } else {
                    f14 = M5;
                }
            }
            f14 = M;
        }
        int i15 = i3;
        float e = yj8Var.e(yj8Var.x.i, yj8Var.e(yj8Var.x.h, f14, i12, i15, f26, f27), i12, i15, f26, f27);
        if (yj8Var.x.o != null) {
            float height = bitmap3.getHeight() / yj8Var.x.o.getWidth();
            float min6 = Math.min(Math.min(i3, ol.M(286.0f)) * height, ol.M(24.0f));
            float f53 = min6 / height;
            yj8Var.a(yj8Var.x.o, (yj8Var.z - f53) / 2.0f, e, f53, min6);
            f16 = min6 + ol.M(10.0f) + e;
        } else {
            f16 = e;
        }
        if (yj8Var.x.q != null) {
            int M8 = ol.M(8.0f);
            int width3 = yj8Var.x.q.getWidth();
            int height2 = yj8Var.x.q.getHeight();
            int i16 = yj8Var.x.p;
            if (i16 != 1 && i16 != i4) {
                if (i16 == 2) {
                    min = Math.min(i3 - (M8 << 1), ol.M(260.0f));
                    f17 = Math.min(ol.M(90.0f), (height2 * min) / width3);
                } else {
                    min = Math.min(i3 - (M8 << 1), ol.M(260.0f));
                    f17 = ol.M(56.0f);
                }
            } else {
                min = Math.min(ol.M(150.0f), i3 * 0.6f);
                f17 = min;
            }
            float f54 = width3;
            float max6 = Math.max(1.0f, (float) Math.floor(min / f54));
            vj8 vj8Var3 = yj8Var.x;
            int i17 = vj8Var3.p;
            if (i17 != 4 && i17 != 2) {
                f17 = f54 * max6;
                min = f17;
            } else {
                float f55 = f54 * max6;
                if (f55 <= i3 - (M8 << 1)) {
                    min = f55;
                }
            }
            float f56 = M8 << 1;
            float f57 = min + f56;
            float f58 = f17 + f56;
            boolean isEmpty = TextUtils.isEmpty(vj8Var3.r);
            TextPaint textPaint10 = yj8Var.e;
            if (!isEmpty) {
                Paint.FontMetrics fontMetrics6 = textPaint10.getFontMetrics();
                f18 = ol.M(2.0f) + (fontMetrics6.descent - fontMetrics6.ascent);
                f57 = Math.max(f57, Math.min(i3, textPaint10.measureText(yj8Var.x.r) + f56));
            } else {
                f18 = 0.0f;
            }
            float f59 = f58 + f18;
            float f60 = (yj8Var.z - f57) / 2.0f;
            rectF2.set(f60, f16, f60 + f57, f16 + f59);
            float f61 = yj8Var.z;
            float f62 = M8;
            float f63 = f16 + f62;
            RectF rectF3 = yj8Var.r;
            rectF3.set((f61 - min) / 2.0f, f63, (f61 + min) / 2.0f, f17 + f63);
            if (f18 > 0.0f) {
                xj8 b = yj8Var.b(yj8Var.x.r, textPaint10, (int) (f57 - f56), f60 + f62, rectF3.bottom + ol.M(2.0f), Layout.Alignment.ALIGN_CENTER, false);
                yj8Var.t = b;
                arrayList.remove(b);
            }
            M2 = f59 + f13 + f16;
        } else {
            M2 = f16 + (i12 - ol.M(f));
        }
        int ceil = (int) Math.ceil(M2);
        yj8Var.A = ceil;
        return ceil;
    }
}
