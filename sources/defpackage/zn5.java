package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class zn5 extends ActionBarLayout {
    public final uf0 C1;

    public zn5(Activity activity, uf0 uf0Var) {
        super(activity, false);
        this.C1 = uf0Var;
    }

    @Override
    public final sy0 getBottomSheet() {
        return ((sy0[]) this.C1.b)[0];
    }
}
