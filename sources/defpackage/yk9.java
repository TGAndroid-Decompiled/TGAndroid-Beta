package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class yk9 extends yg0 {
    public final boolean K;
    public final zk9 L;

    public yk9(zk9 zk9Var, Context context, int i) {
        super(context);
        this.L = zk9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zk9 zk9Var = this.L;
        zb2 zb2Var = zk9Var.I;
        kj7 kj7Var = zk9.L;
        if (this.K) {
            zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            kqb.h(zk9Var.H, canvas, getImageReceiver(), zb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
