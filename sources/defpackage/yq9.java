package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.messenger.camera.CameraView;
public final class yq9 extends CameraView {
    private final Path a;
    public final ar9 b;

    public yq9(ar9 ar9Var, Context context) {
        super(context, true, false);
        this.b = ar9Var;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        this.a.rewind();
        this.a.addCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth() / 2.0f, getHeight() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void receivedAmplitude(double d) {
        ((zb1) this.b).G.setAmplitude(d);
    }

    @Override
    public final boolean square() {
        return true;
    }
}
