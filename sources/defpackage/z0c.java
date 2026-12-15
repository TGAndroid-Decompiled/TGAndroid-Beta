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
public final class z0c {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final a1c f;

    public z0c(a1c a1cVar) {
        this.f = a1cVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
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
        a1c a1cVar = this.f;
        ImageReceiver imageReceiver = a1cVar.Q;
        float f11 = a1cVar.e;
        w97 w97Var = a1cVar.T;
        w97 w97Var2 = a1cVar.S;
        float f12 = a1cVar.d;
        float f13 = a1cVar.c;
        byte b2 = a1cVar.L;
        RectF rectF = a1cVar.w;
        if (!a1cVar.a0 && a1cVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            ug2 ug2Var = a1cVar.H;
            f2 = 255.0f;
            b24 b24Var = (b24) ug2Var.a.f.get(ug2Var.c);
            if (a1cVar.H.a.l()) {
                i = vxb.u0(vxb.xi, a1cVar.y);
            } else {
                i = b24Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (a1cVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = go4.z(1.0f, a1cVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, a1cVar.getWidth() - z, a1cVar.getHeight() - z);
            float f14 = a1cVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, a1cVar.getWidth() - f13, a1cVar.getHeight() - f13);
        c24 c24Var = a1cVar.H.a;
        if (c24Var != null) {
            if (c24Var.l()) {
                a1cVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    a1cVar.H.getClass();
                    return;
                }
                float M = bm.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = bm.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * a1cVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(a1cVar.getMeasuredWidth() - (a1cVar.getMeasuredWidth() * 0.65f), M, a1cVar.getMeasuredWidth() - (a1cVar.getMeasuredWidth() * 0.1f), a1cVar.getMeasuredHeight() * 0.32f);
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
                    w97Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                    w97Var2.Q = (int) (rectF.height() * f4);
                    w97Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(a1cVar.getMeasuredWidth() * 0.1f, a1cVar.getMeasuredHeight() * 0.35f, a1cVar.getMeasuredWidth() * 0.65f, a1cVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + bm.M(5.0f);
                    float M4 = f8 + bm.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    w97Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f9), (int) rectF.right, bm.M(f9) + ((int) rectF.bottom));
                    w97Var.Q = (int) (rectF.height() * f4);
                    w97Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (a1cVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = a1cVar.getContext().getDrawable(2131231977).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - bm.M(8.0f), i4 - bm.M(8.0f), bm.M(8.0f) + i3, bm.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (a1cVar.U == null) {
            float f15 = a1cVar.b;
            canvas.drawRoundRect(rectF, f15, f15, a1cVar.s);
            canvas.save();
            noThemeStaticLayout = a1cVar.getNoThemeStaticLayout();
            canvas.translate((a1cVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        c24 c24Var;
        Path path;
        int[] iArr;
        int i;
        a1c a1cVar = this.f;
        float f2 = a1cVar.b;
        Paint paint = a1cVar.r;
        if (this.d != null) {
            canvas.save();
            path = a1cVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > a1cVar.getWidth() / a1cVar.getHeight()) {
                    int width = (int) ((a1cVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - a1cVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, a1cVar.getHeight());
                } else {
                    int height = (int) ((a1cVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (a1cVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, a1cVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, a1cVar.getWidth(), a1cVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof un7) && (i = (iArr = ((un7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = a1cVar.c;
                RectF rectF = bm.P;
                rectF.set(f3, f3, a1cVar.getWidth() - f3, a1cVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        ug2 ug2Var = a1cVar.H;
        if (ug2Var != null && (c24Var = ug2Var.a) != null && c24Var.l() && a1cVar.O != null) {
            return;
        }
        canvas.drawRoundRect(a1cVar.w, f2, f2, a1cVar.s);
    }
}
