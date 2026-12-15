package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class vuc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final avc e;

    public vuc(avc avcVar, Activity activity) {
        super(activity);
        this.e = avcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vuc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        avc avcVar = this.e;
        luc lucVar = avcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            avcVar.E.b(false, false);
            avcVar.w.a();
            bm.r(lucVar);
            if (avcVar.p0 == 3) {
                bm.g3(lucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vwc vwcVar;
        mxc mxcVar;
        avc avcVar = this.e;
        luc lucVar = avcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            avcVar.E.b(false, false);
            avcVar.w.a();
            bm.r(lucVar);
            if (avcVar.p0 == 3) {
                bm.g3(lucVar, 10000L);
            }
        }
        if (!avcVar.h1 && !avcVar.a1 && !avcVar.g1 && motionEvent.getActionMasked() != 0) {
            avcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            avcVar.h1 = false;
            avcVar.a1 = false;
            avcVar.g1 = false;
        }
        if (avcVar.m0) {
            vwcVar = avcVar.d0;
        } else {
            vwcVar = avcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && avcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (avcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (avcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / avcVar.X0;
                    avcVar.f1 = hypot;
                    if (hypot > 1.005f && !avcVar.g1) {
                        avcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        avcVar.b1 = x;
                        avcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        avcVar.c1 = y;
                        avcVar.W0 = y;
                        avcVar.f1 = 1.0f;
                        avcVar.Y0 = 0.0f;
                        avcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        avcVar.g1 = true;
                        avcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = avcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = avcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = avcVar.f1;
                    avcVar.Y0 = (-x3) / f;
                    avcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    avcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((avcVar.d1 == motionEvent.getPointerId(0) && avcVar.e1 == motionEvent.getPointerId(1)) || (avcVar.d1 == motionEvent.getPointerId(1) && avcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                avcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(vwcVar.getX(), vwcVar.getY(), vwcVar.getX() + vwcVar.getMeasuredWidth(), vwcVar.getY() + vwcVar.getMeasuredHeight());
                rectF.inset(((vwcVar.getMeasuredHeight() * vwcVar.U) - vwcVar.getMeasuredHeight()) / 2.0f, ((vwcVar.getMeasuredWidth() * vwcVar.U) - vwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = xf5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, vwcVar.getMeasuredHeight() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, vwcVar.getMeasuredWidth() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                avcVar.h1 = contains;
                if (!contains) {
                    avcVar.e();
                }
            }
            if (avcVar.h1 && !avcVar.a1 && motionEvent.getPointerCount() == 2) {
                avcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                avcVar.b1 = x4;
                avcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                avcVar.c1 = y4;
                avcVar.W0 = y4;
                avcVar.f1 = 1.0f;
                avcVar.d1 = motionEvent.getPointerId(0);
                avcVar.e1 = motionEvent.getPointerId(1);
                avcVar.a1 = true;
            }
        }
        avcVar.s.invalidate();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    this.c = false;
                }
            } else if (this.c) {
                float x5 = motionEvent.getX() - this.a;
                float y5 = motionEvent.getY() - this.b;
                long currentTimeMillis = System.currentTimeMillis();
                float f3 = (y5 * y5) + (x5 * x5);
                float f4 = avcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - avcVar.K0 > 300) {
                    avcVar.K0 = System.currentTimeMillis();
                    if (avcVar.C0) {
                        avcVar.c(false);
                    } else if (avcVar.z0) {
                        avcVar.r(!avcVar.x0);
                        avcVar.q0 = avcVar.p0;
                        if (!avcVar.x0 && (mxcVar = avcVar.N0) != null && mxcVar.W) {
                            mxcVar.f(true);
                        }
                        avcVar.y();
                    }
                }
                this.c = false;
            }
        } else {
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            this.c = true;
            this.d = System.currentTimeMillis();
        }
        if (!avcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
