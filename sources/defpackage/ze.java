package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ze implements mkc {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Serializable h;

    public ze(int i, long j, nvb nvbVar, mkc mkcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = nvbVar;
        this.g = mkcVar;
        this.h = hashMap;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Serializable serializable = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj5;
                Activity activity = (Activity) obj4;
                nvb nvbVar = (nvb) obj3;
                mkc mkcVar = (mkc) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = qh7.s1(i).a4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long M1 = qh7.s1(i).M1(longValue);
                        if (M1 <= 0 && longValue > 0) {
                            M1 = ai3.j(qh7.s1(i).P2(longValue));
                        }
                        edit.putLong(er8.n(longValue, "ask_paid_message_", "_price"), M1);
                        x4b.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                ef efVar = new ef(i, this.b, nvbVar, mkcVar, activity, arrayList, hashMap);
                if (!x4b.v(i, false).e) {
                    x4b v = x4b.v(i, false);
                    v.e = false;
                    v.n(efVar, false, true);
                    v.e = true;
                    return;
                }
                efVar.run();
                return;
            case 1:
                wh2 wh2Var = (wh2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                if ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z = true;
                }
                long j = wh2Var.N;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = wh2Var.E;
                long j2 = this.b;
                eh2 eh2Var = new eh2(wh2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                eh2Var.Y0 = new fh2(wh2Var, intValue, j2, this.c, z, zArr);
                wh2Var.presentFragment(eh2Var);
                return;
            default:
                Boolean bool = (Boolean) obj;
                String str2 = LaunchActivity.C1;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = this.c;
                tL_messages_toggleBotInAttachMenu.bot = qh7.s1(i3).o1(this.b);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new iu((LaunchActivity) obj5, i3, (xl3) obj4, (e) obj3, (TLRPC.User) obj2, (String) serializable), 66);
                return;
        }
    }

    public ze(wh2 wh2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = wh2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public ze(LaunchActivity launchActivity, int i, long j, xl3 xl3Var, e eVar, TLRPC.User user, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = xl3Var;
        this.f = eVar;
        this.g = user;
        this.h = str;
    }
}
