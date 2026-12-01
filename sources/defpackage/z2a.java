package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class z2a extends FrameLayout {
    private final Path a;
    public final b3a b;

    public z2a(b3a b3aVar, Activity activity) {
        super(activity);
        this.b = b3aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b3a b3aVar = this.b;
        RectF rectF = b3aVar.S;
        if (view != b3aVar.O && view != b3aVar.y) {
            if (view == b3aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + b3aVar.O.getX(), rectF.centerY() + b3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, gl.S1(b3aVar.U, 0.0f, b3aVar.s), getWidth(), gl.S1(b3aVar.V, getHeight(), b3aVar.s));
                canvas.translate(-b3aVar.Q.getX(), -b3aVar.Q.getY());
                canvas.translate(b3aVar.O.getX() + rectF.left, b3aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / b3aVar.Q.getMeasuredWidth(), rectF.height() / b3aVar.Q.getMeasuredHeight(), b3aVar.Q.getX(), b3aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, gl.S1(b3aVar.U, 0.0f, b3aVar.s), getWidth(), gl.S1(b3aVar.V, getHeight(), b3aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
