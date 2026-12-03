package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class yc8 extends af0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final cd8 L;

    public yc8(cd8 cd8Var, Context context) {
        super(context);
        this.L = cd8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        cd8 cd8Var = this.L;
        ks6 ks6Var = cd8Var.I;
        if (ks6Var != null && ks6Var.M) {
            z = true;
        } else {
            z = false;
        }
        cd8Var.i(z);
    }
}
