package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class wgc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wgc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        vtb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        s47 s47Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                xgc xgcVar = (xgc) this.c;
                boolean z3 = this.b;
                if (xgcVar.b) {
                    synchronized (xgcVar.a) {
                        try {
                            SharedPreferences.Editor edit = xgcVar.j().edit();
                            if (xgcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", xgc.t0);
                            }
                            edit.putBoolean("registeredForPush", xgcVar.d);
                            edit.putInt("lastSendMessageId", xgcVar.e);
                            edit.putInt("contactsSavedCount", xgcVar.h);
                            edit.putInt("lastBroadcastId", xgcVar.f);
                            edit.putInt("lastContactsSyncTime", xgcVar.r);
                            edit.putInt("lastHintsSyncTime", xgcVar.s);
                            edit.putBoolean("draftsLoaded", xgcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", xgcVar.x);
                            edit.putInt("ratingLoadTime", xgcVar.E);
                            edit.putInt("botRatingLoadTime", xgcVar.F);
                            edit.putInt("botGuestRatingLoadTime", xgcVar.G);
                            edit.putInt("webappRatingLoadTime", xgcVar.H);
                            edit.putBoolean("contactsReimported", xgcVar.I);
                            edit.putInt("loginTime", xgcVar.Z);
                            edit.putBoolean("syncContacts", xgcVar.V);
                            edit.putBoolean("showCallsTab", xgcVar.X);
                            edit.putBoolean("suggestContacts", xgcVar.W);
                            edit.putBoolean("hasSecureData", xgcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", xgcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", xgcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", xgcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", xgcVar.J);
                            edit.putInt("sharingMyLocationUntil", xgcVar.R);
                            edit.putInt("lastMyLocationShareTime", xgcVar.S);
                            edit.putBoolean("filtersLoaded", xgcVar.Q);
                            edit.putString("premiumGiftsStickerPack", xgcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", xgcVar.g0);
                            edit.putString("genericAnimationsStickerPack", xgcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", xgcVar.i0);
                            edit.putInt("6migrateOffsetId", xgcVar.K);
                            if (xgcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", xgcVar.L);
                                edit.putLong("6migrateOffsetUserId", xgcVar.M);
                                edit.putLong("6migrateOffsetChatId", xgcVar.N);
                                edit.putLong("6migrateOffsetChannelId", xgcVar.O);
                                edit.putLong("6migrateOffsetAccess", xgcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = xgcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    xgcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            lka.x();
                            if (xgcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                xgcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (xgcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    xgcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z4 = this.b;
                b1Var.H2 = null;
                b1Var.F2 = z4;
                if (z4) {
                    b1Var.G2 = SystemClock.uptimeMillis();
                }
                b1Var.x2.setLoading(z4);
                return;
            case 2:
                r7 r7Var = (r7) this.c;
                boolean z5 = this.b;
                r7Var.M = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.U(null, null);
                r7Var.r0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = gic.a;
                t84 t84Var = ((o84) ((l40) ((aj2) this.c).c)).a;
                if (t84Var.d0 != z6) {
                    t84Var.d0 = z6;
                    t84Var.m.e(23, new l84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                ds0 ds0Var = (ds0) this.c;
                boolean z7 = this.b;
                pla plaVar = ds0Var.a0;
                if (z7) {
                    new gs0(plaVar.a, of6.M0(2131746407, null), new jg2(plaVar, (byte) 8)).show();
                    return;
                } else {
                    plaVar.b(ds0Var.a.E);
                    return;
                }
            case 5:
                ux0 ux0Var = (ux0) this.c;
                boolean z8 = this.b;
                sx0 sx0Var = ux0Var.F;
                mx0 mx0Var = ux0Var.E;
                if (mx0Var.getWebView() != null) {
                    mx0Var.getWebView().animate().cancel();
                    mx0Var.getWebView().animate().alpha(0.0f).start();
                }
                sx0Var.setLoadProgress(0.0f);
                sx0Var.setAlpha(1.0f);
                sx0Var.setVisibility(0);
                if (!z8) {
                    user = yg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J));
                }
                mx0Var.setBotUser(user);
                if (!z8) {
                    mx0Var.p(ux0Var.I, ux0Var.J);
                }
                ds7.f(mx0Var.N).d(new zu0(mx0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                v01 v01Var = ((e11) this.c).d;
                boolean z10 = !z9;
                v01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                v01Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753014;
                } else {
                    i = 2131748135;
                }
                k11.u(context, of6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                vkb vkbVar = ((mu1) this.c).b.s1;
                if (vkbVar != null && z11) {
                    vkbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                da2 da2Var = (da2) this.c;
                if (this.b) {
                    ((ha2) da2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ua2 ua2Var = (ua2) this.c;
                ua2Var.x0.autotranslation = this.b;
                ua2Var.getMessagesController().Z3(ua2Var.x0, false);
                return;
            case 12:
                eg2 eg2Var = (eg2) this.c;
                boolean z12 = this.b;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var != null && cg2Var.d != null && !eg2Var.I) {
                    eg2Var.J0(z12, true);
                    if (eg2Var.B1 != null) {
                        eg2Var.E1 = true;
                        if (!eg2Var.E0()) {
                            wallPaper = eg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        h14 h14Var = eg2Var.B1.a;
                        boolean z13 = h14Var.a;
                        zv1 zv1Var = eg2Var.n1;
                        if (z13) {
                            zv1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            zv1Var.q(h14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (ol.P1() && (y0 = eg2.y0(z12)) != null && y0 != wtb.I) {
                        if (z12 == eg2Var.p1) {
                            z2 = false;
                        }
                        eg2Var.Y1 = z2;
                        eg2Var.N0(y0);
                    }
                    if (cg2Var.d != null) {
                        while (i3 < cg2Var.d.size()) {
                            ((dg2) cg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        cg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((vq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                rl3 rl3Var = (rl3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = rl3Var.getParentActivity();
                if (z14) {
                    j = rl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                qj.I(parentActivity, j, new vk3(rl3Var), rl3Var.getResourceProvider());
                return;
            case 16:
                a14 a14Var = (a14) this.c;
                if (!this.b) {
                    a14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                pe4 pe4Var = (pe4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : pe4Var.h.entrySet()) {
                    fg4 fg4Var = (fg4) entry.getValue();
                    if (fg4Var.m == 1) {
                        Utilities.d.c(new wgc((byte) 18, fg4Var, z15));
                        ol.d3(new bg4(fg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : pe4Var.n.entrySet()) {
                    fg4 fg4Var2 = (fg4) entry2.getValue();
                    if (fg4Var2.m == 1) {
                        Utilities.d.c(new wgc((byte) 18, fg4Var2, z15));
                        ol.d3(new bg4(fg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                fg4 fg4Var3 = (fg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = fg4Var3.p;
                if (fg4Var3.i != z16) {
                    fg4Var3.i = z16;
                    if (d21.a) {
                        ue4.b("network changed to slow = " + fg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(fg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    fg4Var3.b();
                    fg4Var3.b = false;
                    fg4Var3.c = false;
                    fg4Var3.k = 0;
                    fg4Var3.r = 0;
                    fg4Var3.v = 0L;
                    fg4Var3.w = 0L;
                    fg4Var3.x = 0;
                    fg4Var3.y = null;
                    fg4Var3.z = null;
                    fg4Var3.A = null;
                    fg4Var3.K = 0;
                    Arrays.fill(fg4Var3.g, 0);
                    fg4Var3.N = 0;
                    fg4Var3.P = false;
                    fg4Var3.Q.clear();
                    fg4Var3.d++;
                    if (fg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        fg4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                ch4 ch4Var = (ch4) this.c;
                ch4Var.c0(ch4Var.P, this.b);
                return;
            case 20:
                hq4 hq4Var = (hq4) this.c;
                hq4Var.U0(hq4Var.p2, this.b);
                return;
            case 21:
                nw4 nw4Var = (nw4) this.c;
                if (!this.b) {
                    nw4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                ni5 ni5Var = (ni5) this.c;
                if (!this.b) {
                    ni5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                dl3 dl3Var = ((xd6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                dl3Var.setVisibility(i2);
                return;
            case 24:
                ug6 ug6Var = (ug6) this.c;
                if (!this.b) {
                    ug6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                ih6 ih6Var = (ih6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    ih6Var.L = Boolean.FALSE;
                }
                if (!ih6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((no3) a.i()).getLastLocation(new bh6(ih6Var, (byte) 0));
                            ((no3) a.i()).requestLocationUpdates(ih6Var.O, ih6Var.r);
                            return;
                        } catch (Throwable th) {
                            ue4.g(th, true);
                            return;
                        }
                    }
                    ih6Var.p();
                    return;
                }
                return;
            case 26:
                rl6 rl6Var = (rl6) this.c;
                if (!this.b) {
                    rl6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                b57 b57Var = (b57) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = b57Var.c;
                boolean isEmpty = TextUtils.isEmpty(b57Var.t);
                String str2 = b57Var.t;
                b57Var.w = true;
                b57Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) z00.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    s47Var = new s47(b57Var, (byte) 1);
                }
                s47 s47Var2 = s47Var;
                if (isEmpty) {
                    ol.e3(s47Var2, 300L);
                }
                r47 r47Var = b57Var.i;
                long j2 = b57Var.j;
                LongSparseArray longSparseArray = b57Var.d;
                t47 t47Var = new t47(b57Var, isEmpty, s47Var2, str2, z);
                r47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = yg7.s1(r47Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = r47Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                b57Var.v = r47Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new pt0(r47Var, tL_chatInviteImporter, isEmpty2, j2, t47Var, (byte) 2));
                return;
            default:
                yg7 yg7Var = (yg7) this.c;
                boolean z20 = this.b;
                yg7Var.H0 = null;
                yg7Var.I0.clear();
                yg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    yg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
