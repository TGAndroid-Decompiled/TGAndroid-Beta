package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class wea extends mh9 {
    public final PointF a = new PointF();
    public final xea b;

    public wea(xea xeaVar) {
        this.b = xeaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        rwa rwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        xea xeaVar = this.b;
        sea seaVar = xeaVar.n2;
        rea reaVar = xeaVar.b2;
        ch9 ch9Var = xeaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (tjf.b(reaVar, ch9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + reaVar.getMeasuredHeight());
            f = f3;
            width = reaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (tjf.b(seaVar, ch9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + seaVar.getMeasuredHeight() + nm.M(12.0f));
        }
        if (height < f2 && (rwaVar = reaVar.P) != null) {
            float height2 = (f2 - height) / rwaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            reaVar.P.draw(canvas);
            canvas.restore();
        }
    }
}
