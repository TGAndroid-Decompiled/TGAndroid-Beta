package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class w76 extends u1 {
    public final byte b = 1;

    public w76(Context context) {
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

    public w76(c86 c86Var, Context context) {
        super(context, (byte) 9);
    }
}
