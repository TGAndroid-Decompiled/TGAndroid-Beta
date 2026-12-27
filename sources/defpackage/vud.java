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
public final class vud {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final wud f;

    public vud(wud wudVar) {
        this.f = wudVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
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
        wud wudVar = this.f;
        ImageReceiver imageReceiver = wudVar.T;
        float f11 = wudVar.e;
        vg7 vg7Var = wudVar.W;
        vg7 vg7Var2 = wudVar.V;
        float f12 = wudVar.d;
        float f13 = wudVar.c;
        byte b2 = wudVar.O;
        RectF rectF = wudVar.w;
        if (!wudVar.d0 && wudVar.H == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            si2 si2Var = wudVar.K;
            f2 = 255.0f;
            a64 a64Var = (a64) si2Var.a.f.get(si2Var.c);
            if (wudVar.K.a.m()) {
                i = ord.u0(ord.xi, wudVar.y);
            } else {
                i = a64Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (wudVar.Q * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = kl4.z(1.0f, wudVar.Q, an.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, wudVar.getWidth() - z, wudVar.getHeight() - z);
            float f14 = wudVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, wudVar.getWidth() - f13, wudVar.getHeight() - f13);
        b64 b64Var = wudVar.K.a;
        if (b64Var != null) {
            if (b64Var.m()) {
                wudVar.K.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    wudVar.K.getClass();
                    return;
                }
                float M = an.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = an.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * wudVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(wudVar.getMeasuredWidth() - (wudVar.getMeasuredWidth() * 0.65f), M, wudVar.getMeasuredWidth() - (wudVar.getMeasuredWidth() * 0.1f), wudVar.getMeasuredHeight() * 0.32f);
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
                    vg7Var2.setBounds((int) rectF.left, ((int) rectF.top) - an.M(2.0f), an.M(f3) + ((int) rectF.right), an.M(2.0f) + ((int) rectF.bottom));
                    vg7Var2.Q = (int) (rectF.height() * f4);
                    vg7Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(wudVar.getMeasuredWidth() * 0.1f, wudVar.getMeasuredHeight() * 0.35f, wudVar.getMeasuredWidth() * 0.65f, wudVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + an.M(5.0f);
                    float M4 = f8 + an.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    vg7Var.setBounds(((int) rectF.left) - an.M(f3), ((int) rectF.top) - an.M(f9), (int) rectF.right, an.M(f9) + ((int) rectF.bottom));
                    vg7Var.Q = (int) (rectF.height() * f4);
                    vg7Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (wudVar.b0 != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - an.M(8.0f), centerY - an.M(8.0f), height + an.M(8.0f), an.M(8.0f) + centerY);
                    imageReceiver.j0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = wudVar.getContext().getDrawable(2131231982).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - an.M(8.0f), i4 - an.M(8.0f), an.M(8.0f) + i3, an.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (wudVar.a0 == null) {
            float f15 = wudVar.b;
            canvas.drawRoundRect(rectF, f15, f15, wudVar.s);
            canvas.save();
            noThemeStaticLayout = wudVar.getNoThemeStaticLayout();
            canvas.translate((wudVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, an.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        b64 b64Var;
        Path path;
        int[] iArr;
        int i;
        wud wudVar = this.f;
        float f2 = wudVar.b;
        Paint paint = wudVar.r;
        if (this.d != null) {
            canvas.save();
            path = wudVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > wudVar.getWidth() / wudVar.getHeight()) {
                    int width = (int) ((wudVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - wudVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, wudVar.getHeight());
                } else {
                    int height = (int) ((wudVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (wudVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, wudVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, wudVar.getWidth(), wudVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof zu7) && (i = (iArr = ((zu7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = wudVar.c;
                RectF rectF = an.P;
                rectF.set(f3, f3, wudVar.getWidth() - f3, wudVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        si2 si2Var = wudVar.K;
        if (si2Var != null && (b64Var = si2Var.a) != null && b64Var.m() && wudVar.R != null) {
            return;
        }
        canvas.drawRoundRect(wudVar.w, f2, f2, wudVar.s);
    }
}
