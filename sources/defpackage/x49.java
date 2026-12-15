package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class x49 extends View {
    public final y49 a;

    public x49(y49 y49Var, Context context) {
        super(context);
        this.a = y49Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        y49 y49Var = this.a;
        RectF rectF = y49Var.E;
        Bitmap bitmap = y49Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(y49Var.H, (Rect) null, rectF, y49Var.y);
        }
    }
}
