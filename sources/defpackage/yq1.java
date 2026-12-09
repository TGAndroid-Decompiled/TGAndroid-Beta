package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yq1 extends y04 {
    public final kw1 M1;

    public yq1(kw1 kw1Var, e eVar, Activity activity, iwb iwbVar, ArrayList arrayList) {
        super(eVar, activity, iwbVar, arrayList);
        this.M1 = kw1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.y6(false, true, 0.0f);
    }
}
