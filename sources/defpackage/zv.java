package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class zv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public zv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lub lubVar = ((o) ((jo5) obj)).Q0;
                if (lubVar != null && lubVar.w()) {
                    lubVar.v();
                    return;
                }
                return;
            default:
                oc4 oc4Var = (oc4) obj;
                float f = oc4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < oc4Var.a0; i5++) {
                            if (oc4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                oc4Var.requestLayout();
                return;
        }
    }
}
