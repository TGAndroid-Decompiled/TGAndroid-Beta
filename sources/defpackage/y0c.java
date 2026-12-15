package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class y0c extends yd2 {
    public final GestureDetector je;
    public final fm ke;
    public final fm le;
    public final int me;
    public final b1c ne;

    public y0c(b1c b1cVar, Context context, int i, yxb yxbVar, Context context2, int i2) {
        super(context, i, false, null, yxbVar);
        this.ne = b1cVar;
        this.me = i2;
        this.je = new GestureDetector(context2, new qo3(this, (byte) 2));
        f73 f73Var = f73.g;
        this.ke = new fm(this, 180L, f73Var, 0);
        this.le = new fm(this, 180L, f73Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        aj7 aj7Var;
        ab7 messageObject = getMessageObject();
        fm fmVar = this.le;
        fm fmVar2 = this.ke;
        ad0 ad0Var = this.G7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                bj7 bj7Var = lj7.s1(dlc.t0).H3;
                if (bj7Var != null) {
                    aj7Var = bj7Var.d(i2);
                } else {
                    aj7Var = null;
                }
                if (aj7Var != null) {
                    int f = aj7Var.f();
                    u0 = cyb.u0(cyb.j8[ad0.e(f)], this.ic);
                    u02 = cyb.u0(cyb.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i2;
                    u0 = cyb.u0(cyb.j8[ad0.d(j)], this.ic);
                    u02 = cyb.u0(cyb.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i2;
                u0 = cyb.u0(cyb.j8[ad0.d(j2)], this.ic);
                u02 = cyb.u0(cyb.k8[ad0.d(j2)], this.ic);
            }
            ad0Var.h(fmVar2.a(u0, false), fmVar.a(u02, false));
        } else {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i3 = ad0Var.e;
            if (z) {
                ayb i4 = cyb.I.i(false);
                byb bybVar = cyb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = cyb.y(bybVar, i, i3);
            }
            fmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.me == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ne.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.je.onTouchEvent(motionEvent);
        return true;
    }
}
