package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class w49 extends View {
    public final x49 a;

    public w49(x49 x49Var, Context context) {
        super(context);
        this.a = x49Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        x49 x49Var = this.a;
        RectF rectF = x49Var.E;
        Bitmap bitmap = x49Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(x49Var.H, (Rect) null, rectF, x49Var.y);
        }
    }
}
