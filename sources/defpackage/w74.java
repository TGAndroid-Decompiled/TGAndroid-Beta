package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class w74 extends bca {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final n94 H0;
    public final int y0;
    public boolean z0;

    public w74(n94 n94Var, Context context, z6c z6cVar) {
        super(z6cVar, context, n94Var.l2);
        this.H0 = n94Var;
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
            n94 n94Var = this.H0;
            if (n94Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((pxc) n94Var.S0).d();
                if (this.z0) {
                    n94Var.h.i();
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
        n94 n94Var = this.H0;
        x04 x04Var = n94Var.i2;
        d74 d74Var = n94Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            n94Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && n94Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                cn.r(x04Var);
                n94Var.b2 = true;
                n94Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((pxc) n94Var.S0).d();
                if (this.z0) {
                    d74Var.i();
                    this.z0 = false;
                }
            }
        }
        if (n94Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            cn.h3(x04Var, 1500L);
        }
        if (this.E0) {
            VelocityTracker velocityTracker = this.G0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.G0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                v74 v74Var = n94Var.S0;
                int round = Math.round(motionEvent.getRawY() - this.D0);
                pxc pxcVar = (pxc) v74Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) pxcVar.c;
                if (pxcVar.a()) {
                    Point point = cn.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.q3;
                    } else {
                        i = chatActivityEnterView.p3;
                    }
                    int max = Math.max(Math.min(round + pxcVar.b, 0), -(chatActivityEnterView.v4 - i));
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
                v74 v74Var2 = n94Var.S0;
                if (action == 1) {
                    pxc pxcVar2 = (pxc) v74Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) pxcVar2.c;
                    if (pxcVar2.a()) {
                        chatActivityEnterView2.w4 = false;
                        if ((!pxcVar2.a || yVelocity < cn.M(200.0f)) && (pxcVar2.a || yVelocity > cn.M(-200.0f))) {
                            boolean z = pxcVar2.a;
                            float f3 = chatActivityEnterView2.u4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.g2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.g2(!pxcVar2.a, true, true, true);
                    }
                } else {
                    pxc pxcVar3 = (pxc) v74Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) pxcVar3.c;
                    if (chatActivityEnterView3.p4) {
                        chatActivityEnterView3.w4 = false;
                        chatActivityEnterView3.g2(pxcVar3.a, true, false, true);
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
                if (!d74Var.Q) {
                    d74Var.i0 = true;
                    d74Var.setScrollState(1);
                    d74Var.V = 0.0f;
                    d74Var.a0 = 0.0f;
                    VelocityTracker velocityTracker2 = d74Var.d0;
                    if (velocityTracker2 == null) {
                        d74Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    d74Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            } else if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && d74Var.i0) {
                d74Var.i();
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
                d74Var.i();
                this.z0 = false;
            }
        }
        if (!this.z0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
