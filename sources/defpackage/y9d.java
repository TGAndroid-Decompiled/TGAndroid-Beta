package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class y9d extends um6 {
    public final Paint M;
    public final aad N;

    public y9d(aad aadVar, f6c f6cVar) {
        super(f6cVar);
        this.N = aadVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        aad aadVar = this.N;
        RectF rectF = aadVar.f;
        if (aadVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            aadVar.o0.c((aadVar.getWidth() - aadVar.o0.j()) / 2.0f, (rectF.bottom - cm.M(7.0f)) - aadVar.o0.h(), 1.0f, -1, canvas);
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
