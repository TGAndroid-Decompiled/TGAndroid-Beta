package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yq1 extends f24 {
    public final byte P1;
    public final Object Q1;

    public yq1(Object obj, e eVar, Context context, ule uleVar, ArrayList arrayList, byte b) {
        super(eVar, context, uleVar, arrayList);
        this.P1 = b;
        this.Q1 = obj;
    }

    @Override
    public final void C0() {
        byte b = this.P1;
        Object obj = this.Q1;
        switch (b) {
            case 1:
                ((f24) obj).dismiss();
                return;
            case 2:
                ((pv8) obj).dismiss();
                return;
            default:
                return;
        }
    }

    @Override
    public final void dismiss() {
        switch (this.P1) {
            case 0:
                super.dismiss();
                ((zq1) this.Q1).p.F6(false, true, 0.0f);
                return;
            default:
                super.dismiss();
                return;
        }
    }
}
