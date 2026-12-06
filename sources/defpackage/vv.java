package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class vv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public vv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ttb ttbVar = ((o) ((gn5) obj)).Q0;
                if (ttbVar != null && ttbVar.w()) {
                    ttbVar.v();
                    return;
                }
                return;
            default:
                mc4 mc4Var = (mc4) obj;
                float f = mc4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < mc4Var.a0; i5++) {
                            if (mc4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                mc4Var.requestLayout();
                return;
        }
    }
}
