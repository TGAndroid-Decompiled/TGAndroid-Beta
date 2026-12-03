package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;
public final class zgc implements pic {
    public final byte a;
    public final UserInfoActivity b;

    public zgc(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.K = (TL_account.TL_birthday) obj;
                wa waVar = userInfoActivity.y;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                userInfoActivity.f0(true);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.L != chat) {
                    userInfoActivity.L = chat;
                    if (chat != null) {
                        wt2.v(null, 2131751190, b41.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.f0(true);
                    wa waVar2 = userInfoActivity.y;
                    if (waVar2 != null) {
                        waVar2.g3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
