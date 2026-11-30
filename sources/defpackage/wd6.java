package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class wd6 extends jpa implements mm7 {
    public final byte g0 = 1;
    public final u29 h0;
    public boolean i0;
    public final e j0;

    public wd6(yd6 yd6Var, Context context) {
        super(context, null);
        this.j0 = yd6Var;
        this.i0 = true;
        this.h0 = new u29((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        ktc ktcVar = ((otc) this.j0).t0;
        if (ktcVar != null) {
            ktcVar.e(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(hcc hccVar, int i) {
        int[] iArr = {0};
        v6b v6bVar = new v6b(iArr, (byte) 11);
        this.i0 = true;
        hccVar.j(v6bVar);
        try {
            hccVar.scrollBy(0, i);
            ArrayList arrayList = hccVar.x0;
            if (arrayList != null) {
                arrayList.remove(v6bVar);
            }
            this.i0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ArrayList arrayList2 = hccVar.x0;
            if (arrayList2 != null) {
                arrayList2.remove(v6bVar);
            }
            this.i0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ktc ktcVar;
        utc utcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        svc svcVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        svc svcVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.g0) {
            case 1:
                otc otcVar = (otc) this.j0;
                tvc tvcVar = otcVar.k0;
                int i3 = 1;
                if (tvcVar != null) {
                    jvc jvcVar = tvcVar.C1;
                    LinkedHashMap linkedHashMap = tvcVar.f;
                    jvc jvcVar2 = tvcVar.B1;
                    boolean z7 = false;
                    if (!tvcVar.b && ((utcVar = tvcVar.c.E) == null || !utcVar.a || tvcVar.q0 || tvcVar.r0)) {
                        if (!tvcVar.b1 && !tvcVar.t0 && tvcVar.B()) {
                            if (tvcVar.i1) {
                                tvcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                tvcVar.removeCallbacks(jvcVar2);
                                tvcVar.removeCallbacks(jvcVar);
                                tvcVar.h0 = null;
                                tvcVar.p0 = false;
                                tvcVar.j0 = false;
                                tvcVar.o0 = false;
                                tvcVar.n0 = false;
                                tvcVar.r0 = false;
                                tvcVar.q0 = false;
                                tvcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                tvcVar.s.mapPoints(fArr);
                                svc svcVar3 = tvcVar.i0;
                                if (svcVar3 == null || svcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (tvcVar.Q(svcVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(svcVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = tvcVar.M((((float) Math.cos(d)) * f4) + svcVar3.e.a + svcVar3.n.a, (f4 * ((float) Math.sin(d))) + svcVar3.f.a + svcVar3.o.a);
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
                                tvcVar.j0 = z4;
                                if (z4) {
                                    svcVar2 = tvcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    svc svcVar4 = null;
                                    while (it2.hasNext()) {
                                        svc svcVar5 = (svc) it2.next();
                                        if (svcVar5.H == 2 && Utilities.t(f5, f6, svcVar5.e.a, svcVar5.f.a) < tvcVar.Q(svcVar5) * 0.44f) {
                                            if (svcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (svcVar5.I <= svcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            svcVar4 = svcVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    svcVar2 = svcVar4;
                                }
                                tvcVar.h0 = svcVar2;
                                if (!tvcVar.j0 && svcVar2 != tvcVar.i0) {
                                    tvcVar.i0 = null;
                                    tvcVar.h0();
                                }
                                svc svcVar6 = tvcVar.h0;
                                if (svcVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                tvcVar.v0 = z5;
                                if (svcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            svc svcVar7 = (svc) it3.next();
                                            RectF b0 = tvcVar.b0(svcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (tvc.b(svcVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    tvcVar.s0 = z6;
                                                    tvcVar.h0 = svcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                svc svcVar8 = tvcVar.h0;
                                if (svcVar8 != null && ((b = svcVar8.H) == 0 || b == 2)) {
                                    tvcVar.y0 = x;
                                    tvcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    svc svcVar9 = tvcVar.h0;
                                    tvcVar.L0 = svcVar9.H;
                                    tvcVar.H0 = svcVar9.e.b;
                                    tvcVar.I0 = svcVar9.f.b;
                                    tvcVar.K0 = svcVar9.i.b;
                                    tvcVar.J0 = svcVar9.h.b;
                                    VelocityTracker velocityTracker = tvcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    tvcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (tvcVar.j0) {
                                        tvcVar.C0 = Float.NaN;
                                        tvcVar.F0 = Float.NaN;
                                        tvcVar.D0 = 0.0f;
                                        svc svcVar10 = tvcVar.h0;
                                        tvcVar.E0 = svcVar10.i.b;
                                        tvcVar.M0 = false;
                                        long j2 = tvcVar.O0 + 1;
                                        tvcVar.O0 = j2;
                                        svcVar10.I = j2;
                                        tvcVar.N(svcVar10, x, y);
                                    } else {
                                        if (tvcVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        tvcVar.postDelayed(jvcVar2, j);
                                    }
                                    if (tvcVar.v0) {
                                        boolean z8 = i2;
                                        tvcVar.q0 = z8;
                                        tvcVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        tvcVar.h0();
                                        z7 = z8;
                                    } else {
                                        tvcVar.r0 = i2;
                                        tvcVar.postDelayed(jvcVar, 170L);
                                    }
                                } else {
                                    tvcVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (tvcVar.q0 || tvcVar.r0) {
                                    VelocityTracker velocityTracker2 = tvcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(tvcVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == tvcVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (tvcVar.r0) {
                                            tvcVar.a();
                                        } else {
                                            tvcVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (tvcVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, tvcVar.y0, tvcVar.z0) > ViewConfiguration.get(tvcVar.getContext()).getScaledTouchSlop()) {
                                                if (tvcVar.s0 && tvcVar.h0.H == 0) {
                                                    tvcVar.r0 = false;
                                                    tvcVar.q0 = true;
                                                    tvcVar.removeCallbacks(jvcVar);
                                                    ((wd6) tvcVar.d.b).X();
                                                    tvcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    tvcVar.X(tvcVar.h0, x2, y2);
                                                    tvcVar.q(tvcVar.h0, x2, y2);
                                                    tvcVar.h0();
                                                } else {
                                                    z3 = false;
                                                    tvcVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    tvcVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (svcVar = tvcVar.h0) != null) {
                                                if (!tvcVar.o0 && !tvcVar.j0) {
                                                    if (Utilities.t(x2, y2, tvcVar.y0, tvcVar.z0) > ViewConfiguration.get(tvcVar.getContext()).getScaledTouchSlop()) {
                                                        tvcVar.removeCallbacks(jvcVar2);
                                                        if (!tvcVar.n0 && (tvcVar.v0 || tvcVar.h0.H == 0)) {
                                                            tvcVar.X(tvcVar.h0, x2, y2);
                                                        }
                                                        if (tvcVar.n0) {
                                                            tvcVar.q(tvcVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    tvcVar.N(svcVar, x2, y2);
                                                }
                                                tvcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = tvcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = tvcVar.P0.getXVelocity(tvcVar.w0);
                                                    f2 = tvcVar.P0.getYVelocity(tvcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                tvcVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = tvcVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                ktc ktcVar2 = otcVar.t0;
                if (ktcVar2 != null) {
                    ktcVar2.e(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (ktcVar = otcVar.t0) != null) {
                    snc sncVar = ktcVar.i;
                    va vaVar = ktcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(sncVar);
                        ktcVar.c.post(sncVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.g0) {
            case 1:
                return this.h0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.g0;
        u29 u29Var = this.h0;
        switch (b) {
            case 0:
                u29Var.b = 0;
                return;
            default:
                if (i == 1) {
                    u29Var.c = 0;
                } else {
                    u29Var.b = 0;
                }
                ktc ktcVar = ((otc) this.j0).t0;
                if (ktcVar != null) {
                    snc sncVar = ktcVar.i;
                    va vaVar = ktcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(sncVar);
                        ktcVar.c.post(sncVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        rd6 rd6Var;
        hcc p0;
        byte b = this.g0;
        e eVar = this.j0;
        switch (b) {
            case 0:
                yd6 yd6Var = (yd6) eVar;
                try {
                    if (view == yd6Var.R && (rd6Var = yd6Var.R0) != null && rd6Var.isAttachedToWindow()) {
                        l99 currentListView = yd6Var.R0.getCurrentListView();
                        int top = yd6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    gl.d3(new gb6(this, (byte) 2));
                    return;
                }
            default:
                otc otcVar = (otc) eVar;
                if (!this.i0 && i4 != 0 && (p0 = otcVar.p0()) != null) {
                    if (view == otcVar.a && otcVar.t0()) {
                        iArr[1] = a0(p0, i4) + iArr[1];
                        return;
                    } else if (view == p0 && i4 < 0) {
                        iArr[1] = a0(otcVar.a, i4) + iArr[1];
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
        switch (this.g0) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.g0) {
            case 0:
                if (((yd6) this.j0).R0 == null || i != 2) {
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
        switch (this.g0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                yd6 yd6Var = (yd6) this.j0;
                if (z) {
                    yd6Var.l0(this.i0);
                    this.i0 = false;
                    return;
                }
                yd6Var.M0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.g0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                otc otcVar = (otc) this.j0;
                if (otcVar.r != size) {
                    otcVar.r = size;
                    ctc ctcVar = otcVar.e;
                    if (ctcVar != null) {
                        ctcVar.requestLayout();
                    }
                    atc atcVar = otcVar.f;
                    if (atcVar != null) {
                        atcVar.requestLayout();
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
        ktc ktcVar;
        switch (this.g0) {
            case 1:
                otc otcVar = (otc) this.j0;
                if (view == otcVar.p0() && (ktcVar = otcVar.t0) != null) {
                    return ktcVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.g0) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.g0) {
            case 0:
                this.h0.b = i;
                return;
            default:
                u29 u29Var = this.h0;
                if (i2 == 1) {
                    u29Var.c = i;
                    return;
                } else {
                    u29Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd6.r(android.view.View, int, int, int[], int):void");
    }

    public wd6(otc otcVar, Context context) {
        super(context, null);
        this.j0 = otcVar;
        this.h0 = new u29((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
