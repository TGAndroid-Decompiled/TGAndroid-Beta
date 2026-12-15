package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z04 extends m14 {
    public final m14 M1;

    public z04(m14 m14Var, e eVar, Context context, cyb cybVar, ArrayList arrayList) {
        super(eVar, context, cybVar, arrayList);
        this.M1 = m14Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
