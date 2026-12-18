package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class wh6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public wh6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        s79 s79Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                s59 s59Var = profileActivity.R;
                if (s59Var != null) {
                    s59Var.k1(14);
                    profileActivity.C3(false);
                    return;
                }
                return;
            case 1:
                s59 s59Var2 = profileActivity.R;
                if (s59Var2 != null) {
                    s59Var2.k1(14);
                    profileActivity.C3(false);
                    return;
                }
                return;
            case 2:
                cm.g3(new wh6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                cm.g3(new wh6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.v7;
                profileActivity.C3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.v7;
                TLRPC.UserFull userFull = profileActivity.z2;
                if (userFull != null) {
                    cm.g(ug7.h0(userFull.note, false));
                    d51.b0(profileActivity).i(on6.M0(2131743714, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.v7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.h1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new yx2(bundle, profileActivity.D0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.v3(false);
                return;
            case 8:
                RectF rectF5 = ProfileActivity.v7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 9:
                RectF rectF6 = ProfileActivity.v7;
                profileActivity.v3(true);
                return;
            case 10:
                RectF rectF7 = ProfileActivity.v7;
                profileActivity.presentFragment(new w88());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.v7;
                profileActivity.presentFragment(new uo6());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.v7;
                profileActivity.presentFragment(new ch1(null));
                return;
            case 13:
                RectF rectF10 = ProfileActivity.v7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 14:
                RectF rectF11 = ProfileActivity.v7;
                profileActivity.presentFragment(new x8(3));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.v7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.v7;
                profileActivity.g3(true);
                if (profileActivity.n2.isRunning()) {
                    profileActivity.n2.cancel();
                }
                profileActivity.G3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.v7;
                profileActivity.H5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.v7;
                ep7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new pj7(messagesController, (byte) 3));
                return;
            case 19:
                RectF rectF16 = ProfileActivity.v7;
                profileActivity.r4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.v7;
                profileActivity.a2();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.v7;
                s59 s59Var3 = profileActivity.R;
                if (s59Var3 != null) {
                    s59Var3.R1(true);
                    profileActivity.R.F1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.v7;
                if (!profileActivity.a.g0() && (s79Var = profileActivity.d) != null) {
                    s79Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.v7;
                profileActivity.M1();
                return;
            case 24:
                RectF rectF21 = ProfileActivity.v7;
                profileActivity.r4(false, false);
                return;
            case 25:
                RectF rectF22 = ProfileActivity.v7;
                profileActivity.Y2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.v7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new tf9(bundle2));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.v7;
                profileActivity.getClass();
                profileActivity.presentFragment(new ch1(null));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.v7;
                profileActivity.getSendMessagesHelper().q0(loa.b("/start", profileActivity.h1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            default:
                s59 s59Var4 = profileActivity.R;
                if (s59Var4 != null) {
                    s59Var4.k1(14);
                    profileActivity.C3(false);
                    return;
                }
                return;
        }
    }
}
