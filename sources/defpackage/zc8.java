package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class zc8 extends bf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final dd8 L;

    public zc8(dd8 dd8Var, Context context) {
        super(context);
        this.L = dd8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        dd8 dd8Var = this.L;
        ms6 ms6Var = dd8Var.I;
        if (ms6Var != null && ms6Var.M) {
            z = true;
        } else {
            z = false;
        }
        dd8Var.i(z);
    }
}
