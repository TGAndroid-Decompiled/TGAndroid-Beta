package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class x5a extends FrameLayout {
    private final Path a;
    public final z5a b;

    public x5a(z5a z5aVar, Activity activity) {
        super(activity);
        this.b = z5aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z5a z5aVar = this.b;
        RectF rectF = z5aVar.S;
        if (view != z5aVar.O && view != z5aVar.y) {
            if (view == z5aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + z5aVar.O.getX(), rectF.centerY() + z5aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, am.U1(z5aVar.U, 0.0f, z5aVar.s), getWidth(), am.U1(z5aVar.V, getHeight(), z5aVar.s));
                canvas.translate(-z5aVar.Q.getX(), -z5aVar.Q.getY());
                canvas.translate(z5aVar.O.getX() + rectF.left, z5aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / z5aVar.Q.getMeasuredWidth(), rectF.height() / z5aVar.Q.getMeasuredHeight(), z5aVar.Q.getX(), z5aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, am.U1(z5aVar.U, 0.0f, z5aVar.s), getWidth(), am.U1(z5aVar.V, getHeight(), z5aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
