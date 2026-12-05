package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class wa6 extends gta {
    public final hvb O0;
    public final va6 P0;
    public za6 Q0;

    public wa6(Context context, hvb hvbVar) {
        super(context);
        this.P0 = new va6(this);
        this.O0 = hvbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.P0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
