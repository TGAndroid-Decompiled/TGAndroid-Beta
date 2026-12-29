package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class w9f extends qx3 {
    public final byte I;
    public final UserInfoActivity J;

    public w9f(UserInfoActivity userInfoActivity, Context context, String str, int i, ule uleVar) {
        super(context, str, true, false, i, uleVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.n0(true);
                return;
            case 1:
                userInfoActivity.n0(true);
                return;
            default:
                userInfoActivity.n0(true);
                userInfoActivity.r0();
                return;
        }
    }

    public w9f(UserInfoActivity userInfoActivity, Context context, String str, ule uleVar, byte b) {
        super(context, str, false, false, -1, uleVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
