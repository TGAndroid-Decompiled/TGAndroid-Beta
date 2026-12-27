package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class z66 implements ep9 {
    public final byte a = 0;
    public final Object b;

    public z66(oo9 oo9Var, Context context) {
        this.b = oo9Var;
        bl3 bl3Var = new bl3(context, new ho9(this));
        oo9Var.O1 = bl3Var;
        ((l45) bl3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                e76 e76Var = (e76) this.b;
                u04 u04Var = e76Var.M;
                ((GestureDetector) e76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = e76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (e76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(e76Var.x);
                    if (findPointerIndex >= 0) {
                        e76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    pp9 pp9Var = e76Var.c;
                    if (pp9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == e76Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            e76Var.x = motionEvent.getPointerId(i);
                                            e76Var.t(e76Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = e76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                e76Var.t(e76Var.I, findPointerIndex, motionEvent);
                                e76Var.p(pp9Var);
                                e76Var.L.removeCallbacks(u04Var);
                                u04Var.run();
                                e76Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        e76Var.q(null, 0);
                        e76Var.x = -1;
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean b(androidx.recyclerview.widget.RecyclerView r22, android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z66.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((e76) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((oo9) obj).P0(true);
                return;
        }
    }

    public z66(e76 e76Var) {
        this.b = e76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
