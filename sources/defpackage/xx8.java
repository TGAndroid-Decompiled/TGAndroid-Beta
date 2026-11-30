package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class xx8 extends View {
    public final yx8 a;

    public xx8(yx8 yx8Var, Context context) {
        super(context);
        this.a = yx8Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yx8 yx8Var = this.a;
        RectF rectF = yx8Var.E;
        Bitmap bitmap = yx8Var.H;
        if (bitmap != null && !bitmap.isRecycled()) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(yx8Var.H, (Rect) null, rectF, yx8Var.y);
        }
    }
}
