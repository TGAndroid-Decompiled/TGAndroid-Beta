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
public final class wub {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final xub f;

    public wub(xub xubVar) {
        this.f = xubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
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
        xub xubVar = this.f;
        ImageReceiver imageReceiver = xubVar.Q;
        float f11 = xubVar.e;
        a67 a67Var = xubVar.T;
        a67 a67Var2 = xubVar.S;
        float f12 = xubVar.d;
        float f13 = xubVar.c;
        byte b2 = xubVar.L;
        RectF rectF = xubVar.w;
        if (!xubVar.a0 && xubVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            xe2 xe2Var = xubVar.H;
            f2 = 255.0f;
            pz3 pz3Var = (pz3) xe2Var.a.f.get(xe2Var.c);
            if (xubVar.H.a.l()) {
                i = xrb.v0(xrb.Fi, xubVar.y);
            } else {
                i = pz3Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (xubVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = se4.A(1.0f, xubVar.N, hl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, xubVar.getWidth() - A, xubVar.getHeight() - A);
            float f14 = xubVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, xubVar.getWidth() - f13, xubVar.getHeight() - f13);
        qz3 qz3Var = xubVar.H.a;
        if (qz3Var != null) {
            if (qz3Var.l()) {
                xubVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    xubVar.H.getClass();
                    return;
                }
                float M = hl.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = hl.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * xubVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(xubVar.getMeasuredWidth() - (xubVar.getMeasuredWidth() * 0.65f), M, xubVar.getMeasuredWidth() - (xubVar.getMeasuredWidth() * 0.1f), xubVar.getMeasuredHeight() * 0.32f);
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
                    a67Var2.setBounds((int) rectF.left, ((int) rectF.top) - hl.M(2.0f), hl.M(f3) + ((int) rectF.right), hl.M(2.0f) + ((int) rectF.bottom));
                    a67Var2.Q = (int) (rectF.height() * f4);
                    a67Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(xubVar.getMeasuredWidth() * 0.1f, xubVar.getMeasuredHeight() * 0.35f, xubVar.getMeasuredWidth() * 0.65f, xubVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + hl.M(5.0f);
                    float M4 = f8 + hl.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    a67Var.setBounds(((int) rectF.left) - hl.M(f3), ((int) rectF.top) - hl.M(f9), (int) rectF.right, hl.M(f9) + ((int) rectF.bottom));
                    a67Var.Q = (int) (rectF.height() * f4);
                    a67Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (xubVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - hl.M(8.0f), centerY - hl.M(8.0f), height + hl.M(8.0f), hl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = xubVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - hl.M(8.0f), i4 - hl.M(8.0f), hl.M(8.0f) + i3, hl.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (xubVar.U == null) {
            float f15 = xubVar.b;
            canvas.drawRoundRect(rectF, f15, f15, xubVar.s);
            canvas.save();
            noThemeStaticLayout = xubVar.getNoThemeStaticLayout();
            canvas.translate((xubVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, hl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        qz3 qz3Var;
        Path path;
        int[] iArr;
        int i;
        xub xubVar = this.f;
        float f2 = xubVar.b;
        Paint paint = xubVar.r;
        if (this.d != null) {
            canvas.save();
            path = xubVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > xubVar.getWidth() / xubVar.getHeight()) {
                    int width = (int) ((xubVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - xubVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, xubVar.getHeight());
                } else {
                    int height = (int) ((xubVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (xubVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, xubVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, xubVar.getWidth(), xubVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof sj7) && (i = (iArr = ((sj7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = xubVar.c;
                RectF rectF = hl.P;
                rectF.set(f3, f3, xubVar.getWidth() - f3, xubVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        xe2 xe2Var = xubVar.H;
        if (xe2Var != null && (qz3Var = xe2Var.a) != null && qz3Var.l() && xubVar.O != null) {
            return;
        }
        canvas.drawRoundRect(xubVar.w, f2, f2, xubVar.s);
    }
}
