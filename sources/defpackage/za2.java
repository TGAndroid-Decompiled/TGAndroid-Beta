package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class za2 extends btb {
    public final byte b0 = 0;

    public za2(uz8 uz8Var, Context context, ez8 ez8Var) {
        super(18, ez8Var, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.b0) {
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
        switch (this.b0) {
            case 0:
                if (jh6.a0) {
                    M = 0.0f;
                } else {
                    M = am.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (jh6.a0) {
                    i = am.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public za2(Context context) {
        super(context);
    }
}
