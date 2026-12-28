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
public final class ynf extends zua implements xr7 {
    public final b99 a0;
    public boolean b0;
    public g16 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final cof g0;

    public ynf(cof cofVar, Context context) {
        super(context, null);
        this.g0 = cofVar;
        this.a0 = new b99((byte) 3);
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        xnf xnfVar = this.g0.B0;
        if (xnfVar != null) {
            xnfVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(t4f t4fVar, int i) {
        int[] iArr = {0};
        hsa hsaVar = new hsa(iArr, (byte) 23);
        this.b0 = true;
        t4fVar.l(hsaVar);
        try {
            t4fVar.scrollBy(0, i);
            t4fVar.w0(hsaVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            t4fVar.w0(hsaVar);
            this.b0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xnf xnfVar;
        iof iofVar;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        gqf gqfVar;
        int i;
        boolean z4;
        int i2;
        gqf gqfVar2;
        gqf gqfVar3;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = null;
            this.e0 = motionEvent.getRawX();
            this.f0 = motionEvent.getRawY();
        }
        boolean z7 = false;
        int i3 = 1;
        if (this.c0 == null) {
            cof cofVar = this.g0;
            if (cofVar.s0 != null && !cofVar.closeOpenMenuOverlay(false)) {
                hqf hqfVar = cofVar.s0;
                LinkedHashMap linkedHashMap = hqfVar.f;
                wpf wpfVar = hqfVar.F1;
                wpf wpfVar2 = hqfVar.E1;
                if (!hqfVar.b && ((iofVar = hqfVar.c.H) == null || !iofVar.a || hqfVar.t0 || hqfVar.u0)) {
                    if (!hqfVar.e1 && !hqfVar.w0 && hqfVar.B()) {
                        if (hqfVar.l1) {
                            hqfVar.h0();
                        }
                        int actionMasked2 = motionEvent.getActionMasked();
                        if (actionMasked2 == 0) {
                            hqfVar.removeCallbacks(wpfVar2);
                            hqfVar.removeCallbacks(wpfVar);
                            hqfVar.k0 = null;
                            hqfVar.s0 = false;
                            hqfVar.m0 = false;
                            hqfVar.r0 = false;
                            hqfVar.q0 = false;
                            hqfVar.u0 = false;
                            hqfVar.t0 = false;
                            hqfVar.z0 = motionEvent.getPointerId(0);
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float[] fArr = {x, y};
                            hqfVar.s.mapPoints(fArr);
                            gqf gqfVar4 = hqfVar.l0;
                            if (gqfVar4 == null || gqfVar4.H != 2) {
                                i = 1;
                            } else {
                                float Q = (hqfVar.Q(gqfVar4) * 0.5f) + nm.M(9.0f);
                                float f3 = x;
                                double radians = Math.toRadians(gqfVar4.i.a);
                                int i4 = -1;
                                while (true) {
                                    i = i3;
                                    if (i4 <= i3) {
                                        float f4 = i4 * Q;
                                        double d = radians;
                                        float f5 = Q;
                                        float[] M = hqfVar.M((((float) Math.cos(d)) * f4) + gqfVar4.e.a + gqfVar4.n.a, (f4 * ((float) Math.sin(d))) + gqfVar4.f.a + gqfVar4.o.a);
                                        x = f3;
                                        if (Utilities.u(x, y, M[0], M[i]) < nm.M(22.0f)) {
                                            z4 = i;
                                            i2 = i;
                                            break;
                                        }
                                        i4 += 2;
                                        f3 = x;
                                        Q = f5;
                                        i3 = i;
                                        radians = d;
                                    } else {
                                        x = f3;
                                        break;
                                    }
                                }
                            }
                            z4 = false;
                            i2 = i;
                            hqfVar.m0 = z4;
                            if (z4) {
                                gqfVar2 = hqfVar.l0;
                            } else {
                                float f6 = fArr[0];
                                float f7 = fArr[i2];
                                gqf gqfVar5 = null;
                                for (gqf gqfVar6 : linkedHashMap.values()) {
                                    if (gqfVar6.H == 2 && Utilities.u(f6, f7, gqfVar6.e.a, gqfVar6.f.a) < hqfVar.Q(gqfVar6) * 0.44f) {
                                        if (gqfVar5 != null) {
                                            gqfVar3 = gqfVar6;
                                            if (gqfVar6.I > gqfVar5.I) {
                                            }
                                        } else {
                                            gqfVar3 = gqfVar6;
                                        }
                                        gqfVar5 = gqfVar3;
                                    }
                                }
                                gqfVar2 = gqfVar5;
                            }
                            hqfVar.k0 = gqfVar2;
                            if (!hqfVar.m0 && gqfVar2 != hqfVar.l0) {
                                hqfVar.l0 = null;
                                hqfVar.h0();
                            }
                            gqf gqfVar7 = hqfVar.k0;
                            if (gqfVar7 != null) {
                                z5 = i2;
                            } else {
                                z5 = false;
                            }
                            hqfVar.y0 = z5;
                            if (gqfVar7 == null) {
                                Iterator it = linkedHashMap.values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    gqf gqfVar8 = (gqf) it.next();
                                    RectF b0 = hqfVar.b0(gqfVar8);
                                    if (b0 != null && b0.contains(x, y)) {
                                        if (hqf.b(gqfVar8)) {
                                            if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                z6 = i2;
                                            } else {
                                                z6 = false;
                                            }
                                            hqfVar.v0 = z6;
                                            hqfVar.k0 = gqfVar8;
                                        }
                                    }
                                }
                            }
                            gqf gqfVar9 = hqfVar.k0;
                            if (gqfVar9 != null && ((b = gqfVar9.H) == 0 || b == 2)) {
                                hqfVar.B0 = x;
                                hqfVar.C0 = y;
                                SystemClock.uptimeMillis();
                                gqf gqfVar10 = hqfVar.k0;
                                hqfVar.O0 = gqfVar10.H;
                                hqfVar.K0 = gqfVar10.e.b;
                                hqfVar.L0 = gqfVar10.f.b;
                                hqfVar.N0 = gqfVar10.i.b;
                                hqfVar.M0 = gqfVar10.h.b;
                                VelocityTracker velocityTracker = hqfVar.S0;
                                if (velocityTracker != null) {
                                    velocityTracker.recycle();
                                }
                                VelocityTracker obtain = VelocityTracker.obtain();
                                hqfVar.S0 = obtain;
                                obtain.addMovement(motionEvent);
                                if (hqfVar.m0) {
                                    hqfVar.F0 = Float.NaN;
                                    hqfVar.I0 = Float.NaN;
                                    hqfVar.G0 = 0.0f;
                                    gqf gqfVar11 = hqfVar.k0;
                                    hqfVar.H0 = gqfVar11.i.b;
                                    hqfVar.P0 = false;
                                    long j2 = hqfVar.R0 + 1;
                                    hqfVar.R0 = j2;
                                    gqfVar11.I = j2;
                                    hqfVar.N(gqfVar11, x, y);
                                } else {
                                    if (hqfVar.y0) {
                                        j = 450;
                                    } else {
                                        j = 500;
                                    }
                                    hqfVar.postDelayed(wpfVar2, j);
                                }
                                if (hqfVar.y0) {
                                    boolean z8 = i2;
                                    hqfVar.t0 = z8;
                                    hqfVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                    hqfVar.h0();
                                    z7 = z8;
                                } else {
                                    hqfVar.u0 = i2;
                                    hqfVar.postDelayed(wpfVar, 170L);
                                }
                            } else {
                                hqfVar.k0 = null;
                            }
                            z7 = false;
                        } else {
                            if (hqfVar.t0 || hqfVar.u0) {
                                VelocityTracker velocityTracker2 = hqfVar.S0;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                int findPointerIndex = motionEvent.findPointerIndex(hqfVar.z0);
                                if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == hqfVar.z0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (findPointerIndex < 0) {
                                    if (hqfVar.u0) {
                                        hqfVar.a();
                                    } else {
                                        hqfVar.x(0.0f, 0.0f, true);
                                    }
                                } else {
                                    float x2 = motionEvent.getX(findPointerIndex);
                                    float y2 = motionEvent.getY(findPointerIndex);
                                    if (hqfVar.u0) {
                                        if (actionMasked2 == 2 && Utilities.u(x2, y2, hqfVar.B0, hqfVar.C0) > ViewConfiguration.get(hqfVar.getContext()).getScaledTouchSlop()) {
                                            if (hqfVar.v0 && hqfVar.k0.H == 0) {
                                                hqfVar.u0 = false;
                                                hqfVar.t0 = true;
                                                hqfVar.removeCallbacks(wpfVar);
                                                ((ynf) hqfVar.d.b).Q();
                                                hqfVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                hqfVar.X(hqfVar.k0, x2, y2);
                                                hqfVar.q(hqfVar.k0, x2, y2);
                                                hqfVar.h0();
                                            } else {
                                                hqfVar.a();
                                            }
                                        } else if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            hqfVar.a();
                                        }
                                    } else {
                                        if (actionMasked2 == 2 && (gqfVar = hqfVar.k0) != null) {
                                            if (!hqfVar.r0 && !hqfVar.m0) {
                                                if (Utilities.u(x2, y2, hqfVar.B0, hqfVar.C0) > ViewConfiguration.get(hqfVar.getContext()).getScaledTouchSlop()) {
                                                    hqfVar.removeCallbacks(wpfVar2);
                                                    if (!hqfVar.q0 && (hqfVar.y0 || hqfVar.k0.H == 0)) {
                                                        hqfVar.X(hqfVar.k0, x2, y2);
                                                    }
                                                    if (hqfVar.q0) {
                                                        hqfVar.q(hqfVar.k0, x2, y2);
                                                    }
                                                }
                                            } else {
                                                hqfVar.N(gqfVar, x2, y2);
                                            }
                                            hqfVar.h0();
                                        }
                                        if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            VelocityTracker velocityTracker3 = hqfVar.S0;
                                            if (velocityTracker3 != null) {
                                                velocityTracker3.computeCurrentVelocity(1000);
                                                f2 = hqfVar.S0.getXVelocity(hqfVar.z0);
                                                f = hqfVar.S0.getYVelocity(hqfVar.z0);
                                            } else {
                                                f = 0.0f;
                                                f2 = 0.0f;
                                            }
                                            if (actionMasked2 == 3) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            hqfVar.x(f2, f, z3);
                                        }
                                    }
                                }
                                z7 = true;
                            }
                            z7 = false;
                        }
                    } else {
                        z7 = hqfVar.t0;
                    }
                }
                if (z7) {
                    return true;
                }
            }
            xnf xnfVar2 = cofVar.B0;
            if (xnfVar2 != null) {
                xnfVar2.f(motionEvent);
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1 && (xnfVar = cofVar.B0) != null) {
                ehf ehfVar = xnfVar.i;
                xa xaVar = xnfVar.c;
                if (xaVar != null) {
                    xaVar.removeCallbacks(ehfVar);
                    xnfVar.c.post(ehfVar);
                }
            }
            return dispatchTouchEvent;
        }
        boolean z9 = this.d0;
        if (Math.hypot(motionEvent.getRawX() - this.e0, motionEvent.getRawY() - this.f0) > nm.e) {
            z = true;
        } else {
            z = false;
        }
        boolean z10 = z9 | z;
        this.d0 = z10;
        if (z10) {
            g16 g16Var = this.c0;
            g16Var.getClass();
            int actionMasked3 = motionEvent.getActionMasked();
            if (g16Var.G() && actionMasked3 != 3) {
                if (actionMasked3 == 2) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked3 == 1) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view = g16Var.L0;
                    if (view != null) {
                        g16Var.L0 = null;
                        view.setPressed(false);
                        view.performClick();
                    }
                }
            } else {
                View view2 = g16Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    g16Var.L0 = null;
                }
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.c0 = null;
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override
    public final void k(int i, View view) {
        b99 b99Var = this.a0;
        if (i == 1) {
            b99Var.c = 0;
        } else {
            b99Var.b = 0;
        }
        xnf xnfVar = this.g0.B0;
        if (xnfVar != null) {
            ehf ehfVar = xnfVar.i;
            xa xaVar = xnfVar.c;
            if (xaVar != null) {
                xaVar.removeCallbacks(ehfVar);
                xnfVar.c.post(ehfVar);
            }
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        cof cofVar;
        t4f z0;
        if (!this.b0 && i4 != 0 && (z0 = (cofVar = this.g0).z0()) != null) {
            if (view == cofVar.a && cofVar.D0()) {
                iArr[1] = S(z0, i4) + iArr[1];
            } else if (view == z0 && i4 < 0) {
                iArr[1] = S(cofVar.a, i4) + iArr[1];
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        cof cofVar = this.g0;
        if (cofVar.r != size) {
            cofVar.r = size;
            pnf pnfVar = cofVar.e;
            if (pnfVar != null) {
                pnfVar.requestLayout();
            }
            nnf nnfVar = cofVar.f;
            if (nnfVar != null) {
                nnfVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        xnf xnfVar;
        cof cofVar = this.g0;
        if (view == cofVar.z0() && (xnfVar = cofVar.B0) != null) {
            return xnfVar.a((int) f, (int) f2);
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        b99 b99Var = this.a0;
        if (i2 == 1) {
            b99Var.c = i;
        } else {
            b99Var.b = i;
        }
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        cof cofVar;
        t4f z0;
        xnf xnfVar;
        if (!this.b0 && (z0 = (cofVar = this.g0).z0()) != null) {
            if (i2 != 0 && i3 == 0 && ((view == cofVar.a || view == z0) && (xnfVar = cofVar.B0) != null && xnfVar.f)) {
                xnfVar.d = true;
            }
            if (view == cofVar.a && i2 < 0 && cofVar.D0()) {
                iArr[1] = S(z0, i2) + iArr[1];
            } else if (view == z0 && i2 > 0) {
                iArr[1] = S(cofVar.a, i2) + iArr[1];
            }
        }
    }
}
