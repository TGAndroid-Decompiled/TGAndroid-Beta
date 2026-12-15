package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class xda extends og9 {
    public final PointF a = new PointF();
    public final yda b;

    public xda(yda ydaVar) {
        this.b = ydaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        jwa jwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        yda ydaVar = this.b;
        tda tdaVar = ydaVar.k2;
        sda sdaVar = ydaVar.Y1;
        dg9 dg9Var = ydaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (gtc.b(sdaVar, dg9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + sdaVar.getMeasuredHeight());
            f = f3;
            width = sdaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (gtc.b(tdaVar, dg9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + tdaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height < f2 && (jwaVar = sdaVar.M) != null) {
            float height2 = (f2 - height) / jwaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            sdaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
