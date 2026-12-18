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
public final class ytb extends l4b {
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
    public final kub m0;

    public ytb(kub kubVar, Context context, e eVar) {
        super(context, null);
        this.m0 = kubVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        kub kubVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                kubVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        kubVar.r(keyEvent);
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
        aub aubVar;
        int i2;
        hk9 hk9Var;
        kub kubVar = this.m0;
        float[] fArr = kubVar.s0;
        xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            il8 il8Var = currentPeerView.o0;
            if (il8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!il8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (kubVar.s1 && currentPeerView != null && (hk9Var = currentPeerView.V2) != null) {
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
            Rect rect = cm.Q;
            hk9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            hk9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            kubVar.n0 = false;
            cm.r(kubVar.e1);
            float f3 = kubVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                kubVar.K = ofFloat;
                ofFloat.addUpdateListener(new vtb(this, (byte) 0));
                kubVar.K.addListener(new wtb(this, (byte) 0));
                kubVar.K.setDuration(250L);
                kubVar.K.setInterpolator(i83.f);
                kubVar.K.start();
            }
            if (kubVar.Z >= 0.3f) {
                kubVar.o(true);
            }
            kubVar.O(false);
            kubVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            kubVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                vrb vrbVar = currentPeerView.g0;
                el8 el8Var = currentPeerView.G0;
                pr5 pr5Var = currentPeerView.j0;
                if (pr5Var != null && pr5Var.c0 && vrbVar != null) {
                    if (!pr5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (el8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (el8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(vrbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                pr5 pr5Var2 = currentPeerView.k0;
                if (pr5Var2 != null && pr5Var2.c0 && b6Var != null && !pr5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (el8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (el8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            kubVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!kubVar.y && !kubVar.K0 && !kubVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (kubVar.i0 > 0.0f ? 1 : (kubVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !kubVar.n0 && kubVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (aubVar = kubVar.r0).M0) == 0 && aubVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == aubVar.getAdapter().b() - 1 && aubVar.O0 == 0.0f && i > 0))) || kubVar.b0 != 0.0f)) {
            float f4 = kubVar.b0;
            if (f4 == 0.0f) {
                kubVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && kubVar.c0 > 0.0f) || (i > 0 && kubVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            kubVar.b0 = f4 - floatValue;
            kubVar.V();
            float f5 = kubVar.b0;
            if ((f5 > 0.0f && kubVar.c0 < 0.0f) || (f5 < 0.0f && kubVar.c0 > 0.0f)) {
                kubVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && kubVar.i0 == 0.0f && !kubVar.n0 && !kubVar.O0 && !kubVar.L0 && kubVar.r0.J0 != 1) {
            cm.s1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xl8 currentPeerView2 = kubVar.r0.getCurrentPeerView();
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
                if (kubVar.i0 != 0.0f && !kubVar.j1 && kubVar.t0 < cm.M(20.0f)) {
                    if (kubVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    kubVar.k(z4);
                }
                xl8 x2 = kubVar.x();
                if (x2 != null) {
                    x2.o0.z0 = false;
                }
            }
            if (z && !kubVar.e0) {
                kubVar.i();
            }
            if (!dispatchTouchEvent && (!kub.A1 || !kubVar.u0)) {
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
        kub kubVar = this.m0;
        if (kubVar.b && !kubVar.c) {
            e eVar = this.l0;
            cm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new xtb(this));
        v18.f(kubVar.h).b(kubVar, v18.C5);
        v18.f(kubVar.h).b(kubVar, v18.A5);
        v18.f(kubVar.h).b(kubVar, v18.f1);
        v18.f(kubVar.h).b(kubVar, v18.e1);
        v18.f(kubVar.h).b(kubVar, v18.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        kub kubVar = this.m0;
        v18.f(kubVar.h).n(kubVar, v18.C5);
        v18.f(kubVar.h).n(kubVar, v18.A5);
        v18.f(kubVar.h).n(kubVar, v18.f1);
        v18.f(kubVar.h).n(kubVar, v18.e1);
        v18.f(kubVar.h).n(kubVar, v18.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        kub kubVar = this.m0;
        ((FrameLayout.LayoutParams) kubVar.g1.getLayoutParams()).topMargin = cm.m - cm.M(2.0f);
        kubVar.g1.getLayoutParams().height = cm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mk8 mk8Var;
        int action = motionEvent.getAction();
        kub kubVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            kubVar.n0 = false;
            kubVar.O(false);
            if (kubVar.Z >= 1.0f) {
                kubVar.o(true);
            } else if (!kubVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(kubVar.a0, 0.0f);
                kubVar.K = ofFloat;
                ofFloat.addUpdateListener(new vtb(this, (byte) 1));
                kubVar.K.addListener(new wtb(this, (byte) 1));
                kubVar.K.setDuration(150L);
                kubVar.K.setInterpolator(i83.f);
                kubVar.K.start();
            }
            xl8 x = kubVar.x();
            if (x != null && (mk8Var = x.p0) != null) {
                mk8Var.setAllowTouches(true);
            }
        }
        if (!kubVar.n0 && !kubVar.y && kubVar.d0 == 0.0f && ((kubVar.i0 == 0.0f || (!kubVar.j0 && !kubVar.k0)) && !kubVar.m1)) {
            return false;
        }
        kubVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
