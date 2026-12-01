package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class yf6 extends sra implements no7 {
    public final byte m0 = 0;
    public final z49 n0;
    public boolean o0;
    public final e p0;

    public yf6(ag6 ag6Var, Context context) {
        super(context, null);
        this.p0 = ag6Var;
        this.o0 = true;
        this.n0 = new z49((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        vvc vvcVar = ((zvc) this.p0).y0;
        if (vvcVar != null) {
            vvcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(qec qecVar, int i) {
        int[] iArr = {0};
        t5b t5bVar = new t5b(iArr, (byte) 12);
        this.o0 = true;
        qecVar.j(t5bVar);
        try {
            qecVar.scrollBy(0, i);
            qecVar.u0(t5bVar);
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            qecVar.u0(t5bVar);
            this.o0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vvc vvcVar;
        fwc fwcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        dyc dycVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        dyc dycVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.m0) {
            case 1:
                zvc zvcVar = (zvc) this.p0;
                eyc eycVar = zvcVar.p0;
                int i3 = 1;
                if (eycVar != null) {
                    uxc uxcVar = eycVar.C1;
                    LinkedHashMap linkedHashMap = eycVar.f;
                    uxc uxcVar2 = eycVar.B1;
                    boolean z7 = false;
                    if (!eycVar.b && ((fwcVar = eycVar.c.E) == null || !fwcVar.a || eycVar.q0 || eycVar.r0)) {
                        if (!eycVar.b1 && !eycVar.t0 && eycVar.B()) {
                            if (eycVar.i1) {
                                eycVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                eycVar.removeCallbacks(uxcVar2);
                                eycVar.removeCallbacks(uxcVar);
                                eycVar.h0 = null;
                                eycVar.p0 = false;
                                eycVar.j0 = false;
                                eycVar.o0 = false;
                                eycVar.n0 = false;
                                eycVar.r0 = false;
                                eycVar.q0 = false;
                                eycVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                eycVar.s.mapPoints(fArr);
                                dyc dycVar3 = eycVar.i0;
                                if (dycVar3 == null || dycVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (eycVar.Q(dycVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(dycVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = eycVar.M((((float) Math.cos(d)) * f4) + dycVar3.e.a + dycVar3.n.a, (f4 * ((float) Math.sin(d))) + dycVar3.f.a + dycVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < gl.M(22.0f)) {
                                                z4 = i;
                                                i2 = i;
                                            } else {
                                                i4 += 2;
                                                i3 = i;
                                                radians = d;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                i2 = i;
                                eycVar.j0 = z4;
                                if (z4) {
                                    dycVar2 = eycVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    dyc dycVar4 = null;
                                    while (it2.hasNext()) {
                                        dyc dycVar5 = (dyc) it2.next();
                                        if (dycVar5.H == 2 && Utilities.t(f5, f6, dycVar5.e.a, dycVar5.f.a) < eycVar.Q(dycVar5) * 0.44f) {
                                            if (dycVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (dycVar5.I <= dycVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            dycVar4 = dycVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    dycVar2 = dycVar4;
                                }
                                eycVar.h0 = dycVar2;
                                if (!eycVar.j0 && dycVar2 != eycVar.i0) {
                                    eycVar.i0 = null;
                                    eycVar.h0();
                                }
                                dyc dycVar6 = eycVar.h0;
                                if (dycVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                eycVar.v0 = z5;
                                if (dycVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            dyc dycVar7 = (dyc) it3.next();
                                            RectF b0 = eycVar.b0(dycVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (eyc.b(dycVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    eycVar.s0 = z6;
                                                    eycVar.h0 = dycVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                dyc dycVar8 = eycVar.h0;
                                if (dycVar8 != null && ((b = dycVar8.H) == 0 || b == 2)) {
                                    eycVar.y0 = x;
                                    eycVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    dyc dycVar9 = eycVar.h0;
                                    eycVar.L0 = dycVar9.H;
                                    eycVar.H0 = dycVar9.e.b;
                                    eycVar.I0 = dycVar9.f.b;
                                    eycVar.K0 = dycVar9.i.b;
                                    eycVar.J0 = dycVar9.h.b;
                                    VelocityTracker velocityTracker = eycVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    eycVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (eycVar.j0) {
                                        eycVar.C0 = Float.NaN;
                                        eycVar.F0 = Float.NaN;
                                        eycVar.D0 = 0.0f;
                                        dyc dycVar10 = eycVar.h0;
                                        eycVar.E0 = dycVar10.i.b;
                                        eycVar.M0 = false;
                                        long j2 = eycVar.O0 + 1;
                                        eycVar.O0 = j2;
                                        dycVar10.I = j2;
                                        eycVar.N(dycVar10, x, y);
                                    } else {
                                        if (eycVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        eycVar.postDelayed(uxcVar2, j);
                                    }
                                    if (eycVar.v0) {
                                        boolean z8 = i2;
                                        eycVar.q0 = z8;
                                        eycVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        eycVar.h0();
                                        z7 = z8;
                                    } else {
                                        eycVar.r0 = i2;
                                        eycVar.postDelayed(uxcVar, 170L);
                                    }
                                } else {
                                    eycVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (eycVar.q0 || eycVar.r0) {
                                    VelocityTracker velocityTracker2 = eycVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(eycVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == eycVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (eycVar.r0) {
                                            eycVar.a();
                                        } else {
                                            eycVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (eycVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, eycVar.y0, eycVar.z0) > ViewConfiguration.get(eycVar.getContext()).getScaledTouchSlop()) {
                                                if (eycVar.s0 && eycVar.h0.H == 0) {
                                                    eycVar.r0 = false;
                                                    eycVar.q0 = true;
                                                    eycVar.removeCallbacks(uxcVar);
                                                    ((yf6) eycVar.d.b).X();
                                                    eycVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    eycVar.X(eycVar.h0, x2, y2);
                                                    eycVar.q(eycVar.h0, x2, y2);
                                                    eycVar.h0();
                                                } else {
                                                    z3 = false;
                                                    eycVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    eycVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (dycVar = eycVar.h0) != null) {
                                                if (!eycVar.o0 && !eycVar.j0) {
                                                    if (Utilities.t(x2, y2, eycVar.y0, eycVar.z0) > ViewConfiguration.get(eycVar.getContext()).getScaledTouchSlop()) {
                                                        eycVar.removeCallbacks(uxcVar2);
                                                        if (!eycVar.n0 && (eycVar.v0 || eycVar.h0.H == 0)) {
                                                            eycVar.X(eycVar.h0, x2, y2);
                                                        }
                                                        if (eycVar.n0) {
                                                            eycVar.q(eycVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    eycVar.N(dycVar, x2, y2);
                                                }
                                                eycVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = eycVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = eycVar.P0.getXVelocity(eycVar.w0);
                                                    f2 = eycVar.P0.getYVelocity(eycVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                eycVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = eycVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                vvc vvcVar2 = zvcVar.y0;
                if (vvcVar2 != null) {
                    vvcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (vvcVar = zvcVar.y0) != null) {
                    gpc gpcVar = vvcVar.i;
                    va vaVar = vvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(gpcVar);
                        vvcVar.c.post(gpcVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.m0) {
            case 1:
                return this.n0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.m0;
        z49 z49Var = this.n0;
        switch (b) {
            case 0:
                z49Var.b = 0;
                return;
            default:
                if (i == 1) {
                    z49Var.c = 0;
                } else {
                    z49Var.b = 0;
                }
                vvc vvcVar = ((zvc) this.p0).y0;
                if (vvcVar != null) {
                    gpc gpcVar = vvcVar.i;
                    va vaVar = vvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(gpcVar);
                        vvcVar.c.post(gpcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tf6 tf6Var;
        qec q0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                ag6 ag6Var = (ag6) eVar;
                try {
                    if (view == ag6Var.R && (tf6Var = ag6Var.R0) != null && tf6Var.isAttachedToWindow()) {
                        qb9 currentListView = ag6Var.R0.getCurrentListView();
                        int top = ag6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    gl.d3(new f96(this, (byte) 7));
                    return;
                }
            default:
                zvc zvcVar = (zvc) eVar;
                if (!this.o0 && i4 != 0 && (q0 = zvcVar.q0()) != null) {
                    if (view == zvcVar.a && zvcVar.u0()) {
                        iArr[1] = a0(q0, i4) + iArr[1];
                        return;
                    } else if (view == q0 && i4 < 0) {
                        iArr[1] = a0(zvcVar.a, i4) + iArr[1];
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.m0) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                if (((ag6) this.p0).R0 == null || i != 2) {
                    return false;
                }
                return true;
            default:
                if ((i & 2) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.m0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ag6 ag6Var = (ag6) this.p0;
                if (z) {
                    ag6Var.m0(this.o0);
                    this.o0 = false;
                    return;
                }
                ag6Var.M0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.m0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                zvc zvcVar = (zvc) this.p0;
                if (zvcVar.r != size) {
                    zvcVar.r = size;
                    nvc nvcVar = zvcVar.e;
                    if (nvcVar != null) {
                        nvcVar.requestLayout();
                    }
                    lvc lvcVar = zvcVar.f;
                    if (lvcVar != null) {
                        lvcVar.requestLayout();
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        vvc vvcVar;
        switch (this.m0) {
            case 1:
                zvc zvcVar = (zvc) this.p0;
                if (view == zvcVar.q0() && (vvcVar = zvcVar.y0) != null) {
                    return vvcVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.m0) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                this.n0.b = i;
                return;
            default:
                z49 z49Var = this.n0;
                if (i2 == 1) {
                    z49Var.c = i;
                    return;
                } else {
                    z49Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf6.r(android.view.View, int, int, int[], int):void");
    }

    public yf6(zvc zvcVar, Context context) {
        super(context, null);
        this.p0 = zvcVar;
        this.n0 = new z49((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
