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
public final class xb1 extends tv3 {
    public im0 d0;
    public ul0 e0;
    public final atb f0;
    public final em0 g0;
    public final dc1 h0;

    public xb1(dc1 dc1Var, Context context, wra wraVar, int i, d73 d73Var, atb atbVar, em0 em0Var) {
        super(context, wraVar, null, i, true, d73Var);
        this.h0 = dc1Var;
        this.f0 = atbVar;
        this.g0 = em0Var;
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
        dc1 dc1Var = this.h0;
        if ((dc1Var instanceof mc1) && ((mc1) dc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            dc1 dc1Var = this.h0;
            if (dc1Var.getEditTextStyle() == 2 || dc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (dc1Var instanceof hc1) {
                    emojiView.setPadding(0, 0, 0, gl.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new xi((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, nv3 nv3Var) {
        float V1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        nv3 nv3Var2 = nv3Var;
        dc1 dc1Var = this.h0;
        wib wibVar = dc1Var.d;
        RectF rectF = dc1Var.z0;
        rectF.set(0.0f, 0.0f, nv3Var2.getWidth(), gl.M(29.0f) + nv3Var2.getHeight());
        int i3 = 0;
        if (dc1Var.h0 != null) {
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
                ul0 c = dc1Var.h0.c(nv3Var2, null, false);
                c.q(izd.i(this.f0));
                this.e0 = c;
                c.u(gl.M(29.0f), gl.M(29.0f), i, i2, true);
                ul0 ul0Var = this.e0;
                ul0Var.U = true;
                ul0Var.v(gl.M(32.0f));
                ul0 ul0Var2 = this.e0;
                ul0Var2.S.g = 0.4f;
                ul0Var2.o();
            }
            Rect rect = gl.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
        } else if (dc1Var.g()) {
            im0 im0Var = this.d0;
            if (im0Var == null) {
                im0Var = new im0(this.g0, nv3Var2, 7, false);
                this.d0 = im0Var;
            }
            dc1Var.h(im0Var, canvas, dc1Var.z0, gl.M(29.0f), false, 0.0f, -nv3Var2.getY(), false);
            wibVar.m = gl.M(29.0f);
            wibVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, gl.M(29.0f) + ((int) rectF.bottom));
            wibVar.draw(canvas);
        } else {
            Paint paint = dc1Var.e;
            FrameLayout frameLayout = dc1Var.K;
            if (dc1Var.o0 > 0.0f && dc1Var.u0 != null && dc1Var.s0 != null && (bitmap = dc1Var.r0) != null && !bitmap.isRecycled()) {
                dc1Var.t0.reset();
                dc1Var.t0.postScale(frameLayout.getWidth() / dc1Var.r0.getWidth(), frameLayout.getHeight() / dc1Var.r0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                nv3 nv3Var3 = nv3Var2;
                while (i3 < 8 && nv3Var3 != null) {
                    f += nv3Var3.getX();
                    f2 += nv3Var3.getY();
                    ViewParent parent = nv3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    nv3Var3 = r1;
                }
                dc1Var.t0.postTranslate(-f, -f2);
                dc1Var.s0.setLocalMatrix(dc1Var.t0);
                dc1Var.u0.setAlpha((int) (dc1Var.o0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, dc1Var.u0);
            }
            if (dc1Var.u0 == null) {
                V1 = 128.0f;
            } else {
                V1 = gl.V1(dc1Var.o0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) V1);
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
        dc1 dc1Var = this.h0;
        xb1 xb1Var = dc1Var.f;
        ObjectAnimator objectAnimator = dc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == dc1Var.c0) {
            return false;
        }
        dc1Var.invalidate();
        if (dc1Var.a0) {
            dc1Var.a0 = false;
            if (dc1Var.b0 != i) {
                ObjectAnimator objectAnimator2 = dc1Var.g0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != dc1Var.c0) {
                    ObjectAnimator objectAnimator3 = dc1Var.g0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    xb1Var.getEditText().setScrollY(dc1Var.b0);
                    fv3 editText = xb1Var.getEditText();
                    int i2 = dc1Var.b0;
                    dc1Var.c0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    dc1Var.g0 = ofInt;
                    ofInt.setDuration(240L);
                    dc1Var.g0.setInterpolator(q53.h);
                    dc1Var.g0.addListener(new n81(this, (byte) 2));
                    dc1Var.g0.start();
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
