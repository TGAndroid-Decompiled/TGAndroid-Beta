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
public final class xgc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public xgc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        wtb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        t47 t47Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ygc ygcVar = (ygc) this.c;
                boolean z3 = this.b;
                if (ygcVar.b) {
                    synchronized (ygcVar.a) {
                        try {
                            SharedPreferences.Editor edit = ygcVar.j().edit();
                            if (ygcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", ygc.t0);
                            }
                            edit.putBoolean("registeredForPush", ygcVar.d);
                            edit.putInt("lastSendMessageId", ygcVar.e);
                            edit.putInt("contactsSavedCount", ygcVar.h);
                            edit.putInt("lastBroadcastId", ygcVar.f);
                            edit.putInt("lastContactsSyncTime", ygcVar.r);
                            edit.putInt("lastHintsSyncTime", ygcVar.s);
                            edit.putBoolean("draftsLoaded", ygcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", ygcVar.x);
                            edit.putInt("ratingLoadTime", ygcVar.E);
                            edit.putInt("botRatingLoadTime", ygcVar.F);
                            edit.putInt("botGuestRatingLoadTime", ygcVar.G);
                            edit.putInt("webappRatingLoadTime", ygcVar.H);
                            edit.putBoolean("contactsReimported", ygcVar.I);
                            edit.putInt("loginTime", ygcVar.Z);
                            edit.putBoolean("syncContacts", ygcVar.V);
                            edit.putBoolean("showCallsTab", ygcVar.X);
                            edit.putBoolean("suggestContacts", ygcVar.W);
                            edit.putBoolean("hasSecureData", ygcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", ygcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", ygcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", ygcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", ygcVar.J);
                            edit.putInt("sharingMyLocationUntil", ygcVar.R);
                            edit.putInt("lastMyLocationShareTime", ygcVar.S);
                            edit.putBoolean("filtersLoaded", ygcVar.Q);
                            edit.putString("premiumGiftsStickerPack", ygcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", ygcVar.g0);
                            edit.putString("genericAnimationsStickerPack", ygcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", ygcVar.i0);
                            edit.putInt("6migrateOffsetId", ygcVar.K);
                            if (ygcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", ygcVar.L);
                                edit.putLong("6migrateOffsetUserId", ygcVar.M);
                                edit.putLong("6migrateOffsetChatId", ygcVar.N);
                                edit.putLong("6migrateOffsetChannelId", ygcVar.O);
                                edit.putLong("6migrateOffsetAccess", ygcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = ygcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    ygcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            mka.x();
                            if (ygcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                ygcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (ygcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    ygcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ve4.g(e, true);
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
                String str = hic.a;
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
                qla qlaVar = ds0Var.a0;
                if (z7) {
                    new gs0(qlaVar.a, pf6.M0(2131746407, null), new jg2(qlaVar, (byte) 8)).show();
                    return;
                } else {
                    qlaVar.b(ds0Var.a.E);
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
                    user = zg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J));
                }
                mx0Var.setBotUser(user);
                if (!z8) {
                    mx0Var.p(ux0Var.I, ux0Var.J);
                }
                es7.f(mx0Var.N).d(new zu0(mx0Var, (byte) 1));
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
                k11.u(context, pf6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                wkb wkbVar = ((mu1) this.c).b.s1;
                if (wkbVar != null && z11) {
                    wkbVar.setVisibility(8);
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
                    if (ol.P1() && (y0 = eg2.y0(z12)) != null && y0 != xtb.I) {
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
                qe4 qe4Var = (qe4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : qe4Var.h.entrySet()) {
                    gg4 gg4Var = (gg4) entry.getValue();
                    if (gg4Var.m == 1) {
                        Utilities.d.c(new xgc((byte) 18, gg4Var, z15));
                        ol.d3(new cg4(gg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : qe4Var.n.entrySet()) {
                    gg4 gg4Var2 = (gg4) entry2.getValue();
                    if (gg4Var2.m == 1) {
                        Utilities.d.c(new xgc((byte) 18, gg4Var2, z15));
                        ol.d3(new cg4(gg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                gg4 gg4Var3 = (gg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = gg4Var3.p;
                if (gg4Var3.i != z16) {
                    gg4Var3.i = z16;
                    if (d21.a) {
                        ve4.b("network changed to slow = " + gg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(gg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    gg4Var3.b();
                    gg4Var3.b = false;
                    gg4Var3.c = false;
                    gg4Var3.k = 0;
                    gg4Var3.r = 0;
                    gg4Var3.v = 0L;
                    gg4Var3.w = 0L;
                    gg4Var3.x = 0;
                    gg4Var3.y = null;
                    gg4Var3.z = null;
                    gg4Var3.A = null;
                    gg4Var3.K = 0;
                    Arrays.fill(gg4Var3.g, 0);
                    gg4Var3.N = 0;
                    gg4Var3.P = false;
                    gg4Var3.Q.clear();
                    gg4Var3.d++;
                    if (gg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        gg4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                dh4 dh4Var = (dh4) this.c;
                dh4Var.c0(dh4Var.P, this.b);
                return;
            case 20:
                iq4 iq4Var = (iq4) this.c;
                iq4Var.U0(iq4Var.p2, this.b);
                return;
            case 21:
                ow4 ow4Var = (ow4) this.c;
                if (!this.b) {
                    ow4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                oi5 oi5Var = (oi5) this.c;
                if (!this.b) {
                    oi5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                dl3 dl3Var = ((yd6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                dl3Var.setVisibility(i2);
                return;
            case 24:
                vg6 vg6Var = (vg6) this.c;
                if (!this.b) {
                    vg6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                jh6 jh6Var = (jh6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    jh6Var.L = Boolean.FALSE;
                }
                if (!jh6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((no3) a.i()).getLastLocation(new ch6(jh6Var, (byte) 0));
                            ((no3) a.i()).requestLocationUpdates(jh6Var.O, jh6Var.r);
                            return;
                        } catch (Throwable th) {
                            ve4.g(th, true);
                            return;
                        }
                    }
                    jh6Var.p();
                    return;
                }
                return;
            case 26:
                sl6 sl6Var = (sl6) this.c;
                if (!this.b) {
                    sl6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                c57 c57Var = (c57) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = c57Var.c;
                boolean isEmpty = TextUtils.isEmpty(c57Var.t);
                String str2 = c57Var.t;
                c57Var.w = true;
                c57Var.A = false;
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
                    t47Var = new t47(c57Var, (byte) 1);
                }
                t47 t47Var2 = t47Var;
                if (isEmpty) {
                    ol.e3(t47Var2, 300L);
                }
                s47 s47Var = c57Var.i;
                long j2 = c57Var.j;
                LongSparseArray longSparseArray = c57Var.d;
                u47 u47Var = new u47(c57Var, isEmpty, t47Var2, str2, z);
                s47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = zg7.s1(s47Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = s47Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                c57Var.v = s47Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new pt0(s47Var, tL_chatInviteImporter, isEmpty2, j2, u47Var, (byte) 2));
                return;
            default:
                zg7 zg7Var = (zg7) this.c;
                boolean z20 = this.b;
                zg7Var.H0 = null;
                zg7Var.I0.clear();
                zg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    zg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
