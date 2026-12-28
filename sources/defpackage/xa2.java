package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class xa2 extends tfe {
    public final byte e0 = 0;

    public xa2(i09 i09Var, Context context, wie wieVar) {
        super(18, wieVar, context, false, false);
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
                if (ki6.a0) {
                    M = 0.0f;
                } else {
                    M = nm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ki6.a0) {
                    i = nm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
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
