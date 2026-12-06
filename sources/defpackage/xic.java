package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class xic extends hw3 {
    public final byte F;
    public final UserInfoActivity G;

    public xic(UserInfoActivity userInfoActivity, Context context, String str, int i, nvb nvbVar) {
        super(context, str, true, false, i, nvbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.f0(true);
                return;
            case 1:
                userInfoActivity.f0(true);
                return;
            default:
                userInfoActivity.f0(true);
                userInfoActivity.j0();
                return;
        }
    }

    public xic(UserInfoActivity userInfoActivity, Context context, String str, nvb nvbVar, byte b) {
        super(context, str, false, false, -1, nvbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
