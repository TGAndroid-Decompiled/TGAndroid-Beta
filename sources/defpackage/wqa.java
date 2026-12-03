package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class wqa extends View implements sa4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public wqa(Context context, rtb rtbVar) {
        super(context);
        this.h = rtbVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new mqb(of6.M0(2131744679, null), 14.16f, ol.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = ol.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float S1 = ol.S1(0.6f, 1.0f, f3);
        canvas.scale(S1, S1, f, f2);
        cn9.n(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        invalidate();
    }

    @Override
    public final void G(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public final void b(boolean z, boolean z2) {
        float f;
        cn0 cn0Var = (cn0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                cn0Var.a(true, false);
            }
        } else if (drawable instanceof de0) {
            de0 de0Var = (de0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            de0Var.c(z2, f);
        } else {
            cn0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        ta4 ta4Var = (ta4) this.f;
        ta4Var.b();
        ta4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((ara) this.h).O) {
                ((cn0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        ara araVar = (ara) this.h;
        setBackground(wtb.f0(araVar.t0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof de0) {
            ((de0) drawable).a(araVar.r0);
            ((de0) ((Drawable) this.b)).b(araVar.s0);
        } else if (drawable instanceof e67) {
            ((e67) drawable).j = araVar.r0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(araVar.r0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(araVar.s0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(ol.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - ol.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                Object obj = this.f;
                mqb mqbVar = (mqb) obj;
                float M = mqbVar.c + ol.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(wtb.v0(wtb.d7, (rtb) this.h));
                canvas.drawRect(ol.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - ol.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(ol.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - ol.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = ol.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((mqb) obj).c((getWidth() - mqbVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f2 = ((cn0) this.e).e;
                float f3 = ((ta4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f3 < 0.5f) {
                    float B = ttb.B(f3, 2.0f, 1.0f, 1.0f - f2);
                    canvas2 = canvas;
                    a(canvas2, drawable, width, height, B, 0.0f);
                } else {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 != null && f2 < 1.0f) {
                        float f4 = 1.0f - f2;
                        float f5 = (f3 - 0.5f) * 2.0f;
                        if (drawable == null) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        canvas2 = canvas;
                        a(canvas2, drawable2, width, height, Math.min(1.0f, f5 + f) * f4, (-90.0f) * f2);
                    } else {
                        canvas2 = canvas;
                    }
                }
                if (f2 > 0.0f) {
                    a(canvas2, (Drawable) this.d, width, height, f2, (1.0f - f2) * 90.0f);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((ara) this.h).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                ((ara) this.h).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                if (drawable != ((Drawable) this.b) && drawable != ((Drawable) this.c) && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public wqa(ara araVar, Context context) {
        super(context);
        this.h = araVar;
        j63 j63Var = j63.h;
        this.e = new cn0(0, this, j63Var, 380L, false);
        this.f = new ta4(1, this, j63Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231247).mutate();
        d();
    }
}
