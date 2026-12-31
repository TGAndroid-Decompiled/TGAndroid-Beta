package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class y00 extends vxa {
    Path L0;
    public final float[] M0;
    public final a10 N0;

    public y00(a10 a10Var, Context context, wue wueVar, r00 r00Var, u20 u20Var, u20 u20Var2, u20 u20Var3, u20 u20Var4, u20 u20Var5, u20 u20Var6) {
        super(context, wueVar, r00Var, u20Var, null, u20Var2, u20Var3, u20Var4, u20Var5, u20Var6);
        this.N0 = a10Var;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final int getFinalHeight() {
        return pm.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return pm.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView != null && ave.G1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
