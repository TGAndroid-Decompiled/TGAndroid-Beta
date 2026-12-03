package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
public final class vwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final wwb f;

    public vwb(wwb wwbVar) {
        this.f = wwbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
    }

    public final void a(Canvas canvas, float f) {
        float f2;
        int i;
        float f3;
        float f4;
        StaticLayout noThemeStaticLayout;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        byte b;
        float f10;
        wwb wwbVar = this.f;
        ImageReceiver imageReceiver = wwbVar.Q;
        float f11 = wwbVar.e;
        r77 r77Var = wwbVar.T;
        r77 r77Var2 = wwbVar.S;
        float f12 = wwbVar.d;
        float f13 = wwbVar.c;
        byte b2 = wwbVar.L;
        RectF rectF = wwbVar.w;
        if (!wwbVar.a0 && wwbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            dg2 dg2Var = wwbVar.H;
            f2 = 255.0f;
            g14 g14Var = (g14) dg2Var.a.f.get(dg2Var.c);
            if (wwbVar.H.a.l()) {
                i = wtb.v0(wtb.Fi, wwbVar.y);
            } else {
                i = g14Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (wwbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = ig4.A(1.0f, wwbVar.N, ol.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, wwbVar.getWidth() - A, wwbVar.getHeight() - A);
            float f14 = wwbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, wwbVar.getWidth() - f13, wwbVar.getHeight() - f13);
        h14 h14Var = wwbVar.H.a;
        if (h14Var != null) {
            if (h14Var.l()) {
                wwbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    wwbVar.H.getClass();
                    return;
                }
                float M = ol.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = ol.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * wwbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(wwbVar.getMeasuredWidth() - (wwbVar.getMeasuredWidth() * 0.65f), M, wwbVar.getMeasuredWidth() - (wwbVar.getMeasuredWidth() * 0.1f), wwbVar.getMeasuredHeight() * 0.32f);
                } else {
                    f6 = f11;
                    if (b2 == 3) {
                        f7 = 1.2f;
                    } else {
                        f7 = 1.0f;
                    }
                    rectF.set(M2, M, (f7 * f6) + M2, M + f12);
                }
                if (b2 == 3) {
                    paint2 = paint3;
                }
                if (b2 != 0 && b2 != 3) {
                    f9 = 2.0f;
                    f8 = f12;
                    r77Var2.setBounds((int) rectF.left, ((int) rectF.top) - ol.M(2.0f), ol.M(f3) + ((int) rectF.right), ol.M(2.0f) + ((int) rectF.bottom));
                    r77Var2.Q = (int) (rectF.height() * f4);
                    r77Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(wwbVar.getMeasuredWidth() * 0.1f, wwbVar.getMeasuredHeight() * 0.35f, wwbVar.getMeasuredWidth() * 0.65f, wwbVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + ol.M(5.0f);
                    float M4 = f8 + ol.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    r77Var.setBounds(((int) rectF.left) - ol.M(f3), ((int) rectF.top) - ol.M(f9), (int) rectF.right, ol.M(f9) + ((int) rectF.bottom));
                    r77Var.Q = (int) (rectF.height() * f4);
                    r77Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (wwbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - ol.M(8.0f), centerY - ol.M(8.0f), height + ol.M(8.0f), ol.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = wwbVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - ol.M(8.0f), i4 - ol.M(8.0f), ol.M(8.0f) + i3, ol.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (wwbVar.U == null) {
            float f15 = wwbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, wwbVar.s);
            canvas.save();
            noThemeStaticLayout = wwbVar.getNoThemeStaticLayout();
            canvas.translate((wwbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, ol.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        h14 h14Var;
        Path path;
        int[] iArr;
        int i;
        wwb wwbVar = this.f;
        float f2 = wwbVar.b;
        Paint paint = wwbVar.r;
        if (this.d != null) {
            canvas.save();
            path = wwbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > wwbVar.getWidth() / wwbVar.getHeight()) {
                    int width = (int) ((wwbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - wwbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, wwbVar.getHeight());
                } else {
                    int height = (int) ((wwbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (wwbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, wwbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, wwbVar.getWidth(), wwbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof ml7) && (i = (iArr = ((ml7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = wwbVar.c;
                RectF rectF = ol.P;
                rectF.set(f3, f3, wwbVar.getWidth() - f3, wwbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        dg2 dg2Var = wwbVar.H;
        if (dg2Var != null && (h14Var = dg2Var.a) != null && h14Var.l() && wwbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(wwbVar.w, f2, f2, wwbVar.s);
    }
}
