package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zmc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final enc e;

    public zmc(enc encVar, Activity activity) {
        super(activity);
        this.e = encVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zmc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        enc encVar = this.e;
        pmc pmcVar = encVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            encVar.E.b(false, false);
            encVar.w.a();
            gl.r(pmcVar);
            if (encVar.p0 == 3) {
                gl.e3(pmcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        apc apcVar;
        qpc qpcVar;
        enc encVar = this.e;
        pmc pmcVar = encVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            encVar.E.b(false, false);
            encVar.w.a();
            gl.r(pmcVar);
            if (encVar.p0 == 3) {
                gl.e3(pmcVar, 10000L);
            }
        }
        if (!encVar.h1 && !encVar.a1 && !encVar.g1 && motionEvent.getActionMasked() != 0) {
            encVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            encVar.h1 = false;
            encVar.a1 = false;
            encVar.g1 = false;
        }
        if (encVar.m0) {
            apcVar = encVar.d0;
        } else {
            apcVar = encVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && encVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (encVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (encVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / encVar.X0;
                    encVar.f1 = hypot;
                    if (hypot > 1.005f && !encVar.g1) {
                        encVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        encVar.b1 = x;
                        encVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        encVar.c1 = y;
                        encVar.W0 = y;
                        encVar.f1 = 1.0f;
                        encVar.Y0 = 0.0f;
                        encVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        encVar.g1 = true;
                        encVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = encVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = encVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = encVar.f1;
                    encVar.Y0 = (-x3) / f;
                    encVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    encVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((encVar.d1 == motionEvent.getPointerId(0) && encVar.e1 == motionEvent.getPointerId(1)) || (encVar.d1 == motionEvent.getPointerId(1) && encVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                encVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(apcVar.getX(), apcVar.getY(), apcVar.getX() + apcVar.getMeasuredWidth(), apcVar.getY() + apcVar.getMeasuredHeight());
                rectF.inset(((apcVar.getMeasuredHeight() * apcVar.U) - apcVar.getMeasuredHeight()) / 2.0f, ((apcVar.getMeasuredWidth() * apcVar.U) - apcVar.getMeasuredWidth()) / 2.0f);
                boolean z = ha5.u5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, apcVar.getMeasuredHeight() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, apcVar.getMeasuredWidth() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                encVar.h1 = contains;
                if (!contains) {
                    encVar.e();
                }
            }
            if (encVar.h1 && !encVar.a1 && motionEvent.getPointerCount() == 2) {
                encVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                encVar.b1 = x4;
                encVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                encVar.c1 = y4;
                encVar.W0 = y4;
                encVar.f1 = 1.0f;
                encVar.d1 = motionEvent.getPointerId(0);
                encVar.e1 = motionEvent.getPointerId(1);
                encVar.a1 = true;
            }
        }
        encVar.s.invalidate();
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
                float f4 = encVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - encVar.K0 > 300) {
                    encVar.K0 = System.currentTimeMillis();
                    if (encVar.C0) {
                        encVar.c(false);
                    } else if (encVar.z0) {
                        encVar.r(!encVar.x0);
                        encVar.q0 = encVar.p0;
                        if (!encVar.x0 && (qpcVar = encVar.N0) != null && qpcVar.W) {
                            qpcVar.f(true);
                        }
                        encVar.y();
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
        if (!encVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
