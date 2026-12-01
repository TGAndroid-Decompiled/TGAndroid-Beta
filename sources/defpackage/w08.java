package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class w08 extends oz7 {
    private Path o3;
    public final zfb p3;

    public w08(zfb zfbVar, Context context) {
        super(context);
        this.p3 = zfbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        zfb zfbVar = this.p3;
        barView = zfbVar.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(zfbVar.t1, barView.getLeft() - getLeft(), 0), gl.V1(zfbVar.t1, barView.getTop() - getTop(), 0), gl.V1(zfbVar.t1, barView.getRight() - getLeft(), getWidth()), gl.V1(zfbVar.t1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
