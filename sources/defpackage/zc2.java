package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class zc2 extends hod {
    public final byte e0 = 0;

    public zc2(b99 b99Var, Context context, krd krdVar) {
        super(18, krdVar, context, false, false);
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
                if (qo6.a0) {
                    M = 0.0f;
                } else {
                    M = an.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (qo6.a0) {
                    i = an.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public zc2(Context context) {
        super(context);
    }
}
