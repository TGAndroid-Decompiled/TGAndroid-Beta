package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class y96 extends u1 {
    public final byte b = 1;

    public y96(Context context) {
        super(context, (byte) 9);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.b) {
            case 0:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                invalidate();
                return;
        }
    }

    public y96(ea6 ea6Var, Context context) {
        super(context, (byte) 9);
    }
}
