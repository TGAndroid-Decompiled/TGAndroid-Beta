package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class yp8 extends td2 {
    private final Path Yd;
    public final Paint Zd;
    public final byte[] ae;
    public final int be;
    public final int ce;
    public final aq8 de;

    public yp8(aq8 aq8Var, Context context, int i, ewb ewbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, ewbVar);
        this.de = aq8Var;
        this.ae = bArr;
        this.be = i2;
        this.ce = i3;
        this.Yd = new Path();
        this.Zd = new Paint(1);
    }

    @Override
    public final void k1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        this.W4 = (-am.M(7.0f)) * this.de.E;
        super.k1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int a2 = a2(this.ae);
        float Z1 = Z1(a2);
        float Y1 = Y1(a2);
        RectF rectF = am.P;
        rectF.set(getPollButtonsLeft(), Z1, getPollButtonsRight(), Y1);
        float f2 = rectF.top;
        float M = am.M(3.0f);
        aq8 aq8Var = this.de;
        if (aq8Var.W) {
            f = -am.M(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = am.U1(M, f, aq8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = aq8Var.W;
        float M2 = am.M(3.0f);
        if (!z) {
            M2 = am.U1(M2, 0.0f, aq8Var.E);
        }
        rectF.bottom = f3 + M2;
        this.Yd.rewind();
        this.Yd.addRoundRect(rectF, am.M(8.0f), am.M(8.0f), Path.Direction.CW);
        Paint paint = this.Zd;
        paint.setColor(0);
        paint.setShadowLayer(am.M(2.0f), 0.0f, am.M(0.66f), jwb.r1(aq8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), paint);
        canvas.clipPath(this.Yd);
        e1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.be, this.ce);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
