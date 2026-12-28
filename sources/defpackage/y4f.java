package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class y4f extends c6 {
    public final byte a;
    public final Object b;

    public y4f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ((a5f) obj).dismiss();
                    return;
                }
                return;
            case 1:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.p0(true);
                    return;
                } else {
                    return;
                }
            case 2:
                if (i == -1) {
                    ((e7f) obj).dismiss();
                    return;
                }
                return;
            case 3:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.k0();
                    return;
                } else {
                    return;
                }
            default:
                nrf nrfVar = (nrf) obj;
                if (i == -1) {
                    nrfVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = nrfVar.getParentActivity();
                    i2 = ((e) nrfVar).currentAccount;
                    cof.Y0(i2, nrfVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    nrfVar.B0();
                    return;
                } else {
                    return;
                }
        }
    }
}
