package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ya2 extends pie {
    public final byte e0 = 0;

    public ya2(z19 z19Var, Context context, ule uleVar) {
        super(18, uleVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        switch (this.e0) {
            case 0:
                if (fj6.a0) {
                    M = 0.0f;
                } else {
                    M = nm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (fj6.a0) {
                    i = nm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public ya2(Context context) {
        super(context);
    }
}
