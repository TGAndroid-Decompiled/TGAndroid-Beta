package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class x1c extends vd2 {
    private final Path Nd;
    public final Paint Od;
    public final int Pd;
    public final int Qd;
    public final int Rd;
    public final z1c Sd;

    public x1c(z1c z1cVar, Context context, int i, iwb iwbVar, int i2, int i3, int i4) {
        super(context, i, false, null, iwbVar);
        this.Sd = z1cVar;
        this.Pd = i2;
        this.Qd = i3;
        this.Rd = i4;
        this.Nd = new Path();
        this.Od = new Paint(1);
    }

    @Override
    public final void i1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        super.i1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int d2 = d2(this.Pd);
        float W1 = W1(d2);
        float V1 = V1(d2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), nwb.r1(this.Sd.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.Nd);
        c1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Qd, this.Rd);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
