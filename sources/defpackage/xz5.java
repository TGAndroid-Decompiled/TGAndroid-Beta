package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class xz5 implements xf9 {
    public final byte a = 0;
    public final Object b;

    public xz5(hf9 hf9Var, Context context) {
        this.b = hf9Var;
        so4 so4Var = new so4(context, new af9(this));
        hf9Var.L1 = so4Var;
        ((uy4) so4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                c06 c06Var = (c06) this.b;
                qw3 qw3Var = c06Var.J;
                ((GestureDetector) c06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = c06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (c06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(c06Var.x);
                    if (findPointerIndex >= 0) {
                        c06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ig9 ig9Var = c06Var.c;
                    if (ig9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == c06Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            c06Var.x = motionEvent.getPointerId(i);
                                            c06Var.t(c06Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = c06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                c06Var.t(c06Var.F, findPointerIndex, motionEvent);
                                c06Var.p(ig9Var);
                                c06Var.I.removeCallbacks(qw3Var);
                                qw3Var.run();
                                c06Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        c06Var.q(null, 0);
                        c06Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((c06) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((hf9) obj).N0(true);
                return;
        }
    }

    public xz5(c06 c06Var) {
        this.b = c06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
