package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class w76 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public w76(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        lu8 lu8Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                vt8 vt8Var = profileActivity.O;
                if (vt8Var != null) {
                    vt8Var.f1(14);
                    profileActivity.n3(false);
                    return;
                }
                return;
            case 1:
                vt8 vt8Var2 = profileActivity.O;
                if (vt8Var2 != null) {
                    vt8Var2.f1(14);
                    profileActivity.n3(false);
                    return;
                }
                return;
            case 2:
                hm.d3(new w76(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                hm.d3(new w76(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.e7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    hm.g(s67.h0(userFull.note, false));
                    d41.b0(profileActivity).i(nd6.M0(2131743815, null)).j();
                    return;
                }
                return;
            case 5:
                RectF rectF2 = ProfileActivity.e7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new hv2(bundle, profileActivity.A0));
                return;
            case 6:
                RectF rectF3 = ProfileActivity.e7;
                profileActivity.g3(false);
                return;
            case 7:
                RectF rectF4 = ProfileActivity.e7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 8:
                RectF rectF5 = ProfileActivity.e7;
                profileActivity.g3(true);
                return;
            case 9:
                RectF rectF6 = ProfileActivity.e7;
                profileActivity.presentFragment(new aw7());
                return;
            case 10:
                RectF rectF7 = ProfileActivity.e7;
                profileActivity.presentFragment(new se6());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.e7;
                profileActivity.presentFragment(new vf1(null));
                return;
            case 12:
                RectF rectF9 = ProfileActivity.e7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 13:
                RectF rectF10 = ProfileActivity.e7;
                profileActivity.presentFragment(new u8(3));
                return;
            case 14:
                RectF rectF11 = ProfileActivity.e7;
                profileActivity.presentFragment(zv1.ha(profileActivity.e1));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.e7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.e7;
                profileActivity.Q2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.r3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.e7;
                profileActivity.J5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.e7;
                ye7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.p1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new k97(messagesController, (byte) 3));
                return;
            case 19:
                RectF rectF16 = ProfileActivity.e7;
                profileActivity.c4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.e7;
                profileActivity.O1();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.e7;
                vt8 vt8Var3 = profileActivity.O;
                if (vt8Var3 != null) {
                    vt8Var3.N1(true);
                    profileActivity.O.C1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.e7;
                if (!profileActivity.a.e0() && (lu8Var = profileActivity.d) != null) {
                    lu8Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.e7;
                profileActivity.A1();
                return;
            case 24:
                RectF rectF21 = ProfileActivity.e7;
                profileActivity.c4(false, false);
                return;
            case 25:
                RectF rectF22 = ProfileActivity.e7;
                profileActivity.I2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.e7;
                profileActivity.getSendMessagesHelper().q0(haa.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.e7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new i29(bundle2));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.e7;
                profileActivity.getClass();
                profileActivity.presentFragment(new vf1(null));
                return;
            default:
                profileActivity.n3(true);
                return;
        }
    }
}
