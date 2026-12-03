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
        vtb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        u47 u47Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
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
                u84 u84Var = ((p84) ((m40) ((bj2) this.c).c)).a;
                if (u84Var.d0 != z6) {
                    u84Var.d0 = z6;
                    u84Var.m.e(23, new m84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                es0 es0Var = (es0) this.c;
                boolean z7 = this.b;
                rla rlaVar = es0Var.a0;
                if (z7) {
                    new hs0(rlaVar.a, qf6.M0(2131746407, null), new kg2(rlaVar, (byte) 8)).show();
                    return;
                } else {
                    rlaVar.b(es0Var.a.E);
                    return;
                }
            case 5:
                vx0 vx0Var = (vx0) this.c;
                boolean z8 = this.b;
                tx0 tx0Var = vx0Var.F;
                nx0 nx0Var = vx0Var.E;
                if (nx0Var.getWebView() != null) {
                    nx0Var.getWebView().animate().cancel();
                    nx0Var.getWebView().animate().alpha(0.0f).start();
                }
                tx0Var.setLoadProgress(0.0f);
                tx0Var.setAlpha(1.0f);
                tx0Var.setVisibility(0);
                if (!z8) {
                    user = ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
                }
                nx0Var.setBotUser(user);
                if (!z8) {
                    nx0Var.p(vx0Var.I, vx0Var.J);
                }
                es7.f(nx0Var.N).d(new av0(nx0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                w01 w01Var = ((f11) this.c).d;
                boolean z10 = !z9;
                w01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                w01Var.y = z2;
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
                l11.u(context, qf6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                wkb wkbVar = ((nu1) this.c).b.s1;
                if (wkbVar != null && z11) {
                    wkbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                ea2 ea2Var = (ea2) this.c;
                if (this.b) {
                    ((ia2) ea2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                va2 va2Var = (va2) this.c;
                va2Var.x0.autotranslation = this.b;
                va2Var.getMessagesController().b4(va2Var.x0, false);
                return;
            case 12:
                fg2 fg2Var = (fg2) this.c;
                boolean z12 = this.b;
                dg2 dg2Var = fg2Var.m1;
                if (dg2Var != null && dg2Var.d != null && !fg2Var.I) {
                    fg2Var.J0(z12, true);
                    if (fg2Var.B1 != null) {
                        fg2Var.E1 = true;
                        if (!fg2Var.E0()) {
                            wallPaper = fg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        i14 i14Var = fg2Var.B1.a;
                        boolean z13 = i14Var.a;
                        aw1 aw1Var = fg2Var.n1;
                        if (z13) {
                            aw1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            aw1Var.q(i14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (pl.Q1() && (y0 = fg2.y0(z12)) != null && y0 != wtb.I) {
                        if (z12 == fg2Var.p1) {
                            z2 = false;
                        }
                        fg2Var.Y1 = z2;
                        fg2Var.N0(y0);
                    }
                    if (dg2Var.d != null) {
                        while (i3 < dg2Var.d.size()) {
                            ((eg2) dg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        dg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((wq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                sl3 sl3Var = (sl3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = sl3Var.getParentActivity();
                if (z14) {
                    j = sl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                rj.I(parentActivity, j, new wk3(sl3Var), sl3Var.getResourceProvider());
                return;
            case 16:
                b14 b14Var = (b14) this.c;
                if (!this.b) {
                    b14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                qe4 qe4Var = (qe4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : qe4Var.h.entrySet()) {
                    hg4 hg4Var = (hg4) entry.getValue();
                    if (hg4Var.m == 1) {
                        Utilities.d.b(new xgc((byte) 18, hg4Var, z15));
                        pl.e3(new dg4(hg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : qe4Var.n.entrySet()) {
                    hg4 hg4Var2 = (hg4) entry2.getValue();
                    if (hg4Var2.m == 1) {
                        Utilities.d.b(new xgc((byte) 18, hg4Var2, z15));
                        pl.e3(new dg4(hg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                hg4 hg4Var3 = (hg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = hg4Var3.p;
                if (hg4Var3.i != z16) {
                    hg4Var3.i = z16;
                    if (e21.a) {
                        ve4.b("network changed to slow = " + hg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(hg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    hg4Var3.b();
                    hg4Var3.b = false;
                    hg4Var3.c = false;
                    hg4Var3.k = 0;
                    hg4Var3.r = 0;
                    hg4Var3.v = 0L;
                    hg4Var3.w = 0L;
                    hg4Var3.x = 0;
                    hg4Var3.y = null;
                    hg4Var3.z = null;
                    hg4Var3.A = null;
                    hg4Var3.K = 0;
                    Arrays.fill(hg4Var3.g, 0);
                    hg4Var3.N = 0;
                    hg4Var3.P = false;
                    hg4Var3.Q.clear();
                    hg4Var3.d++;
                    if (hg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        hg4Var3.d();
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
                jq4 jq4Var = (jq4) this.c;
                jq4Var.U0(jq4Var.p2, this.b);
                return;
            case 21:
                pw4 pw4Var = (pw4) this.c;
                if (!this.b) {
                    pw4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                pi5 pi5Var = (pi5) this.c;
                if (!this.b) {
                    pi5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                el3 el3Var = ((zd6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                el3Var.setVisibility(i2);
                return;
            case 24:
                wg6 wg6Var = (wg6) this.c;
                if (!this.b) {
                    wg6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                kh6 kh6Var = (kh6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    kh6Var.L = Boolean.FALSE;
                }
                if (!kh6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((oo3) a.i()).getLastLocation(new dh6(kh6Var, (byte) 0));
                            ((oo3) a.i()).requestLocationUpdates(kh6Var.O, kh6Var.r);
                            return;
                        } catch (Throwable th) {
                            ve4.g(th, true);
                            return;
                        }
                    }
                    kh6Var.p();
                    return;
                }
                return;
            case 26:
                tl6 tl6Var = (tl6) this.c;
                if (!this.b) {
                    tl6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                d57 d57Var = (d57) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = d57Var.c;
                boolean isEmpty = TextUtils.isEmpty(d57Var.t);
                String str2 = d57Var.t;
                d57Var.w = true;
                d57Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) a10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    u47Var = new u47(d57Var, (byte) 1);
                }
                u47 u47Var2 = u47Var;
                if (isEmpty) {
                    pl.f3(u47Var2, 300L);
                }
                t47 t47Var = d57Var.i;
                long j2 = d57Var.j;
                LongSparseArray longSparseArray = d57Var.d;
                v47 v47Var = new v47(d57Var, isEmpty, u47Var2, str2, z);
                t47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ah7.s1(t47Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = t47Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                d57Var.v = t47Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new qt0(t47Var, tL_chatInviteImporter, isEmpty2, j2, v47Var, (byte) 2));
                return;
            case 28:
                ah7 ah7Var = (ah7) this.c;
                boolean z20 = this.b;
                ah7Var.J0 = null;
                ah7Var.K0.clear();
                ah7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    ah7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                c28 c28Var = (c28) this.c;
                if (!this.b) {
                    c28Var.R0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
