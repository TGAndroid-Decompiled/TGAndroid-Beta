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
public final class zvb extends i6b {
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
    public final lwb m0;

    public zvb(lwb lwbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = lwbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lwb lwbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                lwbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lwbVar.r(keyEvent);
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
        bwb bwbVar;
        int i2;
        bm9 bm9Var;
        lwb lwbVar = this.m0;
        float[] fArr = lwbVar.s0;
        jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            um8 um8Var = currentPeerView.o0;
            if (um8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!um8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (lwbVar.s1 && currentPeerView != null && (bm9Var = currentPeerView.V2) != null) {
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
            Rect rect = cn.Q;
            bm9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            bm9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            lwbVar.n0 = false;
            cn.r(lwbVar.e1);
            float f3 = lwbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lwbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wvb(this, (byte) 0));
                lwbVar.K.addListener(new xvb(this, (byte) 0));
                lwbVar.K.setDuration(250L);
                lwbVar.K.setInterpolator(m93.f);
                lwbVar.K.start();
            }
            if (lwbVar.Z >= 0.3f) {
                lwbVar.o(true);
            }
            lwbVar.O(false);
            lwbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            lwbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                xtb xtbVar = currentPeerView.g0;
                qm8 qm8Var = currentPeerView.G0;
                ws5 ws5Var = currentPeerView.j0;
                if (ws5Var != null && ws5Var.c0 && xtbVar != null) {
                    if (!ws5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (qm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (qm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(xtbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                ws5 ws5Var2 = currentPeerView.k0;
                if (ws5Var2 != null && ws5Var2.c0 && b6Var != null && !ws5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (qm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (qm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            lwbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!lwbVar.y && !lwbVar.K0 && !lwbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (lwbVar.i0 > 0.0f ? 1 : (lwbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !lwbVar.n0 && lwbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (bwbVar = lwbVar.r0).M0) == 0 && bwbVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == bwbVar.getAdapter().b() - 1 && bwbVar.O0 == 0.0f && i > 0))) || lwbVar.b0 != 0.0f)) {
            float f4 = lwbVar.b0;
            if (f4 == 0.0f) {
                lwbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && lwbVar.c0 > 0.0f) || (i > 0 && lwbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            lwbVar.b0 = f4 - floatValue;
            lwbVar.V();
            float f5 = lwbVar.b0;
            if ((f5 > 0.0f && lwbVar.c0 < 0.0f) || (f5 < 0.0f && lwbVar.c0 > 0.0f)) {
                lwbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && lwbVar.i0 == 0.0f && !lwbVar.n0 && !lwbVar.O0 && !lwbVar.L0 && lwbVar.r0.J0 != 1) {
            cn.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            jn8 currentPeerView2 = lwbVar.r0.getCurrentPeerView();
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
                if (lwbVar.i0 != 0.0f && !lwbVar.j1 && lwbVar.t0 < cn.M(20.0f)) {
                    if (lwbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lwbVar.k(z4);
                }
                jn8 w = lwbVar.w();
                if (w != null) {
                    w.o0.z0 = false;
                }
            }
            if (z && !lwbVar.e0) {
                lwbVar.i();
            }
            if (!dispatchTouchEvent && (!lwb.A1 || !lwbVar.u0)) {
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
        lwb lwbVar = this.m0;
        if (lwbVar.b && !lwbVar.c) {
            e eVar = this.l0;
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new yvb(this));
        j38.f(lwbVar.h).b(lwbVar, j38.G5);
        j38.f(lwbVar.h).b(lwbVar, j38.E5);
        j38.f(lwbVar.h).b(lwbVar, j38.f1);
        j38.f(lwbVar.h).b(lwbVar, j38.e1);
        j38.f(lwbVar.h).b(lwbVar, j38.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        lwb lwbVar = this.m0;
        j38.f(lwbVar.h).n(lwbVar, j38.G5);
        j38.f(lwbVar.h).n(lwbVar, j38.E5);
        j38.f(lwbVar.h).n(lwbVar, j38.f1);
        j38.f(lwbVar.h).n(lwbVar, j38.e1);
        j38.f(lwbVar.h).n(lwbVar, j38.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lwb lwbVar = this.m0;
        ((FrameLayout.LayoutParams) lwbVar.g1.getLayoutParams()).topMargin = cn.m - cn.M(2.0f);
        lwbVar.g1.getLayoutParams().height = cn.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yl8 yl8Var;
        int action = motionEvent.getAction();
        lwb lwbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            lwbVar.n0 = false;
            lwbVar.O(false);
            if (lwbVar.Z >= 1.0f) {
                lwbVar.o(true);
            } else if (!lwbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lwbVar.a0, 0.0f);
                lwbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wvb(this, (byte) 1));
                lwbVar.K.addListener(new xvb(this, (byte) 1));
                lwbVar.K.setDuration(150L);
                lwbVar.K.setInterpolator(m93.f);
                lwbVar.K.start();
            }
            jn8 w = lwbVar.w();
            if (w != null && (yl8Var = w.p0) != null) {
                yl8Var.setAllowTouches(true);
            }
        }
        if (!lwbVar.n0 && !lwbVar.y && lwbVar.d0 == 0.0f && ((lwbVar.i0 == 0.0f || (!lwbVar.j0 && !lwbVar.k0)) && !lwbVar.m1)) {
            return false;
        }
        lwbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
