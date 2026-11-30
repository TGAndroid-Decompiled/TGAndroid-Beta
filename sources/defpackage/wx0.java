package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class wx0 {
    private final Path A;
    public final yx0 a;
    public final View b;
    public int c;
    public int d;
    public final mm e;
    public final mm f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final hf0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final mob u;
    public mob v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public wx0(View view, yx0 yx0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        hf0 f0 = xrb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = yx0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        v43 v43Var = v43.h;
        this.e = new mm(320L, view, v43Var);
        this.f = new mm(320L, view, v43Var);
        this.r = yx0Var.F;
        String b = yx0Var.b();
        textPaint = zx0.getTextPaint();
        this.u = new mob(bw3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, hl.o());
        int i = yx0Var.q;
        this.n = i;
        this.p = hl.B(i) < 0.721f;
        o oVar = yx0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = b00.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(2131232198).mutate();
                }
            }
        }
        this.q = yx0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(hl.M(12.0f), hl.M(12.0f));
        path.moveTo(hl.M(12.0f), 0.0f);
        path.lineTo(0.0f, hl.M(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, hl.M(6.33f) / 2.0f);
        path2.lineTo(hl.M(12.66f) / 2.0f, (-hl.M(6.33f)) / 2.0f);
        path2.lineTo(hl.M(12.66f), hl.M(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        float f5;
        float f6;
        float f7;
        int i2;
        int f8 = fn2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f8);
        float f9 = f2 * 255.0f;
        paint.setAlpha((int) f9);
        float f10 = 0.0f;
        paint.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(1.0f), xrb.p1(f2, 268435456));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i3 = 0;
        fArr[0] = f;
        float S1 = hl.S1(f, 0.0f, this.w);
        fArr[7] = S1;
        fArr[6] = S1;
        fArr[5] = S1;
        fArr[4] = S1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f11 = this.q;
        if (f11 > 0.0f && this.w > 0.0f && f2 > 0.0f) {
            canvas.save();
            canvas.clipPath(this.y);
            if (hl.B(f8) > 0.721f) {
                i2 = -16777216;
            } else {
                i2 = -1;
            }
            int p1 = xrb.p1(0.07f * f2 * this.w, i2);
            Paint paint2 = this.h;
            paint2.setColor(p1);
            float f12 = rectF.left;
            i = -16777216;
            canvas.drawRect(f12, rectF.top, (rectF.width() * f11) + f12, rectF.bottom, paint2);
            canvas.restore();
        } else {
            i = -16777216;
        }
        if (this.o) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        if (this.p) {
            f10 = 1.0f;
        }
        float S12 = hl.S1(f4, f10, this.w);
        int f13 = fn2.f(S12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f13);
        paint3.setStrokeWidth(hl.M(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f14 = fn2.f(S12, 553648127, 553648127);
        int M = hl.M(25.0f);
        int M2 = hl.M(25.0f);
        hf0 hf0Var = this.l;
        hf0Var.setBounds(hl.M(25.0f) + (-hl.M(25.0f)), -hl.M(25.0f), hl.M(25.0f) + M, M2);
        if (this.k != f14) {
            this.k = f14;
            xrb.F1(hf0Var, f14, false);
        }
        hf0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + hl.M(18.0f), rectF.centerY() - hl.M(6.0f));
        float f15 = f9 * f3;
        int i4 = (int) f15;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - hl.M(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f15));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int M3 = hl.M(24.0f);
            canvas.save();
            Rect rect = hl.Q;
            float f16 = M3;
            float f17 = f16 / 2.0f;
            rect.set((int) (rectF.left + hl.M(56.0f)), (int) (rectF.centerY() - f17), (int) (rectF.left + hl.M(56.0f) + f16), (int) (rectF.centerY() + f17));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i3 = hl.M(4.0f) + M3;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float M4 = hl.M(24.0f);
                int intrinsicHeight = (int) ((M4 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = hl.Q;
                float f18 = (M4 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + hl.M(56.0f)), (int) (rectF.centerY() - f18), (int) ((intrinsicHeight * 0.7f) + rectF.left + hl.M(56.0f)), (int) (rectF.centerY() + f18));
                if (f13 != this.t) {
                    this.t = f13;
                    drawable.setColorFilter(new PorterDuffColorFilter(f13, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i3 = intrinsicHeight - hl.M(2.0f);
            }
        }
        mob mobVar = this.v;
        if (mobVar != null) {
            mobVar.p = (int) ((rectF.width() - hl.M(100.0f)) - f7);
            f5 = 1.0f;
            mobVar.c(rectF.left + hl.M(60.0f) + i3, rectF.centerY(), se4.z(1.0f, this.w, f2, f3), f13, canvas);
        } else {
            f5 = 1.0f;
        }
        float width = rectF.width() - hl.M(100.0f);
        mob mobVar2 = this.u;
        mobVar2.p = (int) (width - f6);
        float M5 = rectF.left + hl.M(60.0f) + i3;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f5 = this.w;
        }
        mobVar2.c(M5, centerY, f3 * f5 * f2, f13, canvas);
    }

    public final float b() {
        float min;
        boolean z;
        float c = c();
        if (c < 0.0f) {
            min = c + 1.0f;
        } else if (c >= 0.0f && c < 1.0f) {
            min = hl.S1(1.0f, 0.87f, c);
        } else {
            min = (1.0f - Math.min(1.0f, c - 1.0f)) * 0.87f;
        }
        if (this.d >= 0) {
            z = true;
        } else {
            z = false;
        }
        return this.f.d(z) * min;
    }

    public final float c() {
        if (this.d < 0) {
            return this.c;
        }
        return this.e.e(false, this.c);
    }
}
