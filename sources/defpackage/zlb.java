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
public final class zlb extends uwa {
    public float a0;
    public float b0;
    public float c0;
    public final float[] d0;
    final Path e0;
    public final RectF f0;
    public final RectF g0;
    public final RectF h0;
    public final RectF i0;
    public final RectF j0;
    public final SparseArray k0;
    public final e l0;
    public final lmb m0;

    public zlb(lmb lmbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = lmbVar;
        this.l0 = eVar;
        this.d0 = new float[8];
        this.e0 = new Path();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lmb lmbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                lmbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lmbVar.r(keyEvent);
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
        bmb bmbVar;
        int i2;
        ne9 ne9Var;
        lmb lmbVar = this.m0;
        float[] fArr = lmbVar.s0;
        tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            eg8 eg8Var = currentPeerView.o0;
            if (eg8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!eg8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (lmbVar.s1 && currentPeerView != null && (ne9Var = currentPeerView.V2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.V2.getReactionsWindow() != null && currentPeerView.V2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.V2.getReactionsWindow().c.getTranslationY());
                currentPeerView.V2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = nm.Q;
            ne9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ne9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            lmbVar.n0 = false;
            nm.r(lmbVar.e1);
            float f3 = lmbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lmbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, (byte) 0));
                lmbVar.K.addListener(new xlb(this, (byte) 0));
                lmbVar.K.setDuration(250L);
                lmbVar.K.setInterpolator(i63.f);
                lmbVar.K.start();
            }
            if (lmbVar.Z >= 0.3f) {
                lmbVar.o(true);
            }
            lmbVar.O(false);
            lmbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            lmbVar.e0 = false;
            if (currentPeerView != null) {
                a6 a6Var = currentPeerView.c0;
                yjb yjbVar = currentPeerView.g0;
                ag8 ag8Var = currentPeerView.G0;
                an5 an5Var = currentPeerView.j0;
                if (an5Var != null && an5Var.c0 && yjbVar != null) {
                    if (!an5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ag8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ag8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(yjbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                an5 an5Var2 = currentPeerView.k0;
                if (an5Var2 != null && an5Var2.c0 && a6Var != null && !an5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ag8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ag8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(a6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            lmbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!lmbVar.y && !lmbVar.K0 && !lmbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (lmbVar.i0 > 0.0f ? 1 : (lmbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !lmbVar.n0 && lmbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (bmbVar = lmbVar.r0).M0) == 0 && bmbVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == bmbVar.getAdapter().b() - 1 && bmbVar.O0 == 0.0f && i > 0))) || lmbVar.b0 != 0.0f)) {
            float f4 = lmbVar.b0;
            if (f4 == 0.0f) {
                lmbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && lmbVar.c0 > 0.0f) || (i > 0 && lmbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            lmbVar.b0 = f4 - floatValue;
            lmbVar.V();
            float f5 = lmbVar.b0;
            if ((f5 > 0.0f && lmbVar.c0 < 0.0f) || (f5 < 0.0f && lmbVar.c0 > 0.0f)) {
                lmbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && lmbVar.i0 == 0.0f && !lmbVar.n0 && !lmbVar.O0 && !lmbVar.L0 && lmbVar.r0.J0 != 1) {
            nm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            tg8 currentPeerView2 = lmbVar.r0.getCurrentPeerView();
            currentPeerView2.B2.b(motionEvent, currentPeerView2.G0, null, null, 0);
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
                if (lmbVar.i0 != 0.0f && !lmbVar.j1 && lmbVar.t0 < nm.M(20.0f)) {
                    if (lmbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lmbVar.k(z4);
                }
                tg8 x2 = lmbVar.x();
                if (x2 != null) {
                    x2.o0.z0 = false;
                }
            }
            if (z && !lmbVar.e0) {
                lmbVar.j();
            }
            if (!dispatchTouchEvent && (!lmb.A1 || !lmbVar.u0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.m0.C0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lmb lmbVar = this.m0;
        if (lmbVar.b && !lmbVar.c) {
            e eVar = this.l0;
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new ylb(this));
        ex7.f(lmbVar.h).b(lmbVar, ex7.G5);
        ex7.f(lmbVar.h).b(lmbVar, ex7.E5);
        ex7.f(lmbVar.h).b(lmbVar, ex7.f1);
        ex7.f(lmbVar.h).b(lmbVar, ex7.e1);
        ex7.f(lmbVar.h).b(lmbVar, ex7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        lmb lmbVar = this.m0;
        ex7.f(lmbVar.h).n(lmbVar, ex7.G5);
        ex7.f(lmbVar.h).n(lmbVar, ex7.E5);
        ex7.f(lmbVar.h).n(lmbVar, ex7.f1);
        ex7.f(lmbVar.h).n(lmbVar, ex7.e1);
        ex7.f(lmbVar.h).n(lmbVar, ex7.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lmb lmbVar = this.m0;
        ((FrameLayout.LayoutParams) lmbVar.g1.getLayoutParams()).topMargin = nm.m - nm.M(2.0f);
        lmbVar.g1.getLayoutParams().height = nm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if8 if8Var;
        int action = motionEvent.getAction();
        lmb lmbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            lmbVar.n0 = false;
            lmbVar.O(false);
            if (lmbVar.Z >= 1.0f) {
                lmbVar.o(true);
            } else if (!lmbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lmbVar.a0, 0.0f);
                lmbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, (byte) 1));
                lmbVar.K.addListener(new xlb(this, (byte) 1));
                lmbVar.K.setDuration(150L);
                lmbVar.K.setInterpolator(i63.f);
                lmbVar.K.start();
            }
            tg8 x = lmbVar.x();
            if (x != null && (if8Var = x.p0) != null) {
                if8Var.setAllowTouches(true);
            }
        }
        if (!lmbVar.n0 && !lmbVar.y && lmbVar.d0 == 0.0f && ((lmbVar.i0 == 0.0f || (!lmbVar.j0 && !lmbVar.k0)) && !lmbVar.m1)) {
            return false;
        }
        lmbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
