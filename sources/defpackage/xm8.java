package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class xm8 extends yc2 {
    private final Path Md;
    public final Paint Nd;
    public final byte[] Od;
    public final int Pd;
    public final int Qd;
    public final zm8 Rd;

    public xm8(zm8 zm8Var, Context context, int i, ysb ysbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, ysbVar);
        this.Rd = zm8Var;
        this.Od = bArr;
        this.Pd = i2;
        this.Qd = i3;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        this.U4 = (-gl.M(7.0f)) * this.Rd.E;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int Y1 = Y1(this.Od);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = gl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f2 = rectF.top;
        float M = gl.M(3.0f);
        zm8 zm8Var = this.Rd;
        if (zm8Var.W) {
            f = -gl.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = gl.S1(M, f, zm8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = zm8Var.W;
        float M2 = gl.M(3.0f);
        if (!z) {
            M2 = gl.S1(M2, 0.0f, zm8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.Md.rewind();
        this.Md.addRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(gl.M(2.0f), 0.0f, gl.M(0.66f), ctb.p1(zm8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), paint);
        canvas.clipPath(this.Md);
        d1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Pd, this.Qd);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
