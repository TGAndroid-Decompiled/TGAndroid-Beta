package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
public final class xc1 extends mx3 {
    public gn0 d0;
    public rm0 e0;
    public final ayb f0;
    public final cn0 g0;
    public final dd1 h0;

    public xc1(dd1 dd1Var, Context context, nwa nwaVar, int i, s83 s83Var, ayb aybVar, cn0 cn0Var) {
        super(context, nwaVar, null, i, true, s83Var);
        this.h0 = dd1Var;
        this.f0 = aybVar;
        this.g0 = cn0Var;
    }

    @Override
    public final void C() {
        this.h0.M.a();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dd1 dd1Var = this.h0;
        if ((dd1Var instanceof md1) && ((md1) dd1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
        if (emojiView != null) {
            dd1 dd1Var = this.h0;
            if (dd1Var.getEditTextStyle() == 2 || dd1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (dd1Var instanceof hd1) {
                    emojiView.setPadding(0, 0, 0, bm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new sj((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, gx3 gx3Var) {
        float X1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        gx3 gx3Var2 = gx3Var;
        dd1 dd1Var = this.h0;
        xnb xnbVar = dd1Var.d;
        RectF rectF = dd1Var.z0;
        rectF.set(0.0f, 0.0f, gx3Var2.getWidth(), bm.M(29.0f) + gx3Var2.getHeight());
        int i3 = 0;
        if (dd1Var.h0 != null) {
            if (this.e0 == null) {
                if (Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    if (roundedCorner == null) {
                        i2 = 0;
                    } else {
                        i2 = roundedCorner.getRadius();
                    }
                    if (roundedCorner2 == null) {
                        i = 0;
                    } else {
                        i = roundedCorner2.getRadius();
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                rm0 c = dd1Var.h0.c(gx3Var2, null, false);
                c.q(s4e.i(this.f0));
                this.e0 = c;
                c.u(bm.M(29.0f), bm.M(29.0f), i, i2, true);
                rm0 rm0Var = this.e0;
                rm0Var.V = true;
                rm0Var.v(bm.M(32.0f));
                rm0 rm0Var2 = this.e0;
                rm0Var2.T.g = 0.4f;
                rm0Var2.o();
            }
            Rect rect = bm.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
        } else if (dd1Var.g()) {
            gn0 gn0Var = this.d0;
            if (gn0Var == null) {
                gn0Var = new gn0(this.g0, gx3Var2, 7, false);
                this.d0 = gn0Var;
            }
            dd1Var.h(gn0Var, canvas, dd1Var.z0, bm.M(29.0f), false, 0.0f, -gx3Var2.getY(), false);
            xnbVar.m = bm.M(29.0f);
            xnbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, bm.M(29.0f) + ((int) rectF.bottom));
            xnbVar.draw(canvas);
        } else {
            Paint paint = dd1Var.e;
            FrameLayout frameLayout = dd1Var.K;
            if (dd1Var.o0 > 0.0f && dd1Var.u0 != null && dd1Var.s0 != null && (bitmap = dd1Var.r0) != null && !bitmap.isRecycled()) {
                dd1Var.t0.reset();
                dd1Var.t0.postScale(frameLayout.getWidth() / dd1Var.r0.getWidth(), frameLayout.getHeight() / dd1Var.r0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                gx3 gx3Var3 = gx3Var2;
                while (i3 < 8 && gx3Var3 != null) {
                    f += gx3Var3.getX();
                    f2 += gx3Var3.getY();
                    ViewParent parent = gx3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    gx3Var3 = r1;
                }
                dd1Var.t0.postTranslate(-f, -f2);
                dd1Var.s0.setLocalMatrix(dd1Var.t0);
                dd1Var.u0.setAlpha((int) (dd1Var.o0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, dd1Var.u0);
            }
            if (dd1Var.u0 == null) {
                X1 = 128.0f;
            } else {
                X1 = bm.X1(dd1Var.o0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) X1);
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
        }
    }

    @Override
    public final void r() {
        this.h0.M.a();
    }

    @Override
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override
    public final boolean w(int i) {
        dd1 dd1Var = this.h0;
        xc1 xc1Var = dd1Var.f;
        ObjectAnimator objectAnimator = dd1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == dd1Var.c0) {
            return false;
        }
        dd1Var.invalidate();
        if (dd1Var.a0) {
            dd1Var.a0 = false;
            if (dd1Var.b0 != i) {
                ObjectAnimator objectAnimator2 = dd1Var.g0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != dd1Var.c0) {
                    ObjectAnimator objectAnimator3 = dd1Var.g0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    xc1Var.getEditText().setScrollY(dd1Var.b0);
                    yw3 editText = xc1Var.getEditText();
                    int i2 = dd1Var.b0;
                    dd1Var.c0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    dd1Var.g0 = ofInt;
                    ofInt.setDuration(240L);
                    dd1Var.g0.setInterpolator(f73.h);
                    dd1Var.g0.addListener(new o91(this, (byte) 2));
                    dd1Var.g0.start();
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void x() {
        this.h0.M.e = true;
    }
}
