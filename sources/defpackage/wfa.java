package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class wfa extends mi9 {
    public final PointF a = new PointF();
    public final xfa b;

    public wfa(xfa xfaVar) {
        this.b = xfaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        lya lyaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        xfa xfaVar = this.b;
        sfa sfaVar = xfaVar.k2;
        rfa rfaVar = xfaVar.Y1;
        bi9 bi9Var = xfaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (rwc.b(rfaVar, bi9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + rfaVar.getMeasuredHeight());
            f = f3;
            width = rfaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (rwc.b(sfaVar, bi9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + sfaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height < f2 && (lyaVar = rfaVar.M) != null) {
            float height2 = (f2 - height) / lyaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            rfaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
