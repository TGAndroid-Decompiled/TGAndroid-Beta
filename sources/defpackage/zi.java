package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class zi extends LinearLayout {
    public final byte a;
    public boolean b;
    public final fv7 c;

    public zi(Context context, fv7 fv7Var, byte b) {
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
                yi yiVar = (yi) fv7Var;
                this.b = true;
                Point point = pl.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                yiVar.setItemCount(i3);
                yiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                ej ejVar = (ej) fv7Var;
                this.b = true;
                Point point2 = pl.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ejVar.setItemCount(i3);
                ejVar.getLayoutParams().height = pl.M(42.0f) * i3;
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
