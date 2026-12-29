package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class wk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public wk2(vk2 vk2Var) {
        this.d = vk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        vk2 vk2Var = (vk2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (this.a & 1) != 0) {
                        b(view, x, y);
                        return true;
                    }
                } else if ((this.a & 1) != 0) {
                    vk2Var.m(x, y);
                    if ((this.a & 4) != 0) {
                        vk2Var.r1(view, x, y);
                        return true;
                    }
                    if (vk2Var.U() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        vk2Var.k(view, x, y);
                        this.a &= -5;
                    } else {
                        vk2Var.I(x, y);
                        if ((this.a & 256) == 0 && view != null) {
                            view.playSoundEffect(0);
                        }
                    }
                    b(view, x, y);
                    return true;
                }
            }
            if ((this.a & 1) == 0) {
                return false;
            }
            return true;
        }
        b(view, x, y);
        if (vk2Var.F0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            vk2Var.i0();
            if (vk2Var.I1() && view != null) {
                if (((ac2) this.e) == null) {
                    this.a |= 2;
                    ac2 ac2Var = new ac2(this, view, (byte) 19);
                    this.e = ac2Var;
                    view.postDelayed(ac2Var, vk2Var.getLongPressDuration());
                    return true;
                }
                wa5.i();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        vk2 vk2Var = (vk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            ac2 ac2Var = (ac2) this.e;
            if (ac2Var != null) {
                view.removeCallbacks(ac2Var);
                this.e = null;
            } else {
                wa5.i();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            vk2Var.v(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            vk2Var.k(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            vk2Var.n0();
            this.a &= -2;
        }
    }
}
