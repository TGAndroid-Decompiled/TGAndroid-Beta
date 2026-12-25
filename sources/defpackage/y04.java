package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
public final class y04 extends r04 {
    public Drawable i2;
    public final int j2;
    public final e14 k2;

    public y04(e14 e14Var, Context context, z6c z6cVar, int i) {
        super(context, z6cVar);
        this.k2 = e14Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override
    public final int e() {
        return this.k2.i();
    }

    @Override
    public final int getActionModeStyle() {
        int i = this.j2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        boolean z;
        e14 e14Var = this.k2;
        if (e14Var.a()) {
            if (e14Var.O == 3) {
                z = true;
            } else {
                z = false;
            }
            wx1.L6(menu, null, z, true, true, true);
            return;
        }
        e14Var.j(actionMode, menu);
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        super.onFocusChanged(z, i, rect);
        e14 e14Var = this.k2;
        d14 d14Var = e14Var.T;
        if (d14Var != null) {
            if (z && ((y42) ((wvd) d14Var).b).J) {
                z2 = true;
            } else {
                z2 = false;
            }
            e14Var.w = z2;
            if (!z) {
                e14Var.e();
            }
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        super.onSelectionChanged(i, i2);
        e14 e14Var = this.k2;
        pr9 pr9Var = e14Var.c;
        if (pr9Var != null) {
            boolean z2 = false;
            if (i2 != i) {
                z = true;
            } else {
                z = false;
            }
            if (e14Var.a() && z) {
                wqf.b();
                z2 = true;
            }
            if (e14Var.n != z2) {
                e14Var.n = z2;
                if (z2) {
                    this.i2 = pr9Var.d;
                    pr9Var.a(2131232131, true);
                    return;
                }
                pr9Var.b(this.i2, true);
                this.i2 = null;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        z04 z04Var;
        e14 e14Var = this.k2;
        if (e14Var.e && motionEvent.getAction() == 0) {
            e14Var.x();
            if (e14Var.y && (z04Var = e14Var.d) != null) {
                z04Var.r(false);
                e14Var.y = false;
                e14Var.m(true);
                cn.I3(this);
            } else {
                if (cn.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                e14Var.B(i);
            }
            e14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cn.I3(this)) {
                clearFocus();
                requestFocus();
            }
            if (!isFocused) {
                setSelection(getText().length());
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            rk4.g(e, true);
            return false;
        }
    }

    @Override
    public final void scrollTo(int i, int i2) {
        if (this.k2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}
