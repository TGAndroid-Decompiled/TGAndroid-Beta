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
public final class yf6 extends wra implements oo7 {
    public final byte m0 = 0;
    public final e59 n0;
    public boolean o0;
    public final e p0;

    public yf6(ag6 ag6Var, Context context) {
        super(context, null);
        this.p0 = ag6Var;
        this.o0 = true;
        this.n0 = new e59((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        zvc zvcVar = ((dwc) this.p0).y0;
        if (zvcVar != null) {
            zvcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(vec vecVar, int i) {
        int[] iArr = {0};
        x5b x5bVar = new x5b(iArr, (byte) 12);
        this.o0 = true;
        vecVar.j(x5bVar);
        try {
            vecVar.scrollBy(0, i);
            vecVar.u0(x5bVar);
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            vecVar.u0(x5bVar);
            this.o0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zvc zvcVar;
        jwc jwcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        hyc hycVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        hyc hycVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.m0) {
            case 1:
                dwc dwcVar = (dwc) this.p0;
                iyc iycVar = dwcVar.p0;
                int i3 = 1;
                if (iycVar != null) {
                    yxc yxcVar = iycVar.C1;
                    LinkedHashMap linkedHashMap = iycVar.f;
                    yxc yxcVar2 = iycVar.B1;
                    boolean z7 = false;
                    if (!iycVar.b && ((jwcVar = iycVar.c.E) == null || !jwcVar.a || iycVar.q0 || iycVar.r0)) {
                        if (!iycVar.b1 && !iycVar.t0 && iycVar.B()) {
                            if (iycVar.i1) {
                                iycVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                iycVar.removeCallbacks(yxcVar2);
                                iycVar.removeCallbacks(yxcVar);
                                iycVar.h0 = null;
                                iycVar.p0 = false;
                                iycVar.j0 = false;
                                iycVar.o0 = false;
                                iycVar.n0 = false;
                                iycVar.r0 = false;
                                iycVar.q0 = false;
                                iycVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                iycVar.s.mapPoints(fArr);
                                hyc hycVar3 = iycVar.i0;
                                if (hycVar3 == null || hycVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (iycVar.Q(hycVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(hycVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = iycVar.M((((float) Math.cos(d)) * f4) + hycVar3.e.a + hycVar3.n.a, (f4 * ((float) Math.sin(d))) + hycVar3.f.a + hycVar3.o.a);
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
                                iycVar.j0 = z4;
                                if (z4) {
                                    hycVar2 = iycVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    hyc hycVar4 = null;
                                    while (it2.hasNext()) {
                                        hyc hycVar5 = (hyc) it2.next();
                                        if (hycVar5.H == 2 && Utilities.t(f5, f6, hycVar5.e.a, hycVar5.f.a) < iycVar.Q(hycVar5) * 0.44f) {
                                            if (hycVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (hycVar5.I <= hycVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            hycVar4 = hycVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    hycVar2 = hycVar4;
                                }
                                iycVar.h0 = hycVar2;
                                if (!iycVar.j0 && hycVar2 != iycVar.i0) {
                                    iycVar.i0 = null;
                                    iycVar.h0();
                                }
                                hyc hycVar6 = iycVar.h0;
                                if (hycVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                iycVar.v0 = z5;
                                if (hycVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            hyc hycVar7 = (hyc) it3.next();
                                            RectF b0 = iycVar.b0(hycVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (iyc.b(hycVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    iycVar.s0 = z6;
                                                    iycVar.h0 = hycVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                hyc hycVar8 = iycVar.h0;
                                if (hycVar8 != null && ((b = hycVar8.H) == 0 || b == 2)) {
                                    iycVar.y0 = x;
                                    iycVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    hyc hycVar9 = iycVar.h0;
                                    iycVar.L0 = hycVar9.H;
                                    iycVar.H0 = hycVar9.e.b;
                                    iycVar.I0 = hycVar9.f.b;
                                    iycVar.K0 = hycVar9.i.b;
                                    iycVar.J0 = hycVar9.h.b;
                                    VelocityTracker velocityTracker = iycVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    iycVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (iycVar.j0) {
                                        iycVar.C0 = Float.NaN;
                                        iycVar.F0 = Float.NaN;
                                        iycVar.D0 = 0.0f;
                                        hyc hycVar10 = iycVar.h0;
                                        iycVar.E0 = hycVar10.i.b;
                                        iycVar.M0 = false;
                                        long j2 = iycVar.O0 + 1;
                                        iycVar.O0 = j2;
                                        hycVar10.I = j2;
                                        iycVar.N(hycVar10, x, y);
                                    } else {
                                        if (iycVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        iycVar.postDelayed(yxcVar2, j);
                                    }
                                    if (iycVar.v0) {
                                        boolean z8 = i2;
                                        iycVar.q0 = z8;
                                        iycVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        iycVar.h0();
                                        z7 = z8;
                                    } else {
                                        iycVar.r0 = i2;
                                        iycVar.postDelayed(yxcVar, 170L);
                                    }
                                } else {
                                    iycVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (iycVar.q0 || iycVar.r0) {
                                    VelocityTracker velocityTracker2 = iycVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(iycVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == iycVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (iycVar.r0) {
                                            iycVar.a();
                                        } else {
                                            iycVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (iycVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, iycVar.y0, iycVar.z0) > ViewConfiguration.get(iycVar.getContext()).getScaledTouchSlop()) {
                                                if (iycVar.s0 && iycVar.h0.H == 0) {
                                                    iycVar.r0 = false;
                                                    iycVar.q0 = true;
                                                    iycVar.removeCallbacks(yxcVar);
                                                    ((yf6) iycVar.d.b).X();
                                                    iycVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    iycVar.X(iycVar.h0, x2, y2);
                                                    iycVar.q(iycVar.h0, x2, y2);
                                                    iycVar.h0();
                                                } else {
                                                    z3 = false;
                                                    iycVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    iycVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (hycVar = iycVar.h0) != null) {
                                                if (!iycVar.o0 && !iycVar.j0) {
                                                    if (Utilities.t(x2, y2, iycVar.y0, iycVar.z0) > ViewConfiguration.get(iycVar.getContext()).getScaledTouchSlop()) {
                                                        iycVar.removeCallbacks(yxcVar2);
                                                        if (!iycVar.n0 && (iycVar.v0 || iycVar.h0.H == 0)) {
                                                            iycVar.X(iycVar.h0, x2, y2);
                                                        }
                                                        if (iycVar.n0) {
                                                            iycVar.q(iycVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    iycVar.N(hycVar, x2, y2);
                                                }
                                                iycVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = iycVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = iycVar.P0.getXVelocity(iycVar.w0);
                                                    f2 = iycVar.P0.getYVelocity(iycVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                iycVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = iycVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                zvc zvcVar2 = dwcVar.y0;
                if (zvcVar2 != null) {
                    zvcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (zvcVar = dwcVar.y0) != null) {
                    lpc lpcVar = zvcVar.i;
                    va vaVar = zvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(lpcVar);
                        zvcVar.c.post(lpcVar);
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
        e59 e59Var = this.n0;
        switch (b) {
            case 0:
                e59Var.b = 0;
                return;
            default:
                if (i == 1) {
                    e59Var.c = 0;
                } else {
                    e59Var.b = 0;
                }
                zvc zvcVar = ((dwc) this.p0).y0;
                if (zvcVar != null) {
                    lpc lpcVar = zvcVar.i;
                    va vaVar = zvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(lpcVar);
                        zvcVar.c.post(lpcVar);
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
        vec r0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                ag6 ag6Var = (ag6) eVar;
                try {
                    if (view == ag6Var.R && (tf6Var = ag6Var.R0) != null && tf6Var.isAttachedToWindow()) {
                        ub9 currentListView = ag6Var.R0.getCurrentListView();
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
                dwc dwcVar = (dwc) eVar;
                if (!this.o0 && i4 != 0 && (r0 = dwcVar.r0()) != null) {
                    if (view == dwcVar.a && dwcVar.v0()) {
                        iArr[1] = a0(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = a0(dwcVar.a, i4) + iArr[1];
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
                    ag6Var.n0(this.o0);
                    this.o0 = false;
                    return;
                }
                ag6Var.N0(true);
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
                dwc dwcVar = (dwc) this.p0;
                if (dwcVar.r != size) {
                    dwcVar.r = size;
                    rvc rvcVar = dwcVar.e;
                    if (rvcVar != null) {
                        rvcVar.requestLayout();
                    }
                    pvc pvcVar = dwcVar.f;
                    if (pvcVar != null) {
                        pvcVar.requestLayout();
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
        zvc zvcVar;
        switch (this.m0) {
            case 1:
                dwc dwcVar = (dwc) this.p0;
                if (view == dwcVar.r0() && (zvcVar = dwcVar.y0) != null) {
                    return zvcVar.a((int) f, (int) f2);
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
                e59 e59Var = this.n0;
                if (i2 == 1) {
                    e59Var.c = i;
                    return;
                } else {
                    e59Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf6.r(android.view.View, int, int, int[], int):void");
    }

    public yf6(dwc dwcVar, Context context) {
        super(context, null);
        this.p0 = dwcVar;
        this.n0 = new e59((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
