package defpackage;

import android.graphics.RectF;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zu8 implements ni7, mu2 {
    public final ProfileActivity a;
    public final s8d b;

    public zu8(ProfileActivity profileActivity, s8d s8dVar) {
        this.a = profileActivity;
        this.b = s8dVar;
    }

    @Override
    public final void b() {
        RectF rectF = ProfileActivity.o7;
        this.a.d3(this.b);
    }

    @Override
    public final void s(boolean z) {
        e eVar;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (fragmentStack != null && fragmentStack.size() >= 2) {
                eVar = (e) vp1.n(2, fragmentStack);
            } else {
                eVar = null;
            }
            if (eVar instanceof wu1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ws7.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
