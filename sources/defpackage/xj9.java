package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class xj9 extends yg0 {
    public final boolean K;
    public final yj9 L;

    public xj9(yj9 yj9Var, Context context, int i) {
        super(context);
        this.L = yj9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yj9 yj9Var = this.L;
        xb2 xb2Var = yj9Var.I;
        wi7 wi7Var = yj9.L;
        if (this.K) {
            xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            lpb.h(yj9Var.H, canvas, getImageReceiver(), xb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
