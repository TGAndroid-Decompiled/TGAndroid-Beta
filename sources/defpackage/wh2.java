package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class wh2 implements Runnable {
    public final byte a;
    public final ci2 b;

    public wh2(ci2 ci2Var, byte b) {
        this.a = b;
        this.b = ci2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci2 ci2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = ci2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ci2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = ci2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                return;
            case 3:
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                return;
            default:
                String obj = ci2Var.f.getText().toString();
                String str = ci2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ci2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        ci2Var.E = null;
                        ci2Var.d.b();
                        ci2Var.c.g3.O(true);
                        return;
                    }
                    c1a c1aVar = ci2Var.d;
                    ci2Var.E = obj;
                    int i = ci2Var.F;
                    ci2Var.F = i + 1;
                    c1aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
