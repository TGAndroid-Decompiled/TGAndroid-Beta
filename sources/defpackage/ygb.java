package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ygb extends sra {
    public float m0;
    public float n0;
    public float o0;
    public final float[] p0;
    final Path q0;
    public final RectF r0;
    public final RectF s0;
    public final RectF t0;
    public final RectF u0;
    public final RectF v0;
    public final SparseArray w0;
    public final e x0;
    public final khb y0;

    public ygb(khb khbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = khbVar;
        this.x0 = eVar;
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new RectF();
        this.s0 = new RectF();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new RectF();
        this.w0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ygb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        khb khbVar = this.y0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                khbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        khbVar.r(keyEvent);
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float floatValue;
        int i;
        ahb ahbVar;
        int i2;
        w89 w89Var;
        khb khbVar = this.y0;
        float[] fArr = khbVar.p0;
        ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            da8 da8Var = currentPeerView.A0;
            if (da8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!da8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (khbVar.p1 && currentPeerView != null && (w89Var = currentPeerView.h3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.h3.getReactionsWindow() != null && currentPeerView.h3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.h3.getReactionsWindow().c.getTranslationY());
                currentPeerView.h3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = gl.Q;
            w89Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            w89Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            khbVar.k0 = false;
            gl.r(khbVar.b1);
            float f3 = khbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                khbVar.H = ofFloat;
                ofFloat.addUpdateListener(new vgb(this, (byte) 0));
                khbVar.H.addListener(new wgb(this, (byte) 0));
                khbVar.H.setDuration(250L);
                khbVar.H.setInterpolator(q53.f);
                khbVar.H.start();
            }
            if (khbVar.W >= 0.3f) {
                khbVar.o(true);
            }
            khbVar.O(false);
            khbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            khbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                web webVar = currentPeerView.s0;
                z98 z98Var = currentPeerView.S0;
                kj5 kj5Var = currentPeerView.v0;
                if (kj5Var != null && kj5Var.W && webVar != null) {
                    if (!kj5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (z98Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (z98Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(webVar, motionEvent)) {
                        currentPeerView.v0.f(true);
                    }
                }
                kj5 kj5Var2 = currentPeerView.w0;
                if (kj5Var2 != null && kj5Var2.W && b6Var != null && !kj5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (z98Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (z98Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            khbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!khbVar.y && !khbVar.H0 && !khbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (khbVar.f0 > 0.0f ? 1 : (khbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.w0;
        if (i3 == 0 && !khbVar.k0 && khbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (ahbVar = khbVar.o0).J0) == 0 && ahbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == ahbVar.getAdapter().b() - 1 && ahbVar.L0 == 0.0f && i > 0))) || khbVar.Y != 0.0f)) {
            float f4 = khbVar.Y;
            if (f4 == 0.0f) {
                khbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && khbVar.Z > 0.0f) || (i > 0 && khbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            khbVar.Y = f4 - floatValue;
            khbVar.V();
            float f5 = khbVar.Y;
            if ((f5 > 0.0f && khbVar.Z < 0.0f) || (f5 < 0.0f && khbVar.Z > 0.0f)) {
                khbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && khbVar.f0 == 0.0f && !khbVar.k0 && !khbVar.L0 && !khbVar.I0 && khbVar.o0.G0 != 1) {
            gl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ua8 currentPeerView2 = khbVar.o0.getCurrentPeerView();
            currentPeerView2.N2.b(motionEvent, currentPeerView2.S0, null, null, 0);
            motionEvent.offsetLocation(fArr[0], fArr[1]);
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                sparseArray.put(motionEvent.getPointerId(i4), Float.valueOf(motionEvent.getX(i4)));
            }
        } else {
            sparseArray.clear();
        }
        if (!z3) {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (khbVar.f0 != 0.0f && !khbVar.g1 && khbVar.q0 < gl.M(20.0f)) {
                    if (khbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    khbVar.k(z4);
                }
                ua8 w = khbVar.w();
                if (w != null) {
                    w.A0.w0 = false;
                }
            }
            if (z && !khbVar.b0) {
                khbVar.h();
            }
            if (!dispatchTouchEvent && (!khb.x1 || !khbVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        khb khbVar = this.y0;
        if (khbVar.b && !khbVar.c) {
            e eVar = this.x0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new xgb(this));
        kr7.f(khbVar.h).b(khbVar, kr7.A5);
        kr7.f(khbVar.h).b(khbVar, kr7.y5);
        kr7.f(khbVar.h).b(khbVar, kr7.d1);
        kr7.f(khbVar.h).b(khbVar, kr7.c1);
        kr7.f(khbVar.h).b(khbVar, kr7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        khb khbVar = this.y0;
        kr7.f(khbVar.h).n(khbVar, kr7.A5);
        kr7.f(khbVar.h).n(khbVar, kr7.y5);
        kr7.f(khbVar.h).n(khbVar, kr7.d1);
        kr7.f(khbVar.h).n(khbVar, kr7.c1);
        kr7.f(khbVar.h).n(khbVar, kr7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ygb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        khb khbVar = this.y0;
        ((FrameLayout.LayoutParams) khbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        khbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h98 h98Var;
        int action = motionEvent.getAction();
        khb khbVar = this.y0;
        if (action == 1 || motionEvent.getAction() == 3) {
            khbVar.k0 = false;
            khbVar.O(false);
            if (khbVar.W >= 1.0f) {
                khbVar.o(true);
            } else if (!khbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(khbVar.X, 0.0f);
                khbVar.H = ofFloat;
                ofFloat.addUpdateListener(new vgb(this, (byte) 1));
                khbVar.H.addListener(new wgb(this, (byte) 1));
                khbVar.H.setDuration(150L);
                khbVar.H.setInterpolator(q53.f);
                khbVar.H.start();
            }
            ua8 w = khbVar.w();
            if (w != null && (h98Var = w.B0) != null) {
                h98Var.setAllowTouches(true);
            }
        }
        if (!khbVar.k0 && !khbVar.y && khbVar.a0 == 0.0f && ((khbVar.f0 == 0.0f || (!khbVar.g0 && !khbVar.h0)) && !khbVar.j1)) {
            return false;
        }
        khbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
