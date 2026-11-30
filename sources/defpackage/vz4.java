package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class vz4 extends oqe {
    public final RenderNode a = xk1.o();
    public final Paint b = new Paint(1);
    public final yz4 c;

    public vz4(yz4 yz4Var) {
        this.c = yz4Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        yz4 yz4Var = this.c;
        if (!yz4Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = yz4Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        zz4 zz4Var = yz4Var.G;
        zz4Var.getClass();
        LinearGradient l = yz4Var.l(zz4Var, f2, 0.0f, yz4Var.K, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        yz4Var.x = false;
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
