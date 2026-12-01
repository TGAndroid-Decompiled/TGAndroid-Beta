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
public final class zf6 extends vra implements oo7 {
    public final byte m0 = 0;
    public final c59 n0;
    public boolean o0;
    public final e p0;

    public zf6(bg6 bg6Var, Context context) {
        super(context, null);
        this.p0 = bg6Var;
        this.o0 = true;
        this.n0 = new c59((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        yvc yvcVar = ((cwc) this.p0).y0;
        if (yvcVar != null) {
            yvcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(tec tecVar, int i) {
        int[] iArr = {0};
        w5b w5bVar = new w5b(iArr, (byte) 12);
        this.o0 = true;
        tecVar.j(w5bVar);
        try {
            tecVar.scrollBy(0, i);
            tecVar.u0(w5bVar);
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            tecVar.u0(w5bVar);
            this.o0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        iwc iwcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        gyc gycVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        gyc gycVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.m0) {
            case 1:
                cwc cwcVar = (cwc) this.p0;
                hyc hycVar = cwcVar.p0;
                int i3 = 1;
                if (hycVar != null) {
                    xxc xxcVar = hycVar.C1;
                    LinkedHashMap linkedHashMap = hycVar.f;
                    xxc xxcVar2 = hycVar.B1;
                    boolean z7 = false;
                    if (!hycVar.b && ((iwcVar = hycVar.c.E) == null || !iwcVar.a || hycVar.q0 || hycVar.r0)) {
                        if (!hycVar.b1 && !hycVar.t0 && hycVar.B()) {
                            if (hycVar.i1) {
                                hycVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                hycVar.removeCallbacks(xxcVar2);
                                hycVar.removeCallbacks(xxcVar);
                                hycVar.h0 = null;
                                hycVar.p0 = false;
                                hycVar.j0 = false;
                                hycVar.o0 = false;
                                hycVar.n0 = false;
                                hycVar.r0 = false;
                                hycVar.q0 = false;
                                hycVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                hycVar.s.mapPoints(fArr);
                                gyc gycVar3 = hycVar.i0;
                                if (gycVar3 == null || gycVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (hycVar.Q(gycVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(gycVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = hycVar.M((((float) Math.cos(d)) * f4) + gycVar3.e.a + gycVar3.n.a, (f4 * ((float) Math.sin(d))) + gycVar3.f.a + gycVar3.o.a);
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
                                hycVar.j0 = z4;
                                if (z4) {
                                    gycVar2 = hycVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    gyc gycVar4 = null;
                                    while (it2.hasNext()) {
                                        gyc gycVar5 = (gyc) it2.next();
                                        if (gycVar5.H == 2 && Utilities.t(f5, f6, gycVar5.e.a, gycVar5.f.a) < hycVar.Q(gycVar5) * 0.44f) {
                                            if (gycVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (gycVar5.I <= gycVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            gycVar4 = gycVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    gycVar2 = gycVar4;
                                }
                                hycVar.h0 = gycVar2;
                                if (!hycVar.j0 && gycVar2 != hycVar.i0) {
                                    hycVar.i0 = null;
                                    hycVar.h0();
                                }
                                gyc gycVar6 = hycVar.h0;
                                if (gycVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                hycVar.v0 = z5;
                                if (gycVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            gyc gycVar7 = (gyc) it3.next();
                                            RectF b0 = hycVar.b0(gycVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (hyc.b(gycVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    hycVar.s0 = z6;
                                                    hycVar.h0 = gycVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                gyc gycVar8 = hycVar.h0;
                                if (gycVar8 != null && ((b = gycVar8.H) == 0 || b == 2)) {
                                    hycVar.y0 = x;
                                    hycVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    gyc gycVar9 = hycVar.h0;
                                    hycVar.L0 = gycVar9.H;
                                    hycVar.H0 = gycVar9.e.b;
                                    hycVar.I0 = gycVar9.f.b;
                                    hycVar.K0 = gycVar9.i.b;
                                    hycVar.J0 = gycVar9.h.b;
                                    VelocityTracker velocityTracker = hycVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    hycVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (hycVar.j0) {
                                        hycVar.C0 = Float.NaN;
                                        hycVar.F0 = Float.NaN;
                                        hycVar.D0 = 0.0f;
                                        gyc gycVar10 = hycVar.h0;
                                        hycVar.E0 = gycVar10.i.b;
                                        hycVar.M0 = false;
                                        long j2 = hycVar.O0 + 1;
                                        hycVar.O0 = j2;
                                        gycVar10.I = j2;
                                        hycVar.N(gycVar10, x, y);
                                    } else {
                                        if (hycVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        hycVar.postDelayed(xxcVar2, j);
                                    }
                                    if (hycVar.v0) {
                                        boolean z8 = i2;
                                        hycVar.q0 = z8;
                                        hycVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        hycVar.h0();
                                        z7 = z8;
                                    } else {
                                        hycVar.r0 = i2;
                                        hycVar.postDelayed(xxcVar, 170L);
                                    }
                                } else {
                                    hycVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (hycVar.q0 || hycVar.r0) {
                                    VelocityTracker velocityTracker2 = hycVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(hycVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == hycVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (hycVar.r0) {
                                            hycVar.a();
                                        } else {
                                            hycVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (hycVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, hycVar.y0, hycVar.z0) > ViewConfiguration.get(hycVar.getContext()).getScaledTouchSlop()) {
                                                if (hycVar.s0 && hycVar.h0.H == 0) {
                                                    hycVar.r0 = false;
                                                    hycVar.q0 = true;
                                                    hycVar.removeCallbacks(xxcVar);
                                                    ((zf6) hycVar.d.b).X();
                                                    hycVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    hycVar.X(hycVar.h0, x2, y2);
                                                    hycVar.q(hycVar.h0, x2, y2);
                                                    hycVar.h0();
                                                } else {
                                                    z3 = false;
                                                    hycVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    hycVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (gycVar = hycVar.h0) != null) {
                                                if (!hycVar.o0 && !hycVar.j0) {
                                                    if (Utilities.t(x2, y2, hycVar.y0, hycVar.z0) > ViewConfiguration.get(hycVar.getContext()).getScaledTouchSlop()) {
                                                        hycVar.removeCallbacks(xxcVar2);
                                                        if (!hycVar.n0 && (hycVar.v0 || hycVar.h0.H == 0)) {
                                                            hycVar.X(hycVar.h0, x2, y2);
                                                        }
                                                        if (hycVar.n0) {
                                                            hycVar.q(hycVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    hycVar.N(gycVar, x2, y2);
                                                }
                                                hycVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = hycVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = hycVar.P0.getXVelocity(hycVar.w0);
                                                    f2 = hycVar.P0.getYVelocity(hycVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                hycVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = hycVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                yvc yvcVar2 = cwcVar.y0;
                if (yvcVar2 != null) {
                    yvcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (yvcVar = cwcVar.y0) != null) {
                    kpc kpcVar = yvcVar.i;
                    va vaVar = yvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(kpcVar);
                        yvcVar.c.post(kpcVar);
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
        c59 c59Var = this.n0;
        switch (b) {
            case 0:
                c59Var.b = 0;
                return;
            default:
                if (i == 1) {
                    c59Var.c = 0;
                } else {
                    c59Var.b = 0;
                }
                yvc yvcVar = ((cwc) this.p0).y0;
                if (yvcVar != null) {
                    kpc kpcVar = yvcVar.i;
                    va vaVar = yvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(kpcVar);
                        yvcVar.c.post(kpcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        uf6 uf6Var;
        tec q0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                bg6 bg6Var = (bg6) eVar;
                try {
                    if (view == bg6Var.R && (uf6Var = bg6Var.R0) != null && uf6Var.isAttachedToWindow()) {
                        tb9 currentListView = bg6Var.R0.getCurrentListView();
                        int top = bg6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    gl.d3(new ac6(this, (byte) 5));
                    return;
                }
            default:
                cwc cwcVar = (cwc) eVar;
                if (!this.o0 && i4 != 0 && (q0 = cwcVar.q0()) != null) {
                    if (view == cwcVar.a && cwcVar.u0()) {
                        iArr[1] = a0(q0, i4) + iArr[1];
                        return;
                    } else if (view == q0 && i4 < 0) {
                        iArr[1] = a0(cwcVar.a, i4) + iArr[1];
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
                if (((bg6) this.p0).R0 == null || i != 2) {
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
                bg6 bg6Var = (bg6) this.p0;
                if (z) {
                    bg6Var.m0(this.o0);
                    this.o0 = false;
                    return;
                }
                bg6Var.M0(true);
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
                cwc cwcVar = (cwc) this.p0;
                if (cwcVar.r != size) {
                    cwcVar.r = size;
                    qvc qvcVar = cwcVar.e;
                    if (qvcVar != null) {
                        qvcVar.requestLayout();
                    }
                    ovc ovcVar = cwcVar.f;
                    if (ovcVar != null) {
                        ovcVar.requestLayout();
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
        yvc yvcVar;
        switch (this.m0) {
            case 1:
                cwc cwcVar = (cwc) this.p0;
                if (view == cwcVar.q0() && (yvcVar = cwcVar.y0) != null) {
                    return yvcVar.a((int) f, (int) f2);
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
                c59 c59Var = this.n0;
                if (i2 == 1) {
                    c59Var.c = i;
                    return;
                } else {
                    c59Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf6.r(android.view.View, int, int, int[], int):void");
    }

    public zf6(cwc cwcVar, Context context) {
        super(context, null);
        this.p0 = cwcVar;
        this.n0 = new c59((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
