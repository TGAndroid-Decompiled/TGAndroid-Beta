package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;
public final class wic implements mkc {
    public final byte a;
    public final UserInfoActivity b;

    public wic(UserInfoActivity userInfoActivity, byte b) {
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
                ya yaVar = userInfoActivity.y;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                userInfoActivity.f0(true);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.L != chat) {
                    userInfoActivity.L = chat;
                    if (chat != null) {
                        gu2.u(null, 2131751191, h41.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.f0(true);
                    ya yaVar2 = userInfoActivity.y;
                    if (yaVar2 != null) {
                        yaVar2.h3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
