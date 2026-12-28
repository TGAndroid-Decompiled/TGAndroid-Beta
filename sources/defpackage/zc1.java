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
public final class zc1 extends zx3 {
    public xn0 g0;
    public in0 h0;
    public final wie i0;
    public final tn0 j0;
    public final ed1 k0;

    public zc1(ed1 ed1Var, Context context, zua zuaVar, int i, x73 x73Var, wie wieVar, tn0 tn0Var) {
        super(context, zuaVar, null, i, true, x73Var);
        this.k0 = ed1Var;
        this.i0 = wieVar;
        this.j0 = tn0Var;
    }

    @Override
    public final void C() {
        this.k0.P.a();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ed1 ed1Var = this.k0;
        if ((ed1Var instanceof od1) && ((od1) ed1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
        if (emojiView != null) {
            ed1 ed1Var = this.k0;
            if (ed1Var.getEditTextStyle() == 2 || ed1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ed1Var instanceof id1) {
                    emojiView.setPadding(0, 0, 0, nm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new hk((byte) 1));
        }
    }

    @Override
    public final void h(Canvas canvas, ux3 ux3Var) {
        float Y1;
        Bitmap bitmap;
        ?? r1;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        ux3 ux3Var2 = ux3Var;
        ed1 ed1Var = this.k0;
        xlb xlbVar = ed1Var.d;
        RectF rectF = ed1Var.C0;
        rectF.set(0.0f, 0.0f, ux3Var2.getWidth(), nm.M(29.0f) + ux3Var2.getHeight());
        int i3 = 0;
        if (ed1Var.k0 != null) {
            if (this.h0 == null) {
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
                in0 c = ed1Var.k0.c(ux3Var2, null, false);
                c.q(ksg.i(this.i0));
                this.h0 = c;
                c.u(nm.M(29.0f), nm.M(29.0f), i, i2, true);
                in0 in0Var = this.h0;
                in0Var.X = true;
                in0Var.v(nm.M(32.0f));
                in0 in0Var2 = this.h0;
                in0Var2.V.g = 0.4f;
                in0Var2.o();
            }
            Rect rect = nm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
        } else if (ed1Var.g()) {
            xn0 xn0Var = this.g0;
            if (xn0Var == null) {
                xn0Var = new xn0(this.j0, ux3Var2, 7, false);
                this.g0 = xn0Var;
            }
            ed1Var.h(xn0Var, canvas, ed1Var.C0, nm.M(29.0f), false, 0.0f, -ux3Var2.getY(), false);
            xlbVar.m = nm.M(29.0f);
            xlbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, nm.M(29.0f) + ((int) rectF.bottom));
            xlbVar.draw(canvas);
        } else {
            Paint paint = ed1Var.e;
            FrameLayout frameLayout = ed1Var.N;
            if (ed1Var.r0 > 0.0f && ed1Var.x0 != null && ed1Var.v0 != null && (bitmap = ed1Var.u0) != null && !bitmap.isRecycled()) {
                ed1Var.w0.reset();
                ed1Var.w0.postScale(frameLayout.getWidth() / ed1Var.u0.getWidth(), frameLayout.getHeight() / ed1Var.u0.getHeight());
                float f = 0.0f;
                float f2 = 0.0f;
                ux3 ux3Var3 = ux3Var2;
                while (i3 < 8 && ux3Var3 != null) {
                    f += ux3Var3.getX();
                    f2 += ux3Var3.getY();
                    ViewParent parent = ux3Var3.getParent();
                    if (parent instanceof View) {
                        r1 = (View) parent;
                    } else {
                        r1 = 0;
                    }
                    i3++;
                    ux3Var3 = r1;
                }
                ed1Var.w0.postTranslate(-f, -f2);
                ed1Var.v0.setLocalMatrix(ed1Var.w0);
                ed1Var.x0.setAlpha((int) (ed1Var.r0 * 255.0f * 0.95f));
                canvas.drawRoundRect(rectF, 0.0f, 0.0f, ed1Var.x0);
            }
            if (ed1Var.x0 == null) {
                Y1 = 128.0f;
            } else {
                Y1 = nm.Y1(ed1Var.r0, 128, 153) * 0.95f;
            }
            paint.setAlpha((int) Y1);
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
        }
    }

    @Override
    public final void r() {
        this.k0.P.a();
    }

    @Override
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override
    public final boolean w(int i) {
        ed1 ed1Var = this.k0;
        zc1 zc1Var = ed1Var.f;
        ObjectAnimator objectAnimator = ed1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ed1Var.f0) {
            return false;
        }
        ed1Var.invalidate();
        if (ed1Var.d0) {
            ed1Var.d0 = false;
            if (ed1Var.e0 != i) {
                ObjectAnimator objectAnimator2 = ed1Var.j0;
                if (objectAnimator2 == null || !objectAnimator2.isRunning() || i != ed1Var.f0) {
                    ObjectAnimator objectAnimator3 = ed1Var.j0;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    zc1Var.getEditText().setScrollY(ed1Var.e0);
                    nx3 editText = zc1Var.getEditText();
                    int i2 = ed1Var.e0;
                    ed1Var.f0 = i;
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
                    ed1Var.j0 = ofInt;
                    ofInt.setDuration(240L);
                    ed1Var.j0.setInterpolator(h63.h);
                    ed1Var.j0.addListener(new sz0(this, (byte) 3));
                    ed1Var.j0.start();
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
        this.k0.P.e = true;
    }
}
