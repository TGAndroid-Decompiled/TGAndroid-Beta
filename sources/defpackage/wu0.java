package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class wu0 implements kp7, bh0, dz0 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
        if (Z1 != null && (botInfo = Z1.bot_info) != null) {
            String str = botInfo.privacy_policy_url;
            if (str == null && str == null) {
                ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        TLRPC.BotCommand botCommand = arrayList.get(i2);
                        i2++;
                        if ("privacy".equals(botCommand.command)) {
                            break;
                        }
                    } else {
                        str = nd6.M0(2131753059, null);
                        break;
                    }
                }
            }
            if (str != null) {
                m11.u(a.b, str);
                return;
            }
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            if (!(S instanceof zv1) || ((zv1) S).a() != j) {
                S.presentFragment(zv1.ha(j));
            }
            hm.d3(new an0(i, j, (byte) 1), 150L);
        }
    }
}
