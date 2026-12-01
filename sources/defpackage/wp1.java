package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wp1 extends tz3 {
    public final xp1 M1;

    public wp1(xp1 xp1Var, e eVar, Activity activity, vsb vsbVar, ArrayList arrayList) {
        super(eVar, activity, vsbVar, arrayList);
        this.M1 = xp1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.x6(false, true, 0.0f);
    }
}
