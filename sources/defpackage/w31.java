package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
public final class w31 extends ne9 {
    public final byte q1 = 1;
    public final Object r1;

    public w31(oy2 oy2Var, Context context, int i, ule uleVar) {
        super(4, i, uleVar, context, null);
        this.r1 = oy2Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o41 o41Var;
        switch (this.q1) {
            case 0:
                z31 z31Var = (z31) this.r1;
                if (motionEvent.getAction() == 0) {
                    o41 o41Var2 = z31Var.n;
                    if (o41Var2 != null) {
                        o41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (o41Var = z31Var.n) != null) {
                    o41Var.i(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void g() {
        boolean z;
        switch (this.q1) {
            case 1:
                super.g();
                oy2 oy2Var = (oy2) this.r1;
                if (getReactionsWindow() != null) {
                    z = true;
                } else {
                    z = false;
                }
                WindowManager.LayoutParams layoutParams = oy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) oy2Var.w.getSystemService("window")).updateViewLayout(oy2Var.y, oy2Var.x);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                super.g();
                return;
        }
    }

    @Override
    public final void j() {
        switch (this.q1) {
            case 0:
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    o41Var.i(false);
                }
                ((z31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                return;
            default:
                return;
        }
    }

    public w31(z31 z31Var, e eVar, Context context, int i, ule uleVar) {
        super(3, i, uleVar, context, eVar);
        this.r1 = z31Var;
    }
}
