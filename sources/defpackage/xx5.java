package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class xx5 implements gc9 {
    public final byte a = 0;
    public final Object b;

    public xx5(rb9 rb9Var, Context context) {
        this.b = rb9Var;
        b93 b93Var = new b93(context, new kb9(this));
        rb9Var.O1 = b93Var;
        ((vx4) b93Var.a).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                cy5 cy5Var = (cy5) this.b;
                bt3 bt3Var = cy5Var.M;
                ((GestureDetector) cy5Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = cy5Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (cy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(cy5Var.x);
                    if (findPointerIndex >= 0) {
                        cy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    rc9 rc9Var = cy5Var.c;
                    if (rc9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == cy5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            cy5Var.x = motionEvent.getPointerId(i);
                                            cy5Var.t(cy5Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = cy5Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                cy5Var.t(cy5Var.I, findPointerIndex, motionEvent);
                                cy5Var.p(rc9Var);
                                cy5Var.L.removeCallbacks(bt3Var);
                                bt3Var.run();
                                cy5Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        cy5Var.q(null, 0);
                        cy5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((cy5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((rb9) obj).P0(true);
                return;
        }
    }

    public xx5(cy5 cy5Var) {
        this.b = cy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
