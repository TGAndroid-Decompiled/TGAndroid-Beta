package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class z56 implements rn9 {
    public final byte a = 1;
    public final Object b;

    public z56(bn9 bn9Var, Context context) {
        this.b = bn9Var;
        kn4 kn4Var = new kn4(context, new um9(this));
        bn9Var.O1 = kn4Var;
        ((m35) kn4Var.a).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                e66 e66Var = (e66) this.b;
                rz3 rz3Var = e66Var.M;
                ((GestureDetector) e66Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = e66Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (e66Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(e66Var.x);
                    if (findPointerIndex >= 0) {
                        e66Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    co9 co9Var = e66Var.c;
                    if (co9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == e66Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            e66Var.x = motionEvent.getPointerId(i);
                                            e66Var.t(e66Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = e66Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                e66Var.t(e66Var.I, findPointerIndex, motionEvent);
                                e66Var.p(co9Var);
                                e66Var.L.removeCallbacks(rz3Var);
                                rz3Var.run();
                                e66Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        e66Var.q(null, 0);
                        e66Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z56.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((e66) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((bn9) obj).O0(true);
                return;
        }
    }

    public z56(e66 e66Var) {
        this.b = e66Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
