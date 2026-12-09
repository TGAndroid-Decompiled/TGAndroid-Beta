package defpackage;

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class x32 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final int b;
    public final ViewGroup c;

    public x32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                t73 t73Var = (t73) this.c;
                q73 q73Var = t73Var.r;
                if (t73Var.n) {
                    t73Var.removeCallbacks(q73Var);
                }
                t73Var.n = true;
                t73Var.postDelayed(q73Var, 200L);
                t73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vw0 vw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                z32 z32Var = (z32) viewGroup;
                if (z32Var.d || !z32Var.N) {
                    return false;
                }
                if (z32Var.K && !z32Var.M) {
                    return false;
                }
                if (z32Var.O && !z32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = bm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = (float) (motionEvent2.getEventTime() - motionEvent.getEventTime());
                if (f2 >= bm.M(650.0f) && ((sqrt > bm.M(200.0f) || eventTime > 250.0f) && ((vw0Var = z32Var.y) == null || vw0Var.getScrollY() == 0))) {
                    z32Var.x = true;
                    float f5 = z32Var.r;
                    int i = z32Var.I;
                    if (f5 < i && !z32Var.K) {
                        z32Var.d(0.0f);
                    } else if (z32Var.K && z32Var.M && (z32Var.R == (-z32Var.f) + z32Var.e || (f5 <= (-i) && f2 < bm.M(1200.0f)))) {
                        z32Var.d((-z32Var.f) + z32Var.e);
                    } else {
                        y32 y32Var = z32Var.G;
                        if (y32Var != null) {
                            y32Var.e(false);
                        }
                    }
                } else if (f2 > -700.0f) {
                    return false;
                } else {
                    float f6 = z32Var.r;
                    float f7 = (-z32Var.f) + z32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    z32Var.x = true;
                    z32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                hr8 hr8Var = (hr8) viewGroup;
                if (!hr8Var.f && !hr8Var.h && f >= 600.0f) {
                    hr8Var.e = false;
                    hr8Var.h = false;
                    hr8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r17, android.view.MotionEvent r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x32.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }
}
