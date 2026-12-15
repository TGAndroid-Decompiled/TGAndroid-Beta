package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class w06 implements wg9 {
    public final byte a = 0;
    public final Object b;

    public w06(gg9 gg9Var, Context context) {
        this.b = gg9Var;
        yl4 yl4Var = new yl4(context, new zf9(this));
        gg9Var.L1 = yl4Var;
        ((lz4) yl4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                b16 b16Var = (b16) this.b;
                ex3 ex3Var = b16Var.J;
                ((GestureDetector) b16Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = b16Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (b16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(b16Var.x);
                    if (findPointerIndex >= 0) {
                        b16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    hh9 hh9Var = b16Var.c;
                    if (hh9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == b16Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            b16Var.x = motionEvent.getPointerId(i);
                                            b16Var.t(b16Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = b16Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                b16Var.t(b16Var.F, findPointerIndex, motionEvent);
                                b16Var.p(hh9Var);
                                b16Var.I.removeCallbacks(ex3Var);
                                ex3Var.run();
                                b16Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        b16Var.q(null, 0);
                        b16Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w06.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((b16) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((gg9) obj).O0(true);
                return;
        }
    }

    public w06(b16 b16Var) {
        this.b = b16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
