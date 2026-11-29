package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class zc5 extends TextView {
    public final Paint[] a;
    public final z95 b;

    public zc5(z95 z95Var, Context context) {
        super(context);
        this.b = z95Var;
        this.a = new Paint[z95Var.o1.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        z95 z95Var = this.b;
        int i2 = z95Var.q1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paintArr[z95Var.q1]);
        float f = z95Var.p1;
        if (f > 0.0f && (i = z95Var.q1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paintArr[z95Var.q1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc5.onSizeChanged(int, int, int, int):void");
    }
}
