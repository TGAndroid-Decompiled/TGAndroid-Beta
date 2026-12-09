package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class xca extends sf9 {
    public final PointF a = new PointF();
    public final yca b;

    public xca(yca ycaVar) {
        this.b = ycaVar;
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        eva evaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        yca ycaVar = this.b;
        tca tcaVar = ycaVar.k2;
        sca scaVar = ycaVar.Y1;
        hf9 hf9Var = ycaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (prc.b(scaVar, hf9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + scaVar.getMeasuredHeight());
            f = f3;
            width = scaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (prc.b(tcaVar, hf9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + tcaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height < f2 && (evaVar = scaVar.M) != null) {
            float height2 = (f2 - height) / evaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            scaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
