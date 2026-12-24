package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class y74 extends bda {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final p94 H0;
    public final int y0;
    public boolean z0;

    public y74(p94 p94Var, Context context, h8c h8cVar) {
        super(h8cVar, context, p94Var.l2);
        this.H0 = p94Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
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
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0) {
            p94 p94Var = this.H0;
            if (p94Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((xyc) p94Var.S0).d();
                if (this.z0) {
                    p94Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        p94 p94Var = this.H0;
        z04 z04Var = p94Var.i2;
        f74 f74Var = p94Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            p94Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && p94Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                cn.r(z04Var);
                p94Var.b2 = true;
                p94Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((xyc) p94Var.S0).d();
                if (this.z0) {
                    f74Var.i();
                    this.z0 = false;
                }
            }
        }
        if (p94Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            cn.h3(z04Var, 1500L);
        }
        if (this.E0) {
            VelocityTracker velocityTracker = this.G0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.G0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                x74 x74Var = p94Var.S0;
                int round = Math.round(motionEvent.getRawY() - this.D0);
                xyc xycVar = (xyc) x74Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) xycVar.c;
                if (xycVar.a()) {
                    Point point = cn.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.q3;
                    } else {
                        i = chatActivityEnterView.p3;
                    }
                    int max = Math.max(Math.min(round + xycVar.b, 0), -(chatActivityEnterView.v4 - i));
                    if (chatActivityEnterView.d9 == null) {
                        float f2 = max;
                        chatActivityEnterView.Y0.setTranslationY(f2);
                        chatActivityEnterView.setTranslationY(f2);
                    }
                    chatActivityEnterView.u4 = max / (-(chatActivityEnterView.v4 - i));
                    chatActivityEnterView.e2.invalidate();
                }
            } else {
                this.G0.computeCurrentVelocity(1000);
                float yVelocity = this.G0.getYVelocity();
                this.G0.recycle();
                this.G0 = null;
                int action = motionEvent.getAction();
                x74 x74Var2 = p94Var.S0;
                if (action == 1) {
                    xyc xycVar2 = (xyc) x74Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) xycVar2.c;
                    if (xycVar2.a()) {
                        chatActivityEnterView2.w4 = false;
                        if ((!xycVar2.a || yVelocity < cn.M(200.0f)) && (xycVar2.a || yVelocity > cn.M(-200.0f))) {
                            boolean z = xycVar2.a;
                            float f3 = chatActivityEnterView2.u4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.g2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.g2(!xycVar2.a, true, true, true);
                    }
                } else {
                    xyc xycVar3 = (xyc) x74Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) xycVar3.c;
                    if (chatActivityEnterView3.p4) {
                        chatActivityEnterView3.w4 = false;
                        chatActivityEnterView3.g2(xycVar3.a, true, false, true);
                    }
                }
                this.B0 = true;
                this.F0 = false;
                this.E0 = false;
            }
            cancelLongPress();
            return true;
        }
        float translationX = getTranslationX();
        if (getScrollX() == 0 && translationX == 0.0f) {
            if (!this.z0 && this.A0 - motionEvent.getX() < 0.0f) {
                if (!f74Var.Q) {
                    f74Var.i0 = true;
                    f74Var.setScrollState(1);
                    f74Var.V = 0.0f;
                    f74Var.a0 = 0.0f;
                    VelocityTracker velocityTracker2 = f74Var.d0;
                    if (velocityTracker2 == null) {
                        f74Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    f74Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            } else if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && f74Var.i0) {
                f74Var.i();
                this.z0 = false;
            }
        }
        if (this.z0) {
            motionEvent.getX();
        }
        this.A0 = motionEvent.getX();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
            if (this.z0) {
                f74Var.i();
                this.z0 = false;
            }
        }
        if (!this.z0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
