package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class z98 extends TextView {
    public final aa8 a;

    public z98(aa8 aa8Var, Context context, int i) {
        super(context);
        this.a = aa8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        aa8 aa8Var = this.a;
        if (aa8Var.e.getAdapter() instanceof c74) {
            ((c74) aa8Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        aa8 aa8Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            j6c.F1(background, aa8Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(aa8Var.b(f));
    }
}
