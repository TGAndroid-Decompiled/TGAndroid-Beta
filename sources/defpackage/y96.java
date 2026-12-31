package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class y96 extends kpa {
    public final wue R0;
    public final x96 S0;
    public ba6 T0;

    public y96(Context context, wue wueVar) {
        super(context);
        this.S0 = new x96(this);
        this.R0 = wueVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.S0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y96.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
