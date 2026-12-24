package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class wk2 implements Runnable {
    public final byte a;
    public final dl2 b;

    public wk2(dl2 dl2Var, byte b) {
        this.a = b;
        this.b = dl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dl2 dl2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = dl2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = dl2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = dl2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                return;
            case 3:
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                return;
            default:
                String obj = dl2Var.f.getText().toString();
                String str = dl2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    dl2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        dl2Var.H = null;
                        dl2Var.d.b();
                        dl2Var.c.j3.O(true);
                        return;
                    }
                    wda wdaVar = dl2Var.d;
                    dl2Var.H = obj;
                    int i = dl2Var.I;
                    dl2Var.I = i + 1;
                    wdaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
