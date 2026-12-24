package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class x10 extends ieb {
    Path L0;
    public final float[] M0;
    public final short N0;
    public final c20 O0;

    public x10(c20 c20Var, Context context, h8c h8cVar, h00 h00Var, q30 q30Var, q30 q30Var2, q30 q30Var3, q30 q30Var4, q30 q30Var5, q30 q30Var6, int i) {
        super(context, h8cVar, h00Var, q30Var, null, q30Var2, q30Var3, q30Var4, q30Var5, q30Var6);
        this.O0 = c20Var;
        this.N0 = i;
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
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getFinalHeight() {
        return cn.M(this.N0);
    }

    @Override
    public final float getRealHeight() {
        return cn.M(this.N0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        z10 z10Var = this.O0.W1;
        if (z10Var != null) {
            z10Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cn.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
