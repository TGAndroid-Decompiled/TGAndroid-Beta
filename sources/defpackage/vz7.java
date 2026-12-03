package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class vz7 extends TextView {
    public final wz7 a;

    public vz7(wz7 wz7Var, Context context, int i) {
        super(context);
        this.a = wz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        wz7 wz7Var = this.a;
        if (wz7Var.e.getAdapter() instanceof m34) {
            ((m34) wz7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        wz7 wz7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            wtb.F1(background, wz7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(wz7Var.b(f));
    }
}
