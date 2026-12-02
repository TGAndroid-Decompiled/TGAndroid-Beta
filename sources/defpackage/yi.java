package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class yi extends LinearLayout {
    public final byte a;
    public boolean b;
    public final fv7 c;

    public yi(Context context, fv7 fv7Var, byte b) {
        super(context);
        this.a = b;
        this.c = fv7Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        fv7 fv7Var = this.c;
        switch (b) {
            case 0:
                xi xiVar = (xi) fv7Var;
                this.b = true;
                Point point = ol.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                xiVar.setItemCount(i3);
                xiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                dj djVar = (dj) fv7Var;
                this.b = true;
                Point point2 = ol.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                djVar.setItemCount(i3);
                djVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }
}
