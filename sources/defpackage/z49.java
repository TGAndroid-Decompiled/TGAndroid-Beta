package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class z49 extends View {
    public final a59 a;

    public z49(a59 a59Var, Context context) {
        super(context);
        this.a = a59Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a59 a59Var = this.a;
        RectF rectF = a59Var.E;
        Bitmap bitmap = a59Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(a59Var.H, (Rect) null, rectF, a59Var.y);
        }
    }
}
