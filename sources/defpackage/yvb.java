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
public final class yvb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final zvb f;

    public yvb(zvb zvbVar) {
        this.f = zvbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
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
        zvb zvbVar = this.f;
        ImageReceiver imageReceiver = zvbVar.Q;
        float f11 = zvbVar.e;
        y67 y67Var = zvbVar.T;
        y67 y67Var2 = zvbVar.S;
        float f12 = zvbVar.d;
        float f13 = zvbVar.c;
        byte b2 = zvbVar.L;
        RectF rectF = zvbVar.w;
        if (!zvbVar.a0 && zvbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            qf2 qf2Var = zvbVar.H;
            f2 = 255.0f;
            l04 l04Var = (l04) qf2Var.a.f.get(qf2Var.c);
            if (zvbVar.H.a.l()) {
                i = zsb.v0(zsb.Fi, zvbVar.y);
            } else {
                i = l04Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (zvbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = nf4.A(1.0f, zvbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, zvbVar.getWidth() - A, zvbVar.getHeight() - A);
            float f14 = zvbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, zvbVar.getWidth() - f13, zvbVar.getHeight() - f13);
        m04 m04Var = zvbVar.H.a;
        if (m04Var != null) {
            if (m04Var.l()) {
                zvbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    zvbVar.H.getClass();
                    return;
                }
                float M = gl.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = gl.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * zvbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(zvbVar.getMeasuredWidth() - (zvbVar.getMeasuredWidth() * 0.65f), M, zvbVar.getMeasuredWidth() - (zvbVar.getMeasuredWidth() * 0.1f), zvbVar.getMeasuredHeight() * 0.32f);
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
                    y67Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                    y67Var2.Q = (int) (rectF.height() * f4);
                    y67Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(zvbVar.getMeasuredWidth() * 0.1f, zvbVar.getMeasuredHeight() * 0.35f, zvbVar.getMeasuredWidth() * 0.65f, zvbVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + gl.M(5.0f);
                    float M4 = f8 + gl.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    y67Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f9), (int) rectF.right, gl.M(f9) + ((int) rectF.bottom));
                    y67Var.Q = (int) (rectF.height() * f4);
                    y67Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (zvbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = zvbVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - gl.M(8.0f), i4 - gl.M(8.0f), gl.M(8.0f) + i3, gl.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (zvbVar.U == null) {
            float f15 = zvbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, zvbVar.s);
            canvas.save();
            noThemeStaticLayout = zvbVar.getNoThemeStaticLayout();
            canvas.translate((zvbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        m04 m04Var;
        Path path;
        int[] iArr;
        int i;
        zvb zvbVar = this.f;
        float f2 = zvbVar.b;
        Paint paint = zvbVar.r;
        if (this.d != null) {
            canvas.save();
            path = zvbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > zvbVar.getWidth() / zvbVar.getHeight()) {
                    int width = (int) ((zvbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - zvbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, zvbVar.getHeight());
                } else {
                    int height = (int) ((zvbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (zvbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, zvbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, zvbVar.getWidth(), zvbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof sk7) && (i = (iArr = ((sk7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = zvbVar.c;
                RectF rectF = gl.P;
                rectF.set(f3, f3, zvbVar.getWidth() - f3, zvbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        qf2 qf2Var = zvbVar.H;
        if (qf2Var != null && (m04Var = qf2Var.a) != null && m04Var.l() && zvbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(zvbVar.w, f2, f2, zvbVar.s);
    }
}
