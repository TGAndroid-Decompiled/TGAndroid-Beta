package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public class yw8 extends tb9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public xw8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public yr8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public yw8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (fg7.s1(i).M3() && !dgc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && fg7.s1(i).E0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static xw8[] H(final e eVar) {
        xw8 xw8Var;
        xw8 xw8Var2;
        xw8 xw8Var3;
        xw8 xw8Var4;
        xw8 xw8Var5;
        xw8 xw8Var6;
        xw8 xw8Var7;
        xw8 xw8Var8;
        xw8 xw8Var9;
        xw8 xw8Var10;
        xw8 xw8Var11;
        xw8 xw8Var12;
        xw8 xw8Var13;
        xw8 xw8Var14;
        xw8 xw8Var15;
        xw8 xw8Var16;
        xw8 xw8Var17;
        xw8 xw8Var18;
        xw8 xw8Var19;
        xw8 xw8Var20;
        xw8 xw8Var21;
        xw8 xw8Var22;
        xw8 xw8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        xw8 xw8Var24 = new xw8(500, ue6.L0(2131751221), 0, new yr8(eVar, eVar.getResourceProvider(), (byte) 18));
        xw8 xw8Var25 = new xw8(501, ue6.L0(2131752510), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var25.h = "tg://settings/edit/change-number";
        xw8 xw8Var26 = new xw8(502, ue6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var26.h = "tg://settings/edit/add-account";
        xw8 xw8Var27 = new xw8(1, ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var27.h = "tg://settings/notifications";
        xw8 xw8Var28 = new xw8(2, ue6.L0(2131747595), ue6.L0(2131747639), 2131232270, new ww8(eVar, (byte) 3));
        xw8Var28.h = "tg://settings/notifications/private-chats";
        xw8 xw8Var29 = new xw8(3, ue6.L0(2131747624), ue6.L0(2131747639), 2131232270, new ww8(eVar, (byte) 15));
        xw8Var29.h = "tg://settings/notifications/groups";
        xw8 xw8Var30 = new xw8(4, ue6.L0(2131747638), ue6.L0(2131747639), 2131232270, new nw1(eVar, (byte) 11));
        xw8Var30.h = "tg://settings/notifications/channels";
        xw8 xw8Var31 = new xw8(5, ue6.L0(2131742921), "callsSectionRow", ue6.L0(2131747639), 2131232270, new nw1(eVar, (byte) 23));
        xw8 xw8Var32 = new xw8(6, ue6.L0(2131753718), "badgeNumberSection", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var33 = new xw8(7, ue6.L0(2131748965), "inappSectionRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var34 = new xw8(8, ue6.L0(2131751747), "contactJoinedRow", ue6.L0(2131747639), 2131232270, new nw1(eVar, (byte) 27));
        xw8Var34.h = "tg://settings/notifications/new-contacts";
        xw8 xw8Var35 = new xw8(9, ue6.L0(2131746945), "pinnedMessageRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var35.h = "tg://settings/notifications/pinned-messages";
        xw8 xw8Var36 = new xw8(10, ue6.L0(2131745829), "resetNotificationsRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var36.h = "tg://settings/notifications/reset";
        xw8 xw8Var37 = new xw8(11, ue6.L0(2131747593), "notificationsServiceRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var38 = new xw8(12, ue6.L0(2131747592), "notificationsServiceConnectionRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var39 = new xw8(13, ue6.L0(2131745992), "repeatRow", ue6.L0(2131747639), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var40 = new xw8(100, ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var40.h = "tg://settings/privacy";
        xw8 xw8Var41 = new xw8(109, ue6.L0(2131743583), ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var41.h = "tg://settings/privacy/2sv";
        xw8 xw8Var42 = new xw8(124, ue6.L0(2131753835), ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (dgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            return;
                        }
                        return;
                    default:
                        if (!dgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            o21Var.h(2131624344, new String[0]);
                            String M0 = ue6.M0(2131746474, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        xw8Var42.h = "tg://settings/privacy/auto-delete";
        xw8 xw8Var43 = new xw8(108, ue6.L0(2131747374), ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var43.h = "tg://settings/privacy/passcode";
        xw8 xw8Var44 = null;
        if (wja.i1) {
            xw8Var = xw8Var41;
            xw8Var2 = new xw8(125, ue6.L0(2131751159), "emailLoginRow", ue6.L0(2131746490), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
            xw8Var2.h = "tg://settings/privacy/login-email";
        } else {
            xw8Var = xw8Var41;
            xw8Var2 = null;
        }
        xw8 xw8Var45 = new xw8(101, ue6.L0(2131753666), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var45.h = "tg://settings/privacy/blocked";
        xw8 xw8Var46 = new xw8(110, ue6.L0(2131745269), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var46.h = "tg://settings/devices";
        xw8 xw8Var47 = new xw8(105, ue6.L0(2131746509), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var47.h = "tg://settings/privacy/phone-number/";
        xw8 xw8Var48 = new xw8(102, ue6.L0(2131746534), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var48.h = "tg://settings/privacy/last-seen";
        xw8 xw8Var49 = new xw8(103, ue6.L0(2131746496), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var49.h = "tg://settings/privacy/profile-photos";
        xw8 xw8Var50 = new xw8(104, ue6.L0(2131746556), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var50.h = "tg://settings/privacy/forwards";
        xw8 xw8Var51 = new xw8(122, ue6.L0(2131746519), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var51.h = "tg://settings/privacy/calls/p2p";
        xw8 xw8Var52 = new xw8(106, ue6.L0(2131752569), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var52.h = "tg://settings/privacy/calls";
        xw8 xw8Var53 = new xw8(107, ue6.L0(2131746536), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var53.h = "tg://settings/privacy/invites";
        xw8 xw8Var54 = new xw8(123, ue6.L0(2131746477), ue6.L0(2131746490), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (dgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            return;
                        }
                        return;
                    default:
                        if (!dgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            o21Var.h(2131624344, new String[0]);
                            String M0 = ue6.M0(2131746474, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        xw8Var54.h = "tg://settings/privacy/voice";
        if (fg7.s1(currentAccount).l4.U0.f()) {
            xw8Var3 = xw8Var54;
            xw8Var4 = new xw8(121, ue6.L0(2131754156), "newChatsRow", ue6.L0(2131746490), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (dgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
            xw8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            xw8Var3 = xw8Var54;
            xw8Var4 = null;
        }
        xw8 xw8Var55 = new xw8(112, ue6.L0(2131751553), "deleteAccountRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var55.h = "tg://settings/privacy/self-destruct";
        xw8 xw8Var56 = new xw8(113, ue6.L0(2131746516), "paymentsClearRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        xw8 xw8Var57 = new xw8(114, ue6.L0(2131742459), ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var57.h = "tg://settings/privacy/active-websites";
        xw8 xw8Var58 = new xw8(115, ue6.L0(2131743939), "contactsDeleteRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        xw8 xw8Var59 = new xw8(116, ue6.L0(2131743941), "contactsSyncRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        xw8 xw8Var60 = new xw8(117, ue6.L0(2131744055), "contactsSuggestRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        xw8 xw8Var61 = new xw8(118, ue6.L0(2131748435), "secretMapRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        xw8 xw8Var62 = new xw8(119, ue6.L0(2131745402), "secretWebpageRow", ue6.L0(2131746490), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        xw8 xw8Var63 = new xw8(120, ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var63.h = "tg://settings/devices";
        xw8 xw8Var64 = new xw8(121, ue6.L0(2131743851), "terminateAllSessionsRow", ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var64.h = "tg://settings/devices/terminate-sessions";
        xw8 xw8Var65 = new xw8(122, ue6.L0(2131748663), ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var65.h = "tg://settings/devices/link-desktop";
        xw8 xw8Var66 = new xw8(200, ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var66.h = "tg://settings/privacy/data-settings";
        xw8 xw8Var67 = new xw8(201, ue6.L0(2131751633), "usageSectionRow", ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8 xw8Var68 = new xw8(202, ue6.L0(2131744463), ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var68.h = "tg://settings/data/storage";
        xw8 xw8Var69 = new xw8(203, ue6.L0(2131748806), "keepMediaRow", ue6.L0(2131751634), ue6.L0(2131744463), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (dgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8 xw8Var70 = new xw8(204, ue6.L0(2131752032), "cacheRow", ue6.L0(2131751634), ue6.L0(2131744463), 2131232030, new ww8(eVar, (byte) 0));
        xw8 xw8Var71 = new xw8(205, ue6.L0(2131748520), "databaseRow", ue6.L0(2131751634), ue6.L0(2131744463), 2131232030, new ww8(eVar, (byte) 1));
        xw8 xw8Var72 = new xw8(206, ue6.L0(2131748044), ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 2));
        xw8Var72.h = "tg://settings/data/usage";
        xw8 xw8Var73 = new xw8(207, ue6.L0(2131753752), "mediaDownloadSectionRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 4));
        xw8 xw8Var74 = new xw8(208, ue6.L0(2131742432), ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 5));
        xw8 xw8Var75 = new xw8(209, ue6.L0(2131742434), ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 6));
        xw8 xw8Var76 = new xw8(210, ue6.L0(2131742433), ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 7));
        xw8 xw8Var77 = new xw8(211, ue6.L0(2131745828), "resetDownloadRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 8));
        xw8Var77.h = "tg://settings/data/auto-download/reset";
        xw8 xw8Var78 = new xw8(215, ue6.L0(2131744081), "streamSectionRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 9));
        xw8 xw8Var79 = new xw8(216, ue6.L0(2131751101), "enableStreamRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 11));
        xw8 xw8Var80 = new xw8(217, ue6.L0(2131752569), "callsSectionRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 12));
        xw8 xw8Var81 = new xw8(218, ue6.L0(2131742871), "useLessDataForCallsRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 13));
        xw8Var81.h = "tg://settings/data/use-less-data";
        xw8 xw8Var82 = new xw8(219, ue6.L0(2131742900), "quickRepliesRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 14));
        xw8 xw8Var83 = new xw8(220, ue6.L0(2131746318), ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 16));
        xw8Var83.h = "tg://settings/data/proxy";
        xw8 xw8Var84 = new xw8(111, ue6.L0(2131746560), "clearDraftsRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 17));
        xw8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        xw8 xw8Var85 = new xw8(222, ue6.L0(2131745647), "saveToGallerySectionRow", ue6.L0(2131751634), 2131232030, new ww8(eVar, (byte) 18));
        xw8 xw8Var86 = new xw8(223, ue6.L0(2131745637), "saveToGalleryPeerRow", ue6.L0(2131751634), ue6.L0(2131745647), 2131232030, new ww8(eVar, (byte) 19));
        xw8Var86.h = "tg://settings/data/save-to-photos/chats";
        xw8 xw8Var87 = new xw8(224, ue6.L0(2131745644), "saveToGalleryGroupsRow", ue6.L0(2131751634), ue6.L0(2131745647), 2131232030, new ww8(eVar, (byte) 20));
        xw8Var87.h = "tg://settings/data/save-to-photos/groups";
        xw8 xw8Var88 = new xw8(225, ue6.L0(2131745646), "saveToGalleryChannelsRow", ue6.L0(2131751634), ue6.L0(2131745647), 2131232030, new nw1(eVar, (byte) 6));
        xw8Var88.h = "tg://settings/data/save-to-photos/channels";
        xw8 xw8Var89 = new xw8(300, ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 7));
        xw8Var89.h = "tg://settings/appearance/themes";
        xw8 xw8Var90 = new xw8(301, ue6.L0(2131743834), "textSizeHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 8));
        xw8Var90.h = "tg://settings/appearance/text-size";
        xw8 xw8Var91 = new xw8(302, ue6.L0(2131752523), ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 9));
        xw8Var91.h = "tg://settings/appearance/wallpapers";
        xw8 xw8Var92 = new xw8(303, ue6.L0(2131745256), null, ue6.L0(2131752167), ue6.L0(2131752201), 2131232032, new nw1(eVar, (byte) 10));
        xw8 xw8Var93 = new xw8(304, ue6.L0(2131745825), "resetRow", ue6.L0(2131752167), ue6.L0(2131752201), 2131232032, new nw1(eVar, (byte) 12));
        xw8 xw8Var94 = new xw8(306, ue6.L0(2131751968), "themeHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 13));
        xw8 xw8Var95 = new xw8(319, ue6.L0(2131752851), null, ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 14));
        xw8 xw8Var96 = new xw8(320, ue6.L0(2131751669), "createNewThemeRow", ue6.L0(2131752167), ue6.L0(2131752851), 2131232032, new nw1(eVar, (byte) 15));
        xw8Var96.h = "tg://settings/appearance/themes/create";
        xw8 xw8Var97 = new xw8(321, ue6.L0(2131752813), "bubbleRadiusHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 17));
        xw8Var97.h = "tg://settings/appearance/message-corners";
        xw8 xw8Var98 = new xw8(322, ue6.L0(2131752182), "chatListHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 18));
        xw8 xw8Var99 = new xw8(323, ue6.L0(2131752179), "swipeGestureHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 19));
        xw8 xw8Var100 = new xw8(324, ue6.L0(2131754225), "appIconHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 20));
        xw8Var100.h = "tg://settings/appearance/app-icon";
        xw8 xw8Var101 = new xw8(305, ue6.L0(2131753769), ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 21));
        xw8 xw8Var102 = new xw8(328, ue6.L0(2131747970), "nextMediaTapRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 22));
        xw8Var102.h = "tg://settings/appearance/tap-for-next-media";
        xw8 xw8Var103 = new xw8(327, ue6.L0(2131746144), "raiseToListenRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 24));
        xw8Var103.h = "tg://settings/data/raise-to-listen";
        xw8 xw8Var104 = new xw8(310, ue6.L0(2131746142), "raiseToSpeakRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 25));
        xw8Var104.h = "tg://settings/data/raise-to-speak";
        xw8 xw8Var105 = new xw8(326, ue6.L0(2131747149), "pauseOnMediaRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 26));
        xw8Var105.h = "tg://settings/data/pause-music";
        xw8 xw8Var106 = new xw8(325, ue6.L0(2131748185), "bluetoothScoRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 28));
        xw8 xw8Var107 = new xw8(308, ue6.L0(2131751395), "directShareRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 29));
        xw8 xw8Var108 = new xw8(311, ue6.L0(2131745350), "sendByEnterRow", ue6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var109 = new xw8(318, ue6.L0(2131751324), "distanceRow", ue6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var110 = new xw8(600, ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var110.h = "tg://settings/appearance/stickers-and-emoji";
        xw8 xw8Var111 = new xw8(601, ue6.L0(2131744045), "suggestRow", ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var112 = new xw8(602, ue6.L0(2131750790), "featuredStickersHeaderRow", ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var113 = new xw8(603, ue6.L0(2131748425), null, ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var114 = new xw8(604, ue6.L0(2131754113), null, ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var114.h = "tg://settings/appearance/stickers-and-emoji/archived";
        xw8 xw8Var115 = new xw8(605, ue6.L0(2131754118), null, ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var116 = new xw8(606, ue6.L0(2131748780), "largeEmojiRow", ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        xw8 xw8Var117 = new xw8(607, ue6.L0(2131748468), null, ue6.L0(2131746785), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var118 = new xw8(608, ue6.L0(2131751153), null, ue6.L0(2131744504), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        xw8 xw8Var119 = new xw8(609, ue6.L0(2131744059), "suggestAnimatedEmojiRow", ue6.L0(2131744504), ue6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var119.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        xw8 xw8Var120 = new xw8(610, ue6.L0(2131750792), "featuredStickersHeaderRow", ue6.L0(2131744504), ue6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var121 = new xw8(611, ue6.L0(2131751307), null, ue6.L0(2131744504), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var121.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        xw8 xw8Var122 = new xw8(700, ue6.L0(2131750648), null, 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var122.h = "tg://settings/folders";
        xw8 xw8Var123 = new xw8(701, ue6.L0(2131751673), "createFilterRow", ue6.L0(2131750648), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var123.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            xw8Var5 = xw8Var123;
            xw8Var6 = xw8Var114;
            xw8Var7 = xw8Var116;
            xw8Var8 = xw8Var118;
            xw8Var9 = new xw8(800, ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            xw8Var5 = xw8Var123;
            xw8Var6 = xw8Var114;
            xw8Var7 = xw8Var116;
            xw8Var8 = xw8Var118;
            xw8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            xw8Var10 = new xw8(801, ue6.L0(2131746717), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            xw8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            xw8Var11 = new xw8(802, ue6.L0(2131746726), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            xw8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            xw8Var12 = new xw8(803, ue6.L0(2131746683), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (dgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            xw8Var13 = new xw8(804, ue6.L0(2131746731), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (dgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            xw8Var14 = new xw8(805, ue6.L0(2131746681), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (dgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            xw8Var15 = new xw8(806, ue6.L0(2131746711), ue6.L0(2131743874), 2131232370, new ww8(eVar, (byte) 10));
        } else {
            xw8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            xw8Var16 = new xw8(807, ue6.L0(2131746702), ue6.L0(2131743874), 2131232370, new ww8(eVar, (byte) 21));
        } else {
            xw8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            xw8Var17 = new xw8(808, ue6.L0(2131746695), ue6.L0(2131743874), 2131232370, new nw1(eVar, (byte) 16));
        } else {
            xw8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            xw8Var18 = new xw8(809, ue6.L0(2131746744), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new f99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            return;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            xw8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            xw8Var19 = new xw8(810, ue6.L0(2131746706), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new f99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            return;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            xw8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            xw8Var20 = new xw8(811, ue6.L0(2131746741), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new f99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            return;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            xw8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            xw8Var21 = new xw8(812, ue6.L0(2131746739), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new f99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            return;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            xw8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            xw8Var22 = new xw8(813, ue6.L0(2131746723), ue6.L0(2131743874), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new f99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            return;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            xw8Var22 = null;
        }
        xw8 xw8Var124 = new xw8(900, ue6.L0(2131746785), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var124.h = "tg://settings/power-saving";
        xw8 xw8Var125 = new xw8(901, ue6.L0(2131748596), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var125.h = "tg://settings/power-saving/stickers";
        xw8 xw8Var126 = new xw8(902, ue6.L0(2131748608), null, ue6.L0(2131746785), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var127 = new xw8(903, ue6.L0(2131748610), null, ue6.L0(2131746785), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var128 = new xw8(904, ue6.L0(2131748601), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8Var128.h = "tg://settings/power-saving/emoji";
        xw8 xw8Var129 = new xw8(905, ue6.L0(2131748608), null, ue6.L0(2131746785), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new f99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        return;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        return;
                }
            }
        });
        xw8 xw8Var130 = new xw8(906, ue6.L0(2131748607), null, ue6.L0(2131746785), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var131 = new xw8(907, ue6.L0(2131748610), null, ue6.L0(2131746785), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var132 = new xw8(908, ue6.L0(2131748602), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var132.h = "tg://settings/power-saving/effects";
        xw8 xw8Var133 = new xw8(909, ue6.L0(2131748605), null, ue6.L0(2131746785), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var133.h = "tg://settings/power-saving/background";
        xw8 xw8Var134 = new xw8(910, ue6.L0(2131748593), null, ue6.L0(2131746785), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var135 = new xw8(911, ue6.L0(2131748597), null, ue6.L0(2131746785), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        if (wja.o() >= 1) {
            xw8Var23 = new xw8(326, ue6.L0(2131748604), null, ue6.L0(2131746785), ue6.L0(2131748602), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            xw8Var23 = null;
        }
        xw8 xw8Var136 = new xw8(912, ue6.L0(2131748598), null, ue6.L0(2131746785), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8 xw8Var137 = new xw8(913, ue6.L0(2131748603), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var137.h = "tg://settings/power-saving/call-animations";
        xw8 xw8Var138 = new xw8(214, ue6.L0(2131748606), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var138.h = "tg://settings/power-saving/videos";
        xw8 xw8Var139 = new xw8(213, ue6.L0(2131748609), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var139.h = "tg://settings/power-saving/gifs";
        xw8 xw8Var140 = new xw8(914, ue6.L0(2131748592), ue6.L0(2131746785), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var140.h = "tg://settings/power-saving/transitions";
        xw8 xw8Var141 = new xw8(400, ue6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var141.h = "tg://settings/language";
        xw8 xw8Var142 = new xw8(405, ue6.L0(2131745045), ue6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var142.h = "tg://settings/language/show-button";
        if (fg7.s1(currentAccount).j4.r()) {
            xw8 xw8Var143 = new xw8(406, ue6.L0(2131751315), ue6.L0(2131748800), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
            xw8Var143.h = "tg://settings/language/do-not-translate";
            xw8Var44 = xw8Var143;
        }
        xw8 xw8Var144 = new xw8(402, ue6.L0(2131753971), ue6.L0(2131745197), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var144.h = "tg://settings/ask-question";
        xw8 xw8Var145 = new xw8(403, ue6.L0(2131743885), ue6.L0(2131745197), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var145.h = "tg://settings/faq";
        xw8 xw8Var146 = new xw8(404, ue6.L0(2131746502), ue6.L0(2131745197), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743883, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746500, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        xw8Var146.h = "tg://settings/privacy-policy";
        return new xw8[]{xw8Var24, xw8Var25, xw8Var26, xw8Var27, xw8Var28, xw8Var29, xw8Var30, xw8Var31, xw8Var32, xw8Var33, xw8Var34, xw8Var35, xw8Var36, xw8Var37, xw8Var38, xw8Var39, xw8Var40, xw8Var, xw8Var42, xw8Var43, xw8Var2, xw8Var45, xw8Var46, xw8Var47, xw8Var48, xw8Var49, xw8Var50, xw8Var51, xw8Var52, xw8Var53, xw8Var3, xw8Var4, xw8Var55, xw8Var56, xw8Var57, xw8Var58, xw8Var59, xw8Var60, xw8Var61, xw8Var62, xw8Var63, xw8Var64, xw8Var65, xw8Var66, xw8Var67, xw8Var68, xw8Var69, xw8Var70, xw8Var71, xw8Var72, xw8Var73, xw8Var74, xw8Var75, xw8Var76, xw8Var77, xw8Var78, xw8Var79, xw8Var80, xw8Var81, xw8Var82, xw8Var83, xw8Var84, xw8Var85, xw8Var86, xw8Var87, xw8Var88, xw8Var89, xw8Var90, xw8Var91, xw8Var92, xw8Var93, xw8Var94, xw8Var95, xw8Var96, xw8Var97, xw8Var98, xw8Var99, xw8Var100, xw8Var101, xw8Var102, xw8Var103, xw8Var104, xw8Var105, xw8Var106, xw8Var107, xw8Var108, xw8Var109, xw8Var110, xw8Var111, xw8Var112, xw8Var113, xw8Var6, xw8Var115, xw8Var7, xw8Var117, xw8Var8, xw8Var119, xw8Var120, xw8Var121, xw8Var122, xw8Var5, xw8Var9, xw8Var10, xw8Var11, xw8Var12, xw8Var13, xw8Var14, xw8Var15, xw8Var16, xw8Var17, xw8Var18, xw8Var19, xw8Var20, xw8Var21, xw8Var22, xw8Var124, xw8Var125, xw8Var126, xw8Var127, xw8Var128, xw8Var129, xw8Var130, xw8Var131, xw8Var132, xw8Var133, xw8Var134, xw8Var135, xw8Var23, xw8Var136, xw8Var137, xw8Var138, xw8Var139, xw8Var140, xw8Var141, xw8Var142, xw8Var44, xw8Var144, xw8Var145, xw8Var146};
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(Object obj) {
        ArrayList arrayList = this.w;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        arrayList.add(0, obj);
        if (!this.x) {
            f();
        }
        if (arrayList.size() > 20) {
            nf4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof xw8) {
                ((xw8) obj2).g = i;
            } else if (obj2 instanceof sf7) {
                ((sf7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        fg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = fg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(fg7.s1(i).i2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = ue6.M0(2131743883, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new l45(this, (byte) 22));
        }
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.x = false;
            this.r.clear();
            this.s.clear();
            this.n.clear();
            e eVar = this.e;
            if (eVar instanceof ProfileActivity) {
                try {
                    ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                    ((ProfileActivity) this.e).P.d.setText(ue6.M0(2131745195, null));
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            f();
            return;
        }
        zp3 zp3Var = Utilities.g;
        yr8 yr8Var = new yr8(this, str, (byte) 20);
        this.y = yr8Var;
        zp3Var.d(yr8Var, 300L);
    }

    public final void J() {
        String[] strArr;
        xw8 xw8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            xw8[] xw8VarArr = this.c;
            if (i >= xw8VarArr.length) {
                break;
            }
            xw8 xw8Var2 = xw8VarArr[i];
            if (xw8Var2 != null) {
                hashMap.put(Integer.valueOf(xw8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = fg7.e1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(str));
                    int readInt32 = serializedData.readInt32(false);
                    int readInt322 = serializedData.readInt32(false);
                    if (readInt322 == 0) {
                        String readString = serializedData.readString(false);
                        int readInt323 = serializedData.readInt32(false);
                        if (readInt323 > 0) {
                            strArr = new String[readInt323];
                            for (int i2 = 0; i2 < readInt323; i2++) {
                                strArr[i2] = serializedData.readString(false);
                            }
                        } else {
                            strArr = null;
                        }
                        sf7 sf7Var = new sf7(readString, strArr, serializedData.readString(false));
                        sf7Var.d = readInt32;
                        arrayList.add(sf7Var);
                    } else if (readInt322 == 1 && (xw8Var = (xw8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        xw8Var.g = readInt32;
                        arrayList.add(xw8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new zp7(this, (byte) 10));
    }

    @Override
    public final int b() {
        int size;
        int size2;
        int i = 0;
        if (this.x) {
            size = this.r.size();
            if (!this.s.isEmpty()) {
                size2 = this.s.size();
                i = size2 + 1;
            }
        } else {
            ArrayList arrayList = this.w;
            if (arrayList.isEmpty()) {
                size = 0;
            } else {
                size = arrayList.size() + 1;
            }
            ArrayList arrayList2 = this.d;
            if (!arrayList2.isEmpty()) {
                size2 = arrayList2.size();
                i = size2 + 1;
            }
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        if (this.x) {
            if (i < this.r.size() || i != this.r.size()) {
                return 0;
            }
        } else {
            ArrayList arrayList = this.w;
            if (i == 0) {
                if (!arrayList.isEmpty()) {
                    return 2;
                }
            } else if (arrayList.isEmpty() || i != arrayList.size() + 1) {
                return 0;
            }
        }
        return 1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        xw8 xw8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((li5) view).setText(ue6.M0(2131745187, null));
                    return;
                }
                return;
            }
            ((m85) view).setText(ue6.M0(2131745200, null));
            return;
        }
        cha chaVar = (cha) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                xw8 xw8Var2 = (xw8) arrayList.get(i);
                if (i > 0) {
                    xw8Var = (xw8) this.r.get(i - 1);
                }
                if (xw8Var != null && xw8Var.e == xw8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = xw8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = xw8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                chaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int k = et2.k(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + k);
            String[] strArr2 = ((sf7) this.s.get(k)).b;
            if (k < this.r.size() - 1) {
                z2 = true;
            }
            chaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof xw8) {
                xw8 xw8Var3 = (xw8) obj;
                String str = xw8Var3.a;
                String[] strArr3 = xw8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                chaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof sf7) {
                sf7 sf7Var = (sf7) obj;
                String str2 = sf7Var.a;
                String[] strArr4 = sf7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                chaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int k2 = et2.k(1, i, arrayList2);
        sf7 sf7Var2 = (sf7) this.d.get(k2);
        String str3 = sf7Var2.a;
        String[] strArr5 = sf7Var2.b;
        if (k2 < arrayList2.size() - 1) {
            z2 = true;
        }
        chaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View chaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                chaVar = new li5(context, 16);
            } else {
                chaVar = new m85(context, null);
            }
        } else {
            chaVar = new cha(context);
        }
        chaVar.setLayoutParams(new lc9(-1, -2));
        return new zc9(chaVar);
    }
}
