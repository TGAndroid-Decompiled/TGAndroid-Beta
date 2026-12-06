package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class w25 extends jwe {
    public final RenderNode a = cm1.o();
    public final Paint b = new Paint(1);
    public final z25 c;

    public w25(z25 z25Var) {
        this.c = z25Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        z25 z25Var = this.c;
        if (!z25Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = z25Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        a35 a35Var = z25Var.G;
        a35Var.getClass();
        LinearGradient l = z25Var.l(a35Var, f2, 0.0f, z25Var.K, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        z25Var.x = false;
    }

    @Override
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
