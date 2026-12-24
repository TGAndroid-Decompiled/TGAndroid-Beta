package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yq1 extends l14 {
    public final zv1 M1;

    public yq1(zv1 zv1Var, e eVar, Activity activity, k0c k0cVar, ArrayList arrayList) {
        super(eVar, activity, k0cVar, arrayList);
        this.M1 = zv1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.x6(false, true, 0.0f);
    }
}
