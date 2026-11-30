package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class vz9 extends FrameLayout implements qrb {
    private final Path a;
    public jl0 b;

    public vz9(Activity activity) {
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
        this.a.addRoundRect(hl.M(9.0f), hl.M(9.0f), i - hl.M(9.0f), i2 - hl.M(9.0f), hl.M(16.0f), hl.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(jl0 jl0Var) {
        this.b = jl0Var;
        setBackground(jl0Var);
    }

    @Override
    public final void updateColors() {
        jl0 jl0Var = this.b;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
