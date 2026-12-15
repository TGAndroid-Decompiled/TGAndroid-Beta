package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class x34 extends v3a {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final p54 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    public x34(p54 p54Var, Context context, ayb aybVar) {
        super(aybVar, context, p54Var.j2);
        this.E0 = p54Var;
        this.y0 = true;
        this.v0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s != null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0) {
            p54 p54Var = this.E0;
            if (p54Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((mnc) p54Var.P0).d();
                if (this.w0) {
                    p54Var.h.i();
                    this.w0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        p54 p54Var = this.E0;
        ex3 ex3Var = p54Var.g2;
        e34 e34Var = p54Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            p54Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && p54Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                bm.r(ex3Var);
                p54Var.Y1 = true;
                p54Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((mnc) p54Var.P0).d();
                if (this.w0) {
                    e34Var.i();
                    this.w0 = false;
                }
            }
        }
        if (p54Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            bm.g3(ex3Var, 1500L);
        }
        if (this.B0) {
            VelocityTracker velocityTracker = this.D0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.D0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                w34 w34Var = p54Var.P0;
                int round = Math.round(motionEvent.getRawY() - this.A0);
                mnc mncVar = (mnc) w34Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) mncVar.c;
                if (mncVar.a()) {
                    Point point = bm.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.n3;
                    } else {
                        i = chatActivityEnterView.m3;
                    }
                    int max = Math.max(Math.min(round + mncVar.b, 0), -(chatActivityEnterView.s4 - i));
                    if (chatActivityEnterView.F7 == null) {
                        float f2 = max;
                        chatActivityEnterView.V0.setTranslationY(f2);
                        chatActivityEnterView.setTranslationY(f2);
                    }
                    chatActivityEnterView.r4 = max / (-(chatActivityEnterView.s4 - i));
                    chatActivityEnterView.b2.invalidate();
                }
            } else {
                this.D0.computeCurrentVelocity(1000);
                float yVelocity = this.D0.getYVelocity();
                this.D0.recycle();
                this.D0 = null;
                int action = motionEvent.getAction();
                w34 w34Var2 = p54Var.P0;
                if (action == 1) {
                    mnc mncVar2 = (mnc) w34Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) mncVar2.c;
                    if (mncVar2.a()) {
                        chatActivityEnterView2.t4 = false;
                        if ((!mncVar2.a || yVelocity < bm.M(200.0f)) && (mncVar2.a || yVelocity > bm.M(-200.0f))) {
                            boolean z = mncVar2.a;
                            float f3 = chatActivityEnterView2.r4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.Z1(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.Z1(!mncVar2.a, true, true, true);
                    }
                } else {
                    mnc mncVar3 = (mnc) w34Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) mncVar3.c;
                    if (chatActivityEnterView3.m4) {
                        chatActivityEnterView3.t4 = false;
                        chatActivityEnterView3.Z1(mncVar3.a, true, false, true);
                    }
                }
                this.y0 = true;
                this.C0 = false;
                this.B0 = false;
            }
            cancelLongPress();
            return true;
        }
        float translationX = getTranslationX();
        if (getScrollX() == 0 && translationX == 0.0f) {
            if (!this.w0 && this.x0 - motionEvent.getX() < 0.0f) {
                if (!e34Var.N) {
                    e34Var.f0 = true;
                    e34Var.setScrollState(1);
                    e34Var.S = 0.0f;
                    e34Var.U = 0.0f;
                    VelocityTracker velocityTracker2 = e34Var.a0;
                    if (velocityTracker2 == null) {
                        e34Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    e34Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            } else if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && e34Var.f0) {
                e34Var.i();
                this.w0 = false;
            }
        }
        if (this.w0) {
            motionEvent.getX();
        }
        this.x0 = motionEvent.getX();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.y0 = true;
            this.C0 = false;
            this.B0 = false;
            if (this.w0) {
                e34Var.i();
                this.w0 = false;
            }
        }
        if (!this.w0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
