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
public final class zeb extends rpa {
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
    public final lfb y0;

    public zeb(lfb lfbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = lfbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zeb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lfb lfbVar = this.y0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                lfbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lfbVar.r(keyEvent);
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
        bfb bfbVar;
        int i2;
        x69 x69Var;
        lfb lfbVar = this.y0;
        float[] fArr = lfbVar.p0;
        x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            h88 h88Var = currentPeerView.A0;
            if (h88Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!h88Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (lfbVar.p1 && currentPeerView != null && (x69Var = currentPeerView.h3) != null) {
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
            Rect rect = hm.Q;
            x69Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            x69Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            lfbVar.k0 = false;
            hm.r(lfbVar.b1);
            float f3 = lfbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new web(this, (byte) 0));
                lfbVar.H.addListener(new xeb(this, (byte) 0));
                lfbVar.H.setDuration(250L);
                lfbVar.H.setInterpolator(r53.f);
                lfbVar.H.start();
            }
            if (lfbVar.W >= 0.3f) {
                lfbVar.o(true);
            }
            lfbVar.O(false);
            lfbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            lfbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                xcb xcbVar = currentPeerView.s0;
                c88 c88Var = currentPeerView.S0;
                ei5 ei5Var = currentPeerView.v0;
                if (ei5Var != null && ei5Var.W && xcbVar != null) {
                    if (!ei5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (c88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (c88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(xcbVar, motionEvent)) {
                        currentPeerView.v0.f(true);
                    }
                }
                ei5 ei5Var2 = currentPeerView.w0;
                if (ei5Var2 != null && ei5Var2.W && b6Var != null && !ei5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (c88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (c88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            lfbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!lfbVar.y && !lfbVar.H0 && !lfbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (lfbVar.f0 > 0.0f ? 1 : (lfbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.w0;
        if (i3 == 0 && !lfbVar.k0 && lfbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (bfbVar = lfbVar.o0).J0) == 0 && bfbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == bfbVar.getAdapter().b() - 1 && bfbVar.L0 == 0.0f && i > 0))) || lfbVar.Y != 0.0f)) {
            float f4 = lfbVar.Y;
            if (f4 == 0.0f) {
                lfbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && lfbVar.Z > 0.0f) || (i > 0 && lfbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            lfbVar.Y = f4 - floatValue;
            lfbVar.V();
            float f5 = lfbVar.Y;
            if ((f5 > 0.0f && lfbVar.Z < 0.0f) || (f5 < 0.0f && lfbVar.Z > 0.0f)) {
                lfbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && lfbVar.f0 == 0.0f && !lfbVar.k0 && !lfbVar.L0 && !lfbVar.I0 && lfbVar.o0.G0 != 1) {
            hm.p1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            x88 currentPeerView2 = lfbVar.o0.getCurrentPeerView();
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
                if (lfbVar.f0 != 0.0f && !lfbVar.g1 && lfbVar.q0 < hm.L(20.0f)) {
                    if (lfbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lfbVar.k(z4);
                }
                x88 w = lfbVar.w();
                if (w != null) {
                    w.A0.w0 = false;
                }
            }
            if (z && !lfbVar.b0) {
                lfbVar.h();
            }
            if (!dispatchTouchEvent && (!lfb.x1 || !lfbVar.r0)) {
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
        lfb lfbVar = this.y0;
        if (lfbVar.b && !lfbVar.c) {
            e eVar = this.x0;
            hm.V2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new yeb(this));
        op7.f(lfbVar.h).b(lfbVar, op7.A5);
        op7.f(lfbVar.h).b(lfbVar, op7.y5);
        op7.f(lfbVar.h).b(lfbVar, op7.d1);
        op7.f(lfbVar.h).b(lfbVar, op7.c1);
        op7.f(lfbVar.h).b(lfbVar, op7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        lfb lfbVar = this.y0;
        op7.f(lfbVar.h).n(lfbVar, op7.A5);
        op7.f(lfbVar.h).n(lfbVar, op7.y5);
        op7.f(lfbVar.h).n(lfbVar, op7.d1);
        op7.f(lfbVar.h).n(lfbVar, op7.c1);
        op7.f(lfbVar.h).n(lfbVar, op7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zeb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lfb lfbVar = this.y0;
        ((FrameLayout.LayoutParams) lfbVar.d1.getLayoutParams()).topMargin = hm.m - hm.L(2.0f);
        lfbVar.d1.getLayoutParams().height = hm.L(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k78 k78Var;
        int action = motionEvent.getAction();
        lfb lfbVar = this.y0;
        if (action == 1 || motionEvent.getAction() == 3) {
            lfbVar.k0 = false;
            lfbVar.O(false);
            if (lfbVar.W >= 1.0f) {
                lfbVar.o(true);
            } else if (!lfbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lfbVar.X, 0.0f);
                lfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new web(this, (byte) 1));
                lfbVar.H.addListener(new xeb(this, (byte) 1));
                lfbVar.H.setDuration(150L);
                lfbVar.H.setInterpolator(r53.f);
                lfbVar.H.start();
            }
            x88 w = lfbVar.w();
            if (w != null && (k78Var = w.B0) != null) {
                k78Var.setAllowTouches(true);
            }
        }
        if (!lfbVar.k0 && !lfbVar.y && lfbVar.a0 == 0.0f && ((lfbVar.f0 == 0.0f || (!lfbVar.g0 && !lfbVar.h0)) && !lfbVar.j1)) {
            return false;
        }
        lfbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
