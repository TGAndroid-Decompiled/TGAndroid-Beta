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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public class y29 extends ai9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public x29[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public d09 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public y29(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (pk7.u1(i).P3() && !znc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && pk7.u1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.U(i)) {
                if (i2 == 1006 && !DictationAsr.s()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static x29[] I(final e eVar) {
        x29 x29Var;
        x29 x29Var2;
        x29 x29Var3;
        x29 x29Var4;
        x29 x29Var5;
        x29 x29Var6;
        x29 x29Var7;
        x29 x29Var8;
        x29 x29Var9;
        x29 x29Var10;
        int i;
        x29 x29Var11;
        int i2;
        x29 x29Var12;
        x29 x29Var13;
        x29 x29Var14;
        x29 x29Var15;
        x29 x29Var16;
        x29 x29Var17;
        x29 x29Var18;
        x29 x29Var19;
        x29 x29Var20;
        x29 x29Var21;
        x29 x29Var22;
        x29 x29Var23;
        final int currentAccount = eVar.getCurrentAccount();
        x29 x29Var24 = new x29(500, wi6.L0(2131751220), 0, new d09(eVar, eVar.getResourceProvider(), (byte) 7));
        x29 x29Var25 = new x29(501, wi6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var25.h = "tg://settings/edit/change-number";
        x29 x29Var26 = new x29(502, wi6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var26.h = "tg://settings/edit/add-account";
        x29 x29Var27 = new x29(1, wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var27.h = "tg://settings/notifications";
        x29 x29Var28 = new x29(2, wi6.L0(2131747471), wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var28.h = "tg://settings/notifications/private-chats";
        x29 x29Var29 = new x29(3, wi6.L0(2131747500), wi6.L0(2131747515), 2131232276, new hh0(eVar, (byte) 11));
        x29Var29.h = "tg://settings/notifications/groups";
        x29 x29Var30 = new x29(4, wi6.L0(2131747514), wi6.L0(2131747515), 2131232276, new hh0(eVar, (byte) 23));
        x29Var30.h = "tg://settings/notifications/channels";
        x29 x29Var31 = new x29(5, wi6.L0(2131742752), "callsSectionRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var32 = new x29(6, wi6.L0(2131753719), "badgeNumberSection", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var33 = new x29(7, wi6.L0(2131748891), "inappSectionRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var34 = new x29(8, wi6.L0(2131751746), "contactJoinedRow", wi6.L0(2131747515), 2131232276, new hh0(eVar, (byte) 28));
        x29Var34.h = "tg://settings/notifications/new-contacts";
        x29 x29Var35 = new x29(9, wi6.L0(2131746820), "pinnedMessageRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var35.h = "tg://settings/notifications/pinned-messages";
        x29 x29Var36 = new x29(10, wi6.L0(2131745701), "resetNotificationsRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var36.h = "tg://settings/notifications/reset";
        x29 x29Var37 = new x29(11, wi6.L0(2131747469), "notificationsServiceRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29 x29Var38 = new x29(12, wi6.L0(2131747468), "notificationsServiceConnectionRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29 x29Var39 = new x29(13, wi6.L0(2131745865), "repeatRow", wi6.L0(2131747515), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29 x29Var40 = new x29(100, wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var40.h = "tg://settings/privacy";
        x29 x29Var41 = new x29(109, wi6.L0(2131743415), wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var41.h = "tg://settings/privacy/2sv";
        x29 x29Var42 = new x29(124, wi6.L0(2131753836), wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (znc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!znc.h(i3).p()) {
                            j41 b0 = j41.b0(eVar2);
                            b0.getClass();
                            i31 i31Var = new i31(b0.X(), null);
                            i31Var.h(2131624346, new String[0]);
                            String M0 = wi6.M0(2131746349, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new g41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            i31Var.b.setText(spannableStringBuilder);
                            i31Var.b.setSingleLine(false);
                            i31Var.b.setMaxLines(2);
                            b0.b(i31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        x29Var42.h = "tg://settings/privacy/auto-delete";
        x29 x29Var43 = new x29(108, wi6.L0(2131747250), wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var43.h = "tg://settings/privacy/passcode";
        x29 x29Var44 = null;
        if (hqa.j1) {
            x29Var = x29Var41;
            x29Var2 = new x29(125, wi6.L0(2131751158), "emailLoginRow", wi6.L0(2131746365), 2131232049, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.b0(360928);
                            vf6Var.a0(256);
                            return;
                        case 1:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(360928);
                            vf6Var2.a0(32768);
                            return;
                        case 2:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.a0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(1024);
                            return;
                        case 5:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.a0(2048);
                            return;
                        case 6:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            while (true) {
                                ArrayList arrayList = vf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((pf6) arrayList.get(i3)).f) {
                                        vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                            return;
                        case 13:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 19:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(3);
                            vf6Var7.a0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            iy8 iy8Var = new iy8();
                            iy8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(iy8Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
            x29Var2.h = "tg://settings/privacy/login-email";
        } else {
            x29Var = x29Var41;
            x29Var2 = null;
        }
        x29 x29Var45 = new x29(101, wi6.L0(2131753667), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var45.h = "tg://settings/privacy/blocked";
        x29 x29Var46 = new x29(110, wi6.L0(2131745135), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var46.h = "tg://settings/devices";
        x29 x29Var47 = new x29(105, wi6.L0(2131746384), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var47.h = "tg://settings/privacy/phone-number/";
        x29 x29Var48 = new x29(102, wi6.L0(2131746409), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var48.h = "tg://settings/privacy/last-seen";
        x29 x29Var49 = new x29(103, wi6.L0(2131746371), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var49.h = "tg://settings/privacy/profile-photos";
        x29 x29Var50 = new x29(104, wi6.L0(2131746431), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var50.h = "tg://settings/privacy/forwards";
        x29 x29Var51 = new x29(122, wi6.L0(2131746394), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var51.h = "tg://settings/privacy/calls/p2p";
        x29 x29Var52 = new x29(106, wi6.L0(2131752571), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var52.h = "tg://settings/privacy/calls";
        x29 x29Var53 = new x29(107, wi6.L0(2131746411), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var53.h = "tg://settings/privacy/invites";
        x29 x29Var54 = new x29(123, wi6.L0(2131746352), wi6.L0(2131746365), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (znc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!znc.h(i3).p()) {
                            j41 b0 = j41.b0(eVar2);
                            b0.getClass();
                            i31 i31Var = new i31(b0.X(), null);
                            i31Var.h(2131624346, new String[0]);
                            String M0 = wi6.M0(2131746349, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new g41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            i31Var.b.setText(spannableStringBuilder);
                            i31Var.b.setSingleLine(false);
                            i31Var.b.setMaxLines(2);
                            b0.b(i31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        x29Var54.h = "tg://settings/privacy/voice";
        if (pk7.u1(currentAccount).n4.a1.f()) {
            x29Var3 = x29Var54;
            x29Var4 = new x29(121, wi6.L0(2131754156), "newChatsRow", wi6.L0(2131746365), 2131232049, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 1:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 2:
                            break;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 16:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 19:
                            eVar2.presentFragment(new i81());
                            return;
                        case 20:
                            eVar2.presentFragment(new i81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new i81());
                            return;
                        case 23:
                            eVar2.presentFragment(new i81());
                            return;
                        case 24:
                            eVar2.presentFragment(new qb3());
                            return;
                        case 25:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        default:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                    }
                    while (true) {
                        if (i3 < 4) {
                            if (znc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new cp6(i3));
                    }
                }
            });
            x29Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            x29Var3 = x29Var54;
            x29Var4 = null;
        }
        x29 x29Var55 = new x29(112, wi6.L0(2131751552), "deleteAccountRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var55.h = "tg://settings/privacy/self-destruct";
        x29 x29Var56 = new x29(113, wi6.L0(2131746391), "paymentsClearRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        x29 x29Var57 = new x29(114, wi6.L0(2131742285), wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var57.h = "tg://settings/privacy/active-websites";
        x29 x29Var58 = new x29(115, wi6.L0(2131743773), "contactsDeleteRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        x29 x29Var59 = new x29(116, wi6.L0(2131743775), "contactsSyncRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        x29 x29Var60 = new x29(117, wi6.L0(2131743889), "contactsSuggestRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        x29 x29Var61 = new x29(118, wi6.L0(2131748358), "secretMapRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var61.h = "tg://settings/privacy/data-settings/map-provider";
        x29 x29Var62 = new x29(119, wi6.L0(2131745274), "secretWebpageRow", wi6.L0(2131746365), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var62.h = "tg://settings/privacy/data-settings/link-previews";
        x29 x29Var63 = new x29(120, wi6.L0(2131751411), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var63.h = "tg://settings/devices";
        x29 x29Var64 = new x29(121, wi6.L0(2131743685), "terminateAllSessionsRow", wi6.L0(2131751411), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var64.h = "tg://settings/devices/terminate-sessions";
        x29 x29Var65 = new x29(122, wi6.L0(2131748586), wi6.L0(2131751411), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var65.h = "tg://settings/devices/link-desktop";
        x29 x29Var66 = new x29(200, wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var66.h = "tg://settings/privacy/data-settings";
        x29 x29Var67 = new x29(201, wi6.L0(2131751632), "usageSectionRow", wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var68 = new x29(202, wi6.L0(2131744297), wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var68.h = "tg://settings/data/storage";
        x29 x29Var69 = new x29(203, wi6.L0(2131748732), "keepMediaRow", wi6.L0(2131751633), wi6.L0(2131744297), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var70 = new x29(204, wi6.L0(2131752031), "cacheRow", wi6.L0(2131751633), wi6.L0(2131744297), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var71 = new x29(205, wi6.L0(2131748443), "databaseRow", wi6.L0(2131751633), wi6.L0(2131744297), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var72 = new x29(206, wi6.L0(2131747960), wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var72.h = "tg://settings/data/usage";
        x29 x29Var73 = new x29(207, wi6.L0(2131753753), "mediaDownloadSectionRow", wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var74 = new x29(208, wi6.L0(2131742258), wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var75 = new x29(209, wi6.L0(2131742260), wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var76 = new x29(210, wi6.L0(2131742259), wi6.L0(2131751633), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var77 = new x29(211, wi6.L0(2131745700), "resetDownloadRow", wi6.L0(2131751633), 2131232036, new w29(eVar, (byte) 0));
        x29Var77.h = "tg://settings/data/auto-download/reset";
        x29 x29Var78 = new x29(215, wi6.L0(2131743915), "streamSectionRow", wi6.L0(2131751633), 2131232036, new w29(eVar, (byte) 1));
        x29 x29Var79 = new x29(216, wi6.L0(2131751100), "enableStreamRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 7));
        x29 x29Var80 = new x29(217, wi6.L0(2131752571), "callsSectionRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 8));
        x29 x29Var81 = new x29(218, wi6.L0(2131742702), "useLessDataForCallsRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 9));
        x29Var81.h = "tg://settings/data/use-less-data";
        x29 x29Var82 = new x29(219, wi6.L0(2131742731), "quickRepliesRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 10));
        x29 x29Var83 = new x29(220, wi6.L0(2131746193), wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 12));
        x29Var83.h = "tg://settings/data/proxy";
        x29 x29Var84 = new x29(111, wi6.L0(2131746435), "clearDraftsRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 13));
        x29Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        x29 x29Var85 = new x29(222, wi6.L0(2131745519), "saveToGallerySectionRow", wi6.L0(2131751633), 2131232036, new hh0(eVar, (byte) 14));
        x29 x29Var86 = new x29(223, wi6.L0(2131745509), "saveToGalleryPeerRow", wi6.L0(2131751633), wi6.L0(2131745519), 2131232036, new hh0(eVar, (byte) 15));
        x29Var86.h = "tg://settings/data/save-to-photos/chats";
        x29 x29Var87 = new x29(224, wi6.L0(2131745516), "saveToGalleryGroupsRow", wi6.L0(2131751633), wi6.L0(2131745519), 2131232036, new hh0(eVar, (byte) 16));
        x29Var87.h = "tg://settings/data/save-to-photos/groups";
        x29 x29Var88 = new x29(225, wi6.L0(2131745518), "saveToGalleryChannelsRow", wi6.L0(2131751633), wi6.L0(2131745519), 2131232036, new hh0(eVar, (byte) 18));
        x29Var88.h = "tg://settings/data/save-to-photos/channels";
        x29 x29Var89 = new x29(300, wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 19));
        x29Var89.h = "tg://settings/appearance/themes";
        x29 x29Var90 = new x29(301, wi6.L0(2131743668), "textSizeHeaderRow", wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 20));
        x29Var90.h = "tg://settings/appearance/text-size";
        x29 x29Var91 = new x29(302, wi6.L0(2131752525), wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 21));
        x29Var91.h = "tg://settings/appearance/wallpapers";
        x29 x29Var92 = new x29(303, wi6.L0(2131745122), null, wi6.L0(2131752166), wi6.L0(2131752200), 2131232038, new hh0(eVar, (byte) 22));
        x29 x29Var93 = new x29(304, wi6.L0(2131745697), "resetRow", wi6.L0(2131752166), wi6.L0(2131752200), 2131232038, new hh0(eVar, (byte) 24));
        x29 x29Var94 = new x29(306, wi6.L0(2131751967), "themeHeaderRow", wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 25));
        x29 x29Var95 = new x29(319, wi6.L0(2131752853), null, wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 26));
        x29 x29Var96 = new x29(320, wi6.L0(2131751668), "createNewThemeRow", wi6.L0(2131752166), wi6.L0(2131752853), 2131232038, new hh0(eVar, (byte) 27));
        x29Var96.h = "tg://settings/appearance/themes/create";
        x29 x29Var97 = new x29(321, wi6.L0(2131752815), "bubbleRadiusHeaderRow", wi6.L0(2131752166), 2131232038, new hh0(eVar, (byte) 29));
        x29Var97.h = "tg://settings/appearance/message-corners";
        x29 x29Var98 = new x29(322, wi6.L0(2131752181), "chatListHeaderRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var99 = new x29(323, wi6.L0(2131752178), "swipeGestureHeaderRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var100 = new x29(324, wi6.L0(2131754225), "appIconHeaderRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var100.h = "tg://settings/appearance/app-icon";
        x29 x29Var101 = new x29(305, wi6.L0(2131753770), wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var102 = new x29(328, wi6.L0(2131747846), "nextMediaTapRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var102.h = "tg://settings/appearance/tap-for-next-media";
        x29 x29Var103 = new x29(327, wi6.L0(2131746019), "raiseToListenRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var103.h = "tg://settings/data/raise-to-listen";
        x29 x29Var104 = new x29(310, wi6.L0(2131746017), "raiseToSpeakRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var104.h = "tg://settings/data/raise-to-speak";
        x29 x29Var105 = new x29(326, wi6.L0(2131747025), "pauseOnMediaRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var105.h = "tg://settings/data/pause-music";
        x29 x29Var106 = new x29(325, wi6.L0(2131748101), "bluetoothScoRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var107 = new x29(308, wi6.L0(2131751394), "directShareRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var108 = new x29(311, wi6.L0(2131745216), "sendByEnterRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var109 = new x29(318, wi6.L0(2131751323), "distanceRow", wi6.L0(2131752166), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var110 = new x29(1000, wi6.L0(2131744785), wi6.L0(2131752166), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var111 = new x29(1001, wi6.L0(2131744782), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var112 = new x29(1002, wi6.L0(2131744816), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var113 = new x29(1003, wi6.L0(2131744790), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var114 = new x29(1004, wi6.L0(2131744798), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var115 = new x29(1005, wi6.L0(2131744817), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var116 = new x29(1006, wi6.L0(2131744815), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var117 = new x29(1007, wi6.L0(2131744759), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var118 = new x29(1008, wi6.L0(2131744757), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var119 = new x29(1009, wi6.L0(2131744761), null, wi6.L0(2131752166), wi6.L0(2131744785), 2131232051, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var120 = new x29(600, wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var120.h = "tg://settings/appearance/stickers-and-emoji";
        x29 x29Var121 = new x29(601, wi6.L0(2131743879), "suggestRow", wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var122 = new x29(602, wi6.L0(2131750789), "featuredStickersHeaderRow", wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29 x29Var123 = new x29(603, wi6.L0(2131748348), null, wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var124 = new x29(604, wi6.L0(2131754113), null, wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        x29 x29Var125 = new x29(605, wi6.L0(2131754118), null, wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var126 = new x29(606, wi6.L0(2131748703), "largeEmojiRow", wi6.L0(2131744338), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        x29 x29Var127 = new x29(607, wi6.L0(2131748391), null, wi6.L0(2131746660), wi6.L0(2131748519), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29 x29Var128 = new x29(608, wi6.L0(2131751152), null, wi6.L0(2131744338), 2131231521, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        x29 x29Var129 = new x29(609, wi6.L0(2131743893), "suggestAnimatedEmojiRow", wi6.L0(2131744338), wi6.L0(2131751152), 2131231521, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        x29 x29Var130 = new x29(610, wi6.L0(2131750791), "featuredStickersHeaderRow", wi6.L0(2131744338), wi6.L0(2131751152), 2131231521, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new qb3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (znc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new cp6(i3));
                }
            }
        });
        x29 x29Var131 = new x29(611, wi6.L0(2131751306), null, wi6.L0(2131744338), 2131232052, new w29(eVar, (byte) 2));
        x29Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        x29 x29Var132 = new x29(700, wi6.L0(2131750647), null, 2131232040, new hh0(eVar, (byte) 17));
        x29Var132.h = "tg://settings/folders";
        x29 x29Var133 = new x29(701, wi6.L0(2131751672), "createFilterRow", wi6.L0(2131750647), 2131232040, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        nu9.o(0, eVar2);
                        return;
                    case 3:
                        nu9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 15:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 16:
                        eVar2.presentFragment(new m0b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        m0b m0bVar = new m0b();
                        m0bVar.w = (byte) 6;
                        m0bVar.h0();
                        eVar2.presentFragment(m0bVar);
                        return;
                    case 19:
                        m0b m0bVar2 = new m0b();
                        m0bVar2.w = (byte) 2;
                        m0bVar2.h0();
                        eVar2.presentFragment(m0bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        m0b m0bVar3 = new m0b();
                        m0bVar3.w = (byte) 1;
                        m0bVar3.h0();
                        eVar2.presentFragment(m0bVar3);
                        return;
                    case 22:
                        m0b m0bVar4 = new m0b();
                        m0bVar4.w = (byte) 4;
                        m0bVar4.h0();
                        eVar2.presentFragment(m0bVar4);
                        return;
                    case 23:
                        m0b m0bVar5 = new m0b();
                        m0bVar5.w = (byte) 3;
                        m0bVar5.h0();
                        eVar2.presentFragment(m0bVar5);
                        return;
                    case 24:
                        m0b m0bVar6 = new m0b();
                        m0bVar6.w = (byte) 10;
                        m0bVar6.h0();
                        eVar2.presentFragment(m0bVar6);
                        return;
                    case 25:
                        m0b m0bVar7 = new m0b();
                        m0bVar7.w = (byte) 11;
                        m0bVar7.h0();
                        eVar2.presentFragment(m0bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        x29Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            x29Var5 = x29Var133;
            x29Var6 = x29Var124;
            x29Var7 = x29Var126;
            x29Var8 = x29Var128;
            x29Var9 = new x29(800, wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            nu9.o(0, eVar2);
                            return;
                        case 3:
                            nu9.o(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new m0b());
                            return;
                        case 15:
                            eVar2.presentFragment(new m0b());
                            return;
                        case 16:
                            eVar2.presentFragment(new m0b());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            m0b m0bVar = new m0b();
                            m0bVar.w = (byte) 6;
                            m0bVar.h0();
                            eVar2.presentFragment(m0bVar);
                            return;
                        case 19:
                            m0b m0bVar2 = new m0b();
                            m0bVar2.w = (byte) 2;
                            m0bVar2.h0();
                            eVar2.presentFragment(m0bVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            m0b m0bVar3 = new m0b();
                            m0bVar3.w = (byte) 1;
                            m0bVar3.h0();
                            eVar2.presentFragment(m0bVar3);
                            return;
                        case 22:
                            m0b m0bVar4 = new m0b();
                            m0bVar4.w = (byte) 4;
                            m0bVar4.h0();
                            eVar2.presentFragment(m0bVar4);
                            return;
                        case 23:
                            m0b m0bVar5 = new m0b();
                            m0bVar5.w = (byte) 3;
                            m0bVar5.h0();
                            eVar2.presentFragment(m0bVar5);
                            return;
                        case 24:
                            m0b m0bVar6 = new m0b();
                            m0bVar6.w = (byte) 10;
                            m0bVar6.h0();
                            eVar2.presentFragment(m0bVar6);
                            return;
                        case 25:
                            m0b m0bVar7 = new m0b();
                            m0bVar7.w = (byte) 11;
                            m0bVar7.h0();
                            eVar2.presentFragment(m0bVar7);
                            return;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 28:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        default:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                    }
                }
            });
        } else {
            x29Var5 = x29Var133;
            x29Var6 = x29Var124;
            x29Var7 = x29Var126;
            x29Var8 = x29Var128;
            x29Var9 = null;
        }
        if (F(currentAccount, 0)) {
            x29Var10 = new x29(801, wi6.L0(2131746592), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            x29Var11 = new x29(802, wi6.L0(2131746601), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            x29Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            x29Var12 = new x29(803, wi6.L0(2131746558), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            x29Var12 = null;
        }
        if (F(currentAccount, i2)) {
            x29Var13 = new x29(804, wi6.L0(2131746606), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var13 = null;
        }
        if (F(currentAccount, 8)) {
            x29Var14 = new x29(805, wi6.L0(2131746556), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var14 = null;
        }
        if (F(currentAccount, 3)) {
            x29Var15 = new x29(806, wi6.L0(2131746586), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var15 = null;
        }
        if (F(currentAccount, 4)) {
            x29Var16 = new x29(807, wi6.L0(2131746577), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var16 = null;
        }
        if (F(currentAccount, 5)) {
            x29Var17 = new x29(808, wi6.L0(2131746570), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var17 = null;
        }
        if (F(currentAccount, 9)) {
            x29Var18 = new x29(809, wi6.L0(2131746619), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var18 = null;
        }
        if (F(currentAccount, 6)) {
            x29Var19 = new x29(810, wi6.L0(2131746581), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var19 = null;
        }
        if (F(currentAccount, 7)) {
            x29Var20 = new x29(811, wi6.L0(2131746616), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var20 = null;
        }
        if (F(currentAccount, 10)) {
            x29Var21 = new x29(812, wi6.L0(2131746614), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var21 = null;
        }
        if (F(currentAccount, 12)) {
            x29Var22 = new x29(813, wi6.L0(2131746598), wi6.L0(2131743708), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            lv8 lv8Var = new lv8(eVar2, 0, false);
                            lv8Var.B0();
                            eVar2.showDialog(lv8Var);
                            return;
                        case 1:
                            lv8 lv8Var2 = new lv8(eVar2, 11, false);
                            lv8Var2.B0();
                            eVar2.showDialog(lv8Var2);
                            return;
                        case 2:
                            lv8 lv8Var3 = new lv8(eVar2, 1, false);
                            lv8Var3.B0();
                            eVar2.showDialog(lv8Var3);
                            return;
                        case 3:
                            lv8 lv8Var4 = new lv8(eVar2, 2, false);
                            lv8Var4.B0();
                            eVar2.showDialog(lv8Var4);
                            return;
                        case 4:
                            lv8 lv8Var5 = new lv8(eVar2, 8, false);
                            lv8Var5.B0();
                            eVar2.showDialog(lv8Var5);
                            return;
                        case 5:
                            lv8 lv8Var6 = new lv8(eVar2, 3, false);
                            lv8Var6.B0();
                            eVar2.showDialog(lv8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            lv8 lv8Var7 = new lv8(eVar2, 4, false);
                            lv8Var7.B0();
                            eVar2.showDialog(lv8Var7);
                            return;
                        case 8:
                            lv8 lv8Var8 = new lv8(eVar2, 5, false);
                            lv8Var8.B0();
                            eVar2.showDialog(lv8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            lv8 lv8Var9 = new lv8(eVar2, 9, false);
                            lv8Var9.B0();
                            eVar2.showDialog(lv8Var9);
                            return;
                        case 11:
                            lv8 lv8Var10 = new lv8(eVar2, 6, false);
                            lv8Var10.B0();
                            eVar2.showDialog(lv8Var10);
                            return;
                        case 12:
                            lv8 lv8Var11 = new lv8(eVar2, 7, false);
                            lv8Var11.B0();
                            eVar2.showDialog(lv8Var11);
                            return;
                        case 13:
                            lv8 lv8Var12 = new lv8(eVar2, 10, false);
                            lv8Var12.B0();
                            eVar2.showDialog(lv8Var12);
                            return;
                        case 14:
                            lv8 lv8Var13 = new lv8(eVar2, 12, false);
                            lv8Var13.B0();
                            eVar2.showDialog(lv8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new vf6());
                            return;
                        case 16:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.a0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(3);
                            vf6Var2.a0(1);
                            return;
                        case 19:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.b0(3);
                            vf6Var3.a0(2);
                            return;
                        case 20:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.b0(28700);
                            vf6Var5.a0(16388);
                            return;
                        case 23:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            vf6Var6.b0(28700);
                            vf6Var6.a0(8200);
                            return;
                        case 24:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(28700);
                            vf6Var7.a0(4112);
                            return;
                        case 25:
                            vf6 vf6Var8 = new vf6();
                            eVar2.presentFragment(vf6Var8);
                            vf6Var8.a0(360928);
                            return;
                        case 26:
                            vf6 vf6Var9 = new vf6();
                            eVar2.presentFragment(vf6Var9);
                            vf6Var9.b0(360928);
                            vf6Var9.a0(32);
                            return;
                        case 27:
                            vf6 vf6Var10 = new vf6();
                            eVar2.presentFragment(vf6Var10);
                            vf6Var10.b0(360928);
                            vf6Var10.a0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            vf6 vf6Var11 = new vf6();
                            eVar2.presentFragment(vf6Var11);
                            vf6Var11.b0(360928);
                            vf6Var11.a0(128);
                            return;
                    }
                }
            });
        } else {
            x29Var22 = null;
        }
        x29 x29Var134 = new x29(900, wi6.L0(2131746660), null, 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var134.h = "tg://settings/power-saving";
        x29 x29Var135 = new x29(901, wi6.L0(2131748519), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var135.h = "tg://settings/power-saving/stickers";
        x29 x29Var136 = new x29(902, wi6.L0(2131748531), null, wi6.L0(2131746660), wi6.L0(2131748519), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var137 = new x29(903, wi6.L0(2131748533), null, wi6.L0(2131746660), wi6.L0(2131748519), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var138 = new x29(904, wi6.L0(2131748524), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var138.h = "tg://settings/power-saving/emoji";
        x29 x29Var139 = new x29(905, wi6.L0(2131748531), null, wi6.L0(2131746660), wi6.L0(2131748524), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var140 = new x29(906, wi6.L0(2131748530), null, wi6.L0(2131746660), wi6.L0(2131748524), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var141 = new x29(907, wi6.L0(2131748533), null, wi6.L0(2131746660), wi6.L0(2131748524), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var142 = new x29(908, wi6.L0(2131748525), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var142.h = "tg://settings/power-saving/effects";
        x29 x29Var143 = new x29(909, wi6.L0(2131748528), null, wi6.L0(2131746660), wi6.L0(2131748525), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29Var143.h = "tg://settings/power-saving/background";
        x29 x29Var144 = new x29(910, wi6.L0(2131748516), null, wi6.L0(2131746660), wi6.L0(2131748525), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        x29 x29Var145 = new x29(911, wi6.L0(2131748520), null, wi6.L0(2131746660), wi6.L0(2131748525), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        lv8 lv8Var = new lv8(eVar2, 0, false);
                        lv8Var.B0();
                        eVar2.showDialog(lv8Var);
                        return;
                    case 1:
                        lv8 lv8Var2 = new lv8(eVar2, 11, false);
                        lv8Var2.B0();
                        eVar2.showDialog(lv8Var2);
                        return;
                    case 2:
                        lv8 lv8Var3 = new lv8(eVar2, 1, false);
                        lv8Var3.B0();
                        eVar2.showDialog(lv8Var3);
                        return;
                    case 3:
                        lv8 lv8Var4 = new lv8(eVar2, 2, false);
                        lv8Var4.B0();
                        eVar2.showDialog(lv8Var4);
                        return;
                    case 4:
                        lv8 lv8Var5 = new lv8(eVar2, 8, false);
                        lv8Var5.B0();
                        eVar2.showDialog(lv8Var5);
                        return;
                    case 5:
                        lv8 lv8Var6 = new lv8(eVar2, 3, false);
                        lv8Var6.B0();
                        eVar2.showDialog(lv8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        lv8 lv8Var7 = new lv8(eVar2, 4, false);
                        lv8Var7.B0();
                        eVar2.showDialog(lv8Var7);
                        return;
                    case 8:
                        lv8 lv8Var8 = new lv8(eVar2, 5, false);
                        lv8Var8.B0();
                        eVar2.showDialog(lv8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        lv8 lv8Var9 = new lv8(eVar2, 9, false);
                        lv8Var9.B0();
                        eVar2.showDialog(lv8Var9);
                        return;
                    case 11:
                        lv8 lv8Var10 = new lv8(eVar2, 6, false);
                        lv8Var10.B0();
                        eVar2.showDialog(lv8Var10);
                        return;
                    case 12:
                        lv8 lv8Var11 = new lv8(eVar2, 7, false);
                        lv8Var11.B0();
                        eVar2.showDialog(lv8Var11);
                        return;
                    case 13:
                        lv8 lv8Var12 = new lv8(eVar2, 10, false);
                        lv8Var12.B0();
                        eVar2.showDialog(lv8Var12);
                        return;
                    case 14:
                        lv8 lv8Var13 = new lv8(eVar2, 12, false);
                        lv8Var13.B0();
                        eVar2.showDialog(lv8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new vf6());
                        return;
                    case 16:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.a0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(3);
                        vf6Var2.a0(1);
                        return;
                    case 19:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.b0(3);
                        vf6Var3.a0(2);
                        return;
                    case 20:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.b0(28700);
                        vf6Var5.a0(16388);
                        return;
                    case 23:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        vf6Var6.b0(28700);
                        vf6Var6.a0(8200);
                        return;
                    case 24:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(28700);
                        vf6Var7.a0(4112);
                        return;
                    case 25:
                        vf6 vf6Var8 = new vf6();
                        eVar2.presentFragment(vf6Var8);
                        vf6Var8.a0(360928);
                        return;
                    case 26:
                        vf6 vf6Var9 = new vf6();
                        eVar2.presentFragment(vf6Var9);
                        vf6Var9.b0(360928);
                        vf6Var9.a0(32);
                        return;
                    case 27:
                        vf6 vf6Var10 = new vf6();
                        eVar2.presentFragment(vf6Var10);
                        vf6Var10.b0(360928);
                        vf6Var10.a0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        vf6 vf6Var11 = new vf6();
                        eVar2.presentFragment(vf6Var11);
                        vf6Var11.b0(360928);
                        vf6Var11.a0(128);
                        return;
                }
            }
        });
        if (hqa.e()) {
            x29Var23 = new x29(326, wi6.L0(2131748527), null, wi6.L0(2131746660), wi6.L0(2131748525), 2131232032, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.b0(360928);
                            vf6Var.a0(256);
                            return;
                        case 1:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(360928);
                            vf6Var2.a0(32768);
                            return;
                        case 2:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.a0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(1024);
                            return;
                        case 5:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.a0(2048);
                            return;
                        case 6:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            while (true) {
                                ArrayList arrayList = vf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((pf6) arrayList.get(i3)).f) {
                                        vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                            return;
                        case 13:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 19:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(3);
                            vf6Var7.a0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            iy8 iy8Var = new iy8();
                            iy8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(iy8Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
        } else {
            x29Var23 = null;
        }
        x29 x29Var146 = new x29(912, wi6.L0(2131748521), null, wi6.L0(2131746660), wi6.L0(2131748525), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29 x29Var147 = new x29(913, wi6.L0(2131748526), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var147.h = "tg://settings/power-saving/call-animations";
        x29 x29Var148 = new x29(214, wi6.L0(2131748529), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var148.h = "tg://settings/power-saving/videos";
        x29 x29Var149 = new x29(213, wi6.L0(2131748532), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var149.h = "tg://settings/power-saving/gifs";
        x29 x29Var150 = new x29(914, wi6.L0(2131748515), wi6.L0(2131746660), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var150.h = "tg://settings/power-saving/transitions";
        x29 x29Var151 = new x29(400, wi6.L0(2131748726), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var151.h = "tg://settings/language";
        x29 x29Var152 = new x29(405, wi6.L0(2131744911), wi6.L0(2131748726), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var152.h = "tg://settings/language/show-button";
        if (pk7.u1(currentAccount).l4.s()) {
            x29 x29Var153 = new x29(406, wi6.L0(2131751314), wi6.L0(2131748726), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            vf6 vf6Var = new vf6();
                            eVar2.presentFragment(vf6Var);
                            vf6Var.b0(360928);
                            vf6Var.a0(256);
                            return;
                        case 1:
                            vf6 vf6Var2 = new vf6();
                            eVar2.presentFragment(vf6Var2);
                            vf6Var2.b0(360928);
                            vf6Var2.a0(32768);
                            return;
                        case 2:
                            vf6 vf6Var3 = new vf6();
                            eVar2.presentFragment(vf6Var3);
                            vf6Var3.a0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            vf6 vf6Var4 = new vf6();
                            eVar2.presentFragment(vf6Var4);
                            vf6Var4.a0(1024);
                            return;
                        case 5:
                            vf6 vf6Var5 = new vf6();
                            eVar2.presentFragment(vf6Var5);
                            vf6Var5.a0(2048);
                            return;
                        case 6:
                            vf6 vf6Var6 = new vf6();
                            eVar2.presentFragment(vf6Var6);
                            while (true) {
                                ArrayList arrayList = vf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((pf6) arrayList.get(i3)).f) {
                                        vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                            return;
                        case 13:
                            s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 19:
                            vf6 vf6Var7 = new vf6();
                            eVar2.presentFragment(vf6Var7);
                            vf6Var7.b0(3);
                            vf6Var7.a0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            iy8 iy8Var = new iy8();
                            iy8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(iy8Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
            x29Var153.h = "tg://settings/language/do-not-translate";
            x29Var44 = x29Var153;
        }
        x29 x29Var154 = new x29(402, wi6.L0(2131753971), wi6.L0(2131745063), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var154.h = "tg://settings/ask-question";
        x29 x29Var155 = new x29(403, wi6.L0(2131743719), wi6.L0(2131745063), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var155.h = "tg://settings/faq";
        x29 x29Var156 = new x29(404, wi6.L0(2131746377), wi6.L0(2131745063), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        vf6 vf6Var = new vf6();
                        eVar2.presentFragment(vf6Var);
                        vf6Var.b0(360928);
                        vf6Var.a0(256);
                        return;
                    case 1:
                        vf6 vf6Var2 = new vf6();
                        eVar2.presentFragment(vf6Var2);
                        vf6Var2.b0(360928);
                        vf6Var2.a0(32768);
                        return;
                    case 2:
                        vf6 vf6Var3 = new vf6();
                        eVar2.presentFragment(vf6Var3);
                        vf6Var3.a0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        vf6 vf6Var4 = new vf6();
                        eVar2.presentFragment(vf6Var4);
                        vf6Var4.a0(1024);
                        return;
                    case 5:
                        vf6 vf6Var5 = new vf6();
                        eVar2.presentFragment(vf6Var5);
                        vf6Var5.a0(2048);
                        return;
                    case 6:
                        vf6 vf6Var6 = new vf6();
                        eVar2.presentFragment(vf6Var6);
                        while (true) {
                            ArrayList arrayList = vf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((pf6) arrayList.get(i3)).f) {
                                    vf6Var6.b.k1(new qh(vf6Var6, i3, (byte) 9));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131743717, null));
                        return;
                    case 13:
                        s11.u(eVar2.getParentActivity(), wi6.M0(2131746375, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 19:
                        vf6 vf6Var7 = new vf6();
                        eVar2.presentFragment(vf6Var7);
                        vf6Var7.b0(3);
                        vf6Var7.a0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        iy8 iy8Var = new iy8();
                        iy8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(iy8Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        x29Var156.h = "tg://settings/privacy-policy";
        return new x29[]{x29Var24, x29Var25, x29Var26, x29Var27, x29Var28, x29Var29, x29Var30, x29Var31, x29Var32, x29Var33, x29Var34, x29Var35, x29Var36, x29Var37, x29Var38, x29Var39, x29Var40, x29Var, x29Var42, x29Var43, x29Var2, x29Var45, x29Var46, x29Var47, x29Var48, x29Var49, x29Var50, x29Var51, x29Var52, x29Var53, x29Var3, x29Var4, x29Var55, x29Var56, x29Var57, x29Var58, x29Var59, x29Var60, x29Var61, x29Var62, x29Var63, x29Var64, x29Var65, x29Var66, x29Var67, x29Var68, x29Var69, x29Var70, x29Var71, x29Var72, x29Var73, x29Var74, x29Var75, x29Var76, x29Var77, x29Var78, x29Var79, x29Var80, x29Var81, x29Var82, x29Var83, x29Var84, x29Var85, x29Var86, x29Var87, x29Var88, x29Var89, x29Var90, x29Var91, x29Var92, x29Var93, x29Var94, x29Var95, x29Var96, x29Var97, x29Var98, x29Var99, x29Var100, x29Var101, x29Var102, x29Var103, x29Var104, x29Var105, x29Var106, x29Var107, x29Var108, x29Var109, x29Var110, x29Var111, x29Var112, x29Var113, x29Var114, x29Var115, x29Var116, x29Var117, x29Var118, x29Var119, x29Var120, x29Var121, x29Var122, x29Var123, x29Var6, x29Var125, x29Var7, x29Var127, x29Var8, x29Var129, x29Var130, x29Var131, x29Var132, x29Var5, x29Var9, x29Var10, x29Var11, x29Var12, x29Var13, x29Var14, x29Var15, x29Var16, x29Var17, x29Var18, x29Var19, x29Var20, x29Var21, x29Var22, x29Var134, x29Var135, x29Var136, x29Var137, x29Var138, x29Var139, x29Var140, x29Var141, x29Var142, x29Var143, x29Var144, x29Var145, x29Var23, x29Var146, x29Var147, x29Var148, x29Var149, x29Var150, x29Var151, x29Var152, x29Var44, x29Var154, x29Var155, x29Var156};
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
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
            ho4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof x29) {
                ((x29) obj2).g = i;
            } else if (obj2 instanceof ck7) {
                ((ck7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        pk7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = pk7.u1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(pk7.u1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
            tLMethod_messages_getWebPage.url = wi6.M0(2131743717, null);
            tLMethod_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWebPage, new ef5(this, (byte) 21));
        }
    }

    public final void J(String str) {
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
                    ((ProfileActivity) eVar).P.b.getImageReceiver().u0(false);
                    ((ProfileActivity) this.e).P.d.setText(wi6.M0(2131745061, null));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            f();
            return;
        }
        wr3 wr3Var = Utilities.g;
        d09 d09Var = new d09(this, str, (byte) 9);
        this.y = d09Var;
        wr3Var.c(d09Var, 300L);
    }

    public final void K() {
        String[] strArr;
        x29 x29Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            x29[] x29VarArr = this.c;
            if (i >= x29VarArr.length) {
                break;
            }
            x29 x29Var2 = x29VarArr[i];
            if (x29Var2 != null) {
                hashMap.put(Integer.valueOf(x29Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = pk7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ck7 ck7Var = new ck7(readString, strArr, serializedData.readString(false));
                        ck7Var.d = readInt32;
                        arrayList.add(ck7Var);
                    } else if (readInt322 == 1 && (x29Var = (x29) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, x29Var.f)) {
                        x29Var.g = readInt32;
                        arrayList.add(x29Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new wt7(this, (byte) 11));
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        x29 x29Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((jm5) view).setText(wi6.M0(2131745053, null));
                    return;
                }
                return;
            }
            ((ec5) view).setText(wi6.M0(2131745066, null));
            return;
        }
        mna mnaVar = (mna) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                x29 x29Var2 = (x29) arrayList.get(i);
                if (i > 0) {
                    x29Var = (x29) this.r.get(i - 1);
                }
                if (x29Var != null && x29Var.e == x29Var2.e) {
                    i2 = 0;
                } else {
                    i2 = x29Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = x29Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                mnaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int i4 = xu2.i(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + i4);
            String[] strArr2 = ((ck7) this.s.get(i4)).b;
            if (i4 < this.r.size() - 1) {
                z2 = true;
            }
            mnaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof x29) {
                x29 x29Var3 = (x29) obj;
                String str = x29Var3.a;
                String[] strArr3 = x29Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                mnaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof ck7) {
                ck7 ck7Var = (ck7) obj;
                String str2 = ck7Var.a;
                String[] strArr4 = ck7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                mnaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int i5 = xu2.i(1, i, arrayList2);
        ck7 ck7Var2 = (ck7) this.d.get(i5);
        String str3 = ck7Var2.a;
        String[] strArr5 = ck7Var2.b;
        if (i5 < arrayList2.size() - 1) {
            z2 = true;
        }
        mnaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View mnaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                mnaVar = new jm5(context, 16);
            } else {
                mnaVar = new ec5(context, null);
            }
        } else {
            mnaVar = new mna(context);
        }
        mnaVar.setLayoutParams(new oi9(-1, -2));
        return new cj9(mnaVar);
    }
}
