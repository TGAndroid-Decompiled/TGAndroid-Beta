package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class z42 extends hf9 {
    public final byte g3;
    public final Paint h3;
    public final l52 i3;

    public z42(l52 l52Var, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        switch (b) {
            case 1:
                this.i3 = l52Var;
                super(context, iwbVar);
                this.h3 = new Paint();
                return;
            default:
                this.i3 = l52Var;
                this.h3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        Paint paint = this.h3;
        float f = 2.1474836E9f;
        l52 l52Var = this.i3;
        switch (b) {
            case 0:
                if (l52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(nwb.x0(null, nwb.h5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (l52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(nwb.x0(null, nwb.h5, false));
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (this.i3.J != 0) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
