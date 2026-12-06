package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;
public final class xu extends ce9 {
    public final byte g3;
    public final Object h3;

    public xu(w44 w44Var, Context context, u44 u44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = w44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(ul.M(4.0f));
        qwb.l(this, 20, svb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        rs rsVar = new rs((byte) 6);
        rsVar.i1(0);
        setLayoutManager(rsVar);
        setAdapter(u44Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                if ((view instanceof lk4) && ((lk4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final boolean J0(float f) {
        int i;
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                int M = ul.M(30.0f) + b32Var.f3.b[0];
                if (!b32Var.l1) {
                    i = b32Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                b32 b32Var2 = ((y82) obj).d;
                int M2 = ul.M(30.0f) + b32Var2.f3.b[0];
                if (!b32Var2.l1) {
                    i2 = b32Var2.T.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.J0(f);
        }
    }

    @Override
    public final boolean K0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                if (view == ((d81) obj).X) {
                    return false;
                }
                return true;
            case 18:
                nj4 nj4Var = (nj4) obj;
                if (!nj4Var.isEnabled() || !nj4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.K0(view);
        }
    }

    @Override
    public final boolean M0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((rz0) obj).z0(view, f, f2);
            case 18:
                if (((nj4) obj).n) {
                    int M = ul.M(6.0f);
                    RectF rectF = ((lj4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override
    public final Integer b1(int i) {
        mi4 mi4Var;
        byte b = this.g3;
        Object obj = this.h3;
        nvb nvbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(svb.r1(0.1f, svb.w0(svb.p7, nvbVar)));
                }
                return Integer.valueOf(svb.w0(svb.i6, nvbVar));
            case 17:
                ArrayList arrayList = ((vi4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    mi4Var = (mi4) arrayList.get(i);
                } else {
                    mi4Var = null;
                }
                if (mi4Var != null && mi4Var.l) {
                    return Integer.valueOf(svb.r1(0.12f, svb.w0(svb.p7, nvbVar)));
                }
                return Integer.valueOf(svb.w0(svb.i6, nvbVar));
            case 24:
                return 0;
            default:
                return super.b1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ld ldVar;
        ef9 L;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    h62 h62Var = (h62) obj;
                    if (motionEvent.getY() < h62Var.K0 && (ldVar = h62Var.e0) != null && ldVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= ul.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((hx4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((rb8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((lh6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                ib9 ib9Var = (ib9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && ib9Var.getPullingLeftProgress() > 0.95f) {
                        ib9Var.o();
                    } else if (ib9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = ib9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ib9Var.C0, 0.0f);
                        ib9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new n49(ib9Var, (byte) 5));
                        ib9Var.z0.setDuration(150L);
                        ib9Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((wh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((rb8) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                ea8 ea8Var = ((va8) obj).G;
                if (ea8Var != null) {
                    ea8Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void n0(int i) {
        switch (this.g3) {
            case 26:
                if (i == 0) {
                    ((ga7) this.h3).e.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void o0(int i) {
        boolean z;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 10:
                u72 u72Var = (u72) obj;
                u72Var.invalidate();
                u72Var.d.q1(u72Var, i);
                t72 t72Var = u72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (t72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = t72Var.d();
                    if (d.length == t72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == t72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    t72Var.y = t72Var.d();
                }
                if (z) {
                    t72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((ga7) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                uh7 uh7Var = ((gw1) this.h3).b4;
                if (uh7Var != null) {
                    yt7.f(uh7Var.r).b(uh7Var, 332);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                uh7 uh7Var = ((gw1) this.h3).b4;
                if (uh7Var != null) {
                    ul.r(uh7Var.F);
                    yt7.f(uh7Var.r).n(uh7Var, 332);
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - ul.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((u72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((lf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                ry3 ry3Var = (ry3) obj;
                boolean h = ty2.e().h(motionEvent, ry3Var.b, ry3Var.f, this.o2);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent = getParent().getParent();
                    if (canScrollHorizontally(-1) || canScrollHorizontally(1)) {
                        z = true;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                    ((w44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((hx4) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        k97 k97Var;
        byte b = this.g3;
        int i6 = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((rz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                dh1 dh1Var = (dh1) obj;
                if (dh1Var.w != null && dh1Var.y != null && (i5 = dh1Var.O0) >= 0) {
                    if (dh1Var.N0 != 0) {
                        while (true) {
                            ah1 ah1Var = dh1Var.F;
                            if (i6 < ah1Var.d) {
                                if (i6 >= ah1Var.f && i6 < ah1Var.h) {
                                    ArrayList arrayList = ah1Var.n.q0;
                                    k97Var = (k97) arrayList.get((arrayList.size() - (i6 - ah1Var.f)) - 1);
                                } else {
                                    k97Var = null;
                                }
                                if (k97Var != null && k97Var.T == dh1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    dh1Var.y.h1(i5, dh1Var.P0, true);
                    dh1Var.O0 = -1;
                    dh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                h62 h62Var = (h62) obj;
                h62Var.z0();
                h62Var.w0();
                return;
            case 26:
                ga7 ga7Var = (ga7) obj;
                int i7 = ga7Var.a;
                if (ga7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    ga7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ga7Var.j();
                xu xuVar = ga7Var.f;
                if (ga7Var.V) {
                    if (xuVar.computeVerticalScrollRange() > xuVar.computeVerticalScrollExtent()) {
                        ga7Var.postDelayed(new x97(ga7Var, (byte) 0), 0L);
                    }
                    ga7Var.V = false;
                }
                if (ga7Var.O && i7 == 0) {
                    int i8 = ga7Var.M;
                    int i9 = ga7Var.N;
                    ga7Var.O = false;
                    post(new tt(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((c3a) obj).a();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 24:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - ul.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((u72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((lf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ul.f3(new dy3(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                if (!((ev) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((ik4) obj).o1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 18:
                super.setAlpha(f);
                ((nj4) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public xu(Object obj, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    public xu(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
