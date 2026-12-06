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
public final class zy0 {
    private final Path A;
    public final bz0 a;
    public final View b;
    public int c;
    public int d;
    public final zm e;
    public final zm f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final kg0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final hsb u;
    public hsb v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public zy0(View view, bz0 bz0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        kg0 f0 = svb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = bz0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        n63 n63Var = n63.h;
        this.e = new zm(320L, view, n63Var);
        this.f = new zm(320L, view, n63Var);
        this.r = bz0Var.F;
        String b = bz0Var.b();
        textPaint = cz0.getTextPaint();
        this.u = new hsb(yx3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, ul.o());
        int i = bz0Var.q;
        this.n = i;
        this.p = ul.B(i) < 0.721f;
        o oVar = bz0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = f10.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(2131232198).mutate();
                }
            }
        }
        this.q = bz0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(ul.M(12.0f), ul.M(12.0f));
        path.moveTo(ul.M(12.0f), 0.0f);
        path.lineTo(0.0f, ul.M(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, ul.M(6.33f) / 2.0f);
        path2.lineTo(ul.M(12.66f) / 2.0f, (-ul.M(6.33f)) / 2.0f);
        path2.lineTo(ul.M(12.66f), ul.M(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        float f5;
        float f6;
        float f7;
        int i2;
        int f8 = qo2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f8);
        float f9 = f2 * 255.0f;
        paint.setAlpha((int) f9);
        float f10 = 0.0f;
        paint.setShadowLayer(ul.M(2.33f), 0.0f, ul.M(1.0f), svb.r1(f2, 268435456));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i3 = 0;
        fArr[0] = f;
        float T1 = ul.T1(f, 0.0f, this.w);
        fArr[7] = T1;
        fArr[6] = T1;
        fArr[5] = T1;
        fArr[4] = T1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f11 = this.q;
        if (f11 > 0.0f && this.w > 0.0f && f2 > 0.0f) {
            canvas.save();
            canvas.clipPath(this.y);
            if (ul.B(f8) > 0.721f) {
                i2 = -16777216;
            } else {
                i2 = -1;
            }
            int r1 = svb.r1(0.07f * f2 * this.w, i2);
            Paint paint2 = this.h;
            paint2.setColor(r1);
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
        float T12 = ul.T1(f4, f10, this.w);
        int f13 = qo2.f(T12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f13);
        paint3.setStrokeWidth(ul.M(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f14 = qo2.f(T12, 553648127, 553648127);
        int M = ul.M(25.0f);
        int M2 = ul.M(25.0f);
        kg0 kg0Var = this.l;
        kg0Var.setBounds(ul.M(25.0f) + (-ul.M(25.0f)), -ul.M(25.0f), ul.M(25.0f) + M, M2);
        if (this.k != f14) {
            this.k = f14;
            svb.H1(kg0Var, f14, false);
        }
        kg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + ul.M(18.0f), rectF.centerY() - ul.M(6.0f));
        float f15 = f9 * f3;
        int i4 = (int) f15;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - ul.M(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f15));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int M3 = ul.M(24.0f);
            canvas.save();
            Rect rect = ul.Q;
            float f16 = M3;
            float f17 = f16 / 2.0f;
            rect.set((int) (rectF.left + ul.M(56.0f)), (int) (rectF.centerY() - f17), (int) (rectF.left + ul.M(56.0f) + f16), (int) (rectF.centerY() + f17));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i3 = ul.M(4.0f) + M3;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float M4 = ul.M(24.0f);
                int intrinsicHeight = (int) ((M4 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = ul.Q;
                float f18 = (M4 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + ul.M(56.0f)), (int) (rectF.centerY() - f18), (int) ((intrinsicHeight * 0.7f) + rectF.left + ul.M(56.0f)), (int) (rectF.centerY() + f18));
                if (f13 != this.t) {
                    this.t = f13;
                    drawable.setColorFilter(new PorterDuffColorFilter(f13, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i3 = intrinsicHeight - ul.M(2.0f);
            }
        }
        hsb hsbVar = this.v;
        if (hsbVar != null) {
            hsbVar.p = (int) ((rectF.width() - ul.M(100.0f)) - f7);
            f5 = 1.0f;
            hsbVar.c(rectF.left + ul.M(60.0f) + i3, rectF.centerY(), xg4.z(1.0f, this.w, f2, f3), f13, canvas);
        } else {
            f5 = 1.0f;
        }
        float width = rectF.width() - ul.M(100.0f);
        hsb hsbVar2 = this.u;
        hsbVar2.p = (int) (width - f6);
        float M5 = rectF.left + ul.M(60.0f) + i3;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f5 = this.w;
        }
        hsbVar2.c(M5, centerY, f3 * f5 * f2, f13, canvas);
    }

    public final float b() {
        float min;
        boolean z;
        float c = c();
        if (c < 0.0f) {
            min = c + 1.0f;
        } else if (c >= 0.0f && c < 1.0f) {
            min = ul.T1(1.0f, 0.87f, c);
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
