package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zsc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final etc e;

    public zsc(etc etcVar, Activity activity) {
        super(activity);
        this.e = etcVar;
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zsc.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        etc etcVar = this.e;
        psc pscVar = etcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            etcVar.E.b(false, false);
            etcVar.w.a();
            bm.r(pscVar);
            if (etcVar.p0 == 3) {
                bm.g3(pscVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yuc yucVar;
        pvc pvcVar;
        etc etcVar = this.e;
        psc pscVar = etcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            etcVar.E.b(false, false);
            etcVar.w.a();
            bm.r(pscVar);
            if (etcVar.p0 == 3) {
                bm.g3(pscVar, 10000L);
            }
        }
        if (!etcVar.h1 && !etcVar.a1 && !etcVar.g1 && motionEvent.getActionMasked() != 0) {
            etcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            etcVar.h1 = false;
            etcVar.a1 = false;
            etcVar.g1 = false;
        }
        if (etcVar.m0) {
            yucVar = etcVar.d0;
        } else {
            yucVar = etcVar.e0;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && etcVar.a1) {
                int i = -1;
                int i2 = -1;
                for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                    if (etcVar.d1 == motionEvent.getPointerId(i3)) {
                        i = i3;
                    }
                    if (etcVar.e1 == motionEvent.getPointerId(i3)) {
                        i2 = i3;
                    }
                }
                if (i != -1 && i2 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / etcVar.X0;
                    etcVar.f1 = hypot;
                    if (hypot > 1.005f && !etcVar.g1) {
                        etcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                        float x = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                        etcVar.b1 = x;
                        etcVar.V0 = x;
                        float y = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                        etcVar.c1 = y;
                        etcVar.W0 = y;
                        etcVar.f1 = 1.0f;
                        etcVar.Y0 = 0.0f;
                        etcVar.Z0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        etcVar.g1 = true;
                        etcVar.a1 = true;
                    }
                    float x2 = motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float x3 = etcVar.V0 - ((motionEvent.getX(i2) + x2) / 2.0f);
                    float y3 = etcVar.W0 - ((motionEvent.getY(i2) + y2) / 2.0f);
                    float f = etcVar.f1;
                    etcVar.Y0 = (-x3) / f;
                    etcVar.Z0 = (-y3) / f;
                    invalidate();
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    etcVar.e();
                }
            } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((etcVar.d1 == motionEvent.getPointerId(0) && etcVar.e1 == motionEvent.getPointerId(1)) || (etcVar.d1 == motionEvent.getPointerId(1) && etcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                etcVar.e();
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(yucVar.getX(), yucVar.getY(), yucVar.getX() + yucVar.getMeasuredWidth(), yucVar.getY() + yucVar.getMeasuredHeight());
                rectF.inset(((yucVar.getMeasuredHeight() * yucVar.U) - yucVar.getMeasuredHeight()) / 2.0f, ((yucVar.getMeasuredWidth() * yucVar.U) - yucVar.getMeasuredWidth()) / 2.0f);
                boolean z = xe5.q5;
                float f2 = rectF.top;
                if (!z) {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, yucVar.getMeasuredHeight() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f2, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, yucVar.getMeasuredWidth() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                etcVar.h1 = contains;
                if (!contains) {
                    etcVar.e();
                }
            }
            if (etcVar.h1 && !etcVar.a1 && motionEvent.getPointerCount() == 2) {
                etcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x4 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                etcVar.b1 = x4;
                etcVar.V0 = x4;
                float y4 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                etcVar.c1 = y4;
                etcVar.W0 = y4;
                etcVar.f1 = 1.0f;
                etcVar.d1 = motionEvent.getPointerId(0);
                etcVar.e1 = motionEvent.getPointerId(1);
                etcVar.a1 = true;
            }
        }
        etcVar.s.invalidate();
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
                float f4 = etcVar.t0;
                if (f3 < f4 * f4 && currentTimeMillis - this.d < 300 && currentTimeMillis - etcVar.K0 > 300) {
                    etcVar.K0 = System.currentTimeMillis();
                    if (etcVar.C0) {
                        etcVar.c(false);
                    } else if (etcVar.z0) {
                        etcVar.r(!etcVar.x0);
                        etcVar.q0 = etcVar.p0;
                        if (!etcVar.x0 && (pvcVar = etcVar.N0) != null && pvcVar.W) {
                            pvcVar.f(true);
                        }
                        etcVar.y();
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
        if (!etcVar.h1 && !this.c) {
            return false;
        }
        return true;
    }
}
