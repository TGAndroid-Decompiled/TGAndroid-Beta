package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class xa2 extends ksb {
    public final byte a0 = 0;

    public xa2(vy8 vy8Var, Context context, hy8 hy8Var) {
        super(18, hy8Var, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        switch (this.a0) {
            case 0:
                if (fg6.a0) {
                    M = 0.0f;
                } else {
                    M = ul.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (fg6.a0) {
                    i = ul.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public xa2(Context context) {
        super(context);
    }
}
