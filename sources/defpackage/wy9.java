package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class wy9 extends FrameLayout implements tqb {
    private final Path a;
    public jm0 b;

    public wy9(Activity activity) {
        super(activity);
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.rewind();
        this.a.addRoundRect(hm.L(9.0f), hm.L(9.0f), i - hm.L(9.0f), i2 - hm.L(9.0f), hm.L(16.0f), hm.L(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(jm0 jm0Var) {
        this.b = jm0Var;
        setBackground(jm0Var);
    }

    @Override
    public final void updateColors() {
        jm0 jm0Var = this.b;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
