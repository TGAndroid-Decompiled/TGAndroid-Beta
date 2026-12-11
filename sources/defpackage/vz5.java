package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class vz5 implements of9 {
    public final byte a = 0;
    public final Object b;

    public vz5(ye9 ye9Var, Context context) {
        this.b = ye9Var;
        fj4 fj4Var = new fj4(context, new re9(this));
        ye9Var.L1 = fj4Var;
        ((sy4) fj4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                a06 a06Var = (a06) this.b;
                ow3 ow3Var = a06Var.J;
                ((GestureDetector) a06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = a06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (a06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(a06Var.x);
                    if (findPointerIndex >= 0) {
                        a06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    zf9 zf9Var = a06Var.c;
                    if (zf9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == a06Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            a06Var.x = motionEvent.getPointerId(i);
                                            a06Var.t(a06Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = a06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                a06Var.t(a06Var.F, findPointerIndex, motionEvent);
                                a06Var.p(zf9Var);
                                a06Var.I.removeCallbacks(ow3Var);
                                ow3Var.run();
                                a06Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        a06Var.q(null, 0);
                        a06Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((a06) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ye9) obj).N0(true);
                return;
        }
    }

    public vz5(a06 a06Var) {
        this.b = a06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
