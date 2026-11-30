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
public final class xfb extends rqa {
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
    public final jgb y0;

    public xfb(jgb jgbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = jgbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        jgb jgbVar = this.y0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                jgbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        jgbVar.r(keyEvent);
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
        zfb zfbVar;
        int i2;
        w79 w79Var;
        jgb jgbVar = this.y0;
        float[] fArr = jgbVar.p0;
        t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            d98 d98Var = currentPeerView.A0;
            if (d98Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!d98Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (jgbVar.p1 && currentPeerView != null && (w79Var = currentPeerView.h3) != null) {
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
            Rect rect = hl.Q;
            w79Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            w79Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            jgbVar.k0 = false;
            hl.r(jgbVar.b1);
            float f3 = jgbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                jgbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ufb(this, (byte) 0));
                jgbVar.H.addListener(new vfb(this, (byte) 0));
                jgbVar.H.setDuration(250L);
                jgbVar.H.setInterpolator(v43.f);
                jgbVar.H.start();
            }
            if (jgbVar.W >= 0.3f) {
                jgbVar.o(true);
            }
            jgbVar.O(false);
            jgbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            jgbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                vdb vdbVar = currentPeerView.s0;
                z88 z88Var = currentPeerView.S0;
                ni5 ni5Var = currentPeerView.v0;
                if (ni5Var != null && ni5Var.W && vdbVar != null) {
                    if (!ni5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (z88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (z88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(vdbVar, motionEvent)) {
                        currentPeerView.v0.f(true);
                    }
                }
                ni5 ni5Var2 = currentPeerView.w0;
                if (ni5Var2 != null && ni5Var2.W && b6Var != null && !ni5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (z88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (z88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            jgbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!jgbVar.y && !jgbVar.H0 && !jgbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (jgbVar.f0 > 0.0f ? 1 : (jgbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.w0;
        if (i3 == 0 && !jgbVar.k0 && jgbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (zfbVar = jgbVar.o0).J0) == 0 && zfbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == zfbVar.getAdapter().b() - 1 && zfbVar.L0 == 0.0f && i > 0))) || jgbVar.Y != 0.0f)) {
            float f4 = jgbVar.Y;
            if (f4 == 0.0f) {
                jgbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && jgbVar.Z > 0.0f) || (i > 0 && jgbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            jgbVar.Y = f4 - floatValue;
            jgbVar.V();
            float f5 = jgbVar.Y;
            if ((f5 > 0.0f && jgbVar.Z < 0.0f) || (f5 < 0.0f && jgbVar.Z > 0.0f)) {
                jgbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && jgbVar.f0 == 0.0f && !jgbVar.k0 && !jgbVar.L0 && !jgbVar.I0 && jgbVar.o0.G0 != 1) {
            hl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            t98 currentPeerView2 = jgbVar.o0.getCurrentPeerView();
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
                if (jgbVar.f0 != 0.0f && !jgbVar.g1 && jgbVar.q0 < hl.M(20.0f)) {
                    if (jgbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jgbVar.k(z4);
                }
                t98 w = jgbVar.w();
                if (w != null) {
                    w.A0.w0 = false;
                }
            }
            if (z && !jgbVar.b0) {
                jgbVar.h();
            }
            if (!dispatchTouchEvent && (!jgb.x1 || !jgbVar.r0)) {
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
        jgb jgbVar = this.y0;
        if (jgbVar.b && !jgbVar.c) {
            e eVar = this.x0;
            hl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new wfb(this));
        lq7.f(jgbVar.h).b(jgbVar, lq7.A5);
        lq7.f(jgbVar.h).b(jgbVar, lq7.y5);
        lq7.f(jgbVar.h).b(jgbVar, lq7.d1);
        lq7.f(jgbVar.h).b(jgbVar, lq7.c1);
        lq7.f(jgbVar.h).b(jgbVar, lq7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        jgb jgbVar = this.y0;
        lq7.f(jgbVar.h).n(jgbVar, lq7.A5);
        lq7.f(jgbVar.h).n(jgbVar, lq7.y5);
        lq7.f(jgbVar.h).n(jgbVar, lq7.d1);
        lq7.f(jgbVar.h).n(jgbVar, lq7.c1);
        lq7.f(jgbVar.h).n(jgbVar, lq7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jgb jgbVar = this.y0;
        ((FrameLayout.LayoutParams) jgbVar.d1.getLayoutParams()).topMargin = hl.m - hl.M(2.0f);
        jgbVar.d1.getLayoutParams().height = hl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h88 h88Var;
        int action = motionEvent.getAction();
        jgb jgbVar = this.y0;
        if (action == 1 || motionEvent.getAction() == 3) {
            jgbVar.k0 = false;
            jgbVar.O(false);
            if (jgbVar.W >= 1.0f) {
                jgbVar.o(true);
            } else if (!jgbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jgbVar.X, 0.0f);
                jgbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ufb(this, (byte) 1));
                jgbVar.H.addListener(new vfb(this, (byte) 1));
                jgbVar.H.setDuration(150L);
                jgbVar.H.setInterpolator(v43.f);
                jgbVar.H.start();
            }
            t98 w = jgbVar.w();
            if (w != null && (h88Var = w.B0) != null) {
                h88Var.setAllowTouches(true);
            }
        }
        if (!jgbVar.k0 && !jgbVar.y && jgbVar.a0 == 0.0f && ((jgbVar.f0 == 0.0f || (!jgbVar.g0 && !jgbVar.h0)) && !jgbVar.j1)) {
            return false;
        }
        jgbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
