package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class ycc extends dg2 {
    private final Path Ke;
    public final Paint Le;
    public final int Me;
    public final int Ne;
    public final int Oe;
    public final adc Pe;

    public ycc(adc adcVar, Context context, int i, z6c z6cVar, int i2, int i3, int i4) {
        super(context, i, false, null, z6cVar);
        this.Pe = adcVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override
    public final void k1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.k1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int i2 = i2(this.Me);
        float a2 = a2(i2);
        float Z1 = Z1(i2);
        RectF rectF = cn.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), d7c.q1(this.Pe.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        e1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
