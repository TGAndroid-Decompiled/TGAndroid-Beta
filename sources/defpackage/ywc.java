package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class ywc extends lf6 {
    public final Paint M;
    public final axc N;

    public ywc(axc axcVar, nvb nvbVar) {
        super(nvbVar);
        this.N = axcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        axc axcVar = this.N;
        RectF rectF = axcVar.f;
        if (axcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            axcVar.o0.c((ul.M(206.0f) - axcVar.o0.j()) / 2.0f, (rectF.bottom - ul.M(7.0f)) - axcVar.o0.h(), 1.0f, -1, canvas);
            Shader shader = this.x.getShader();
            Paint paint = this.M;
            paint.setShader(shader);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.N.a.invalidate();
    }
}
