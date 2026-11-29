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
public final class zdc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public zdc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        arb E0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        t27 t27Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                aec aecVar = (aec) this.c;
                boolean z3 = this.b;
                if (aecVar.b) {
                    synchronized (aecVar.a) {
                        try {
                            SharedPreferences.Editor edit = aecVar.j().edit();
                            if (aecVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", aec.t0);
                            }
                            edit.putBoolean("registeredForPush", aecVar.d);
                            edit.putInt("lastSendMessageId", aecVar.e);
                            edit.putInt("contactsSavedCount", aecVar.h);
                            edit.putInt("lastBroadcastId", aecVar.f);
                            edit.putInt("lastContactsSyncTime", aecVar.r);
                            edit.putInt("lastHintsSyncTime", aecVar.s);
                            edit.putBoolean("draftsLoaded", aecVar.w);
                            edit.putBoolean("unreadDialogsLoaded", aecVar.x);
                            edit.putInt("ratingLoadTime", aecVar.E);
                            edit.putInt("botRatingLoadTime", aecVar.F);
                            edit.putInt("botGuestRatingLoadTime", aecVar.G);
                            edit.putInt("webappRatingLoadTime", aecVar.H);
                            edit.putBoolean("contactsReimported", aecVar.I);
                            edit.putInt("loginTime", aecVar.Z);
                            edit.putBoolean("syncContacts", aecVar.V);
                            edit.putBoolean("showCallsTab", aecVar.X);
                            edit.putBoolean("suggestContacts", aecVar.W);
                            edit.putBoolean("hasSecureData", aecVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", aecVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", aecVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", aecVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", aecVar.J);
                            edit.putInt("sharingMyLocationUntil", aecVar.R);
                            edit.putInt("lastMyLocationShareTime", aecVar.S);
                            edit.putBoolean("filtersLoaded", aecVar.Q);
                            edit.putString("premiumGiftsStickerPack", aecVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", aecVar.g0);
                            edit.putString("genericAnimationsStickerPack", aecVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", aecVar.i0);
                            edit.putInt("6migrateOffsetId", aecVar.K);
                            if (aecVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", aecVar.L);
                                edit.putLong("6migrateOffsetUserId", aecVar.M);
                                edit.putLong("6migrateOffsetChatId", aecVar.N);
                                edit.putLong("6migrateOffsetChannelId", aecVar.O);
                                edit.putLong("6migrateOffsetAccess", aecVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = aecVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    aecVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            rha.x();
                            if (aecVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                aecVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (aecVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    aecVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z4 = this.b;
                b1Var.L2 = null;
                b1Var.J2 = z4;
                if (z4) {
                    b1Var.K2 = SystemClock.uptimeMillis();
                }
                b1Var.B2.setLoading(z4);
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
                String str = ifc.a;
                v74 v74Var = ((q74) ((o40) ((nz6) this.c).c)).a;
                if (v74Var.d0 != z6) {
                    v74Var.d0 = z6;
                    v74Var.m.e(23, new n74((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                gs0 gs0Var = (gs0) this.c;
                boolean z7 = this.b;
                wia wiaVar = gs0Var.a0;
                if (z7) {
                    new js0(wiaVar.a, nd6.M0(2131746388, null), new zf2(wiaVar, (byte) 8)).show();
                    return;
                } else {
                    wiaVar.b(gs0Var.a.E);
                    return;
                }
            case 5:
                wx0 wx0Var = (wx0) this.c;
                boolean z8 = this.b;
                ux0 ux0Var = wx0Var.F;
                ox0 ox0Var = wx0Var.E;
                if (ox0Var.getWebView() != null) {
                    ox0Var.getWebView().animate().cancel();
                    ox0Var.getWebView().animate().alpha(0.0f).start();
                }
                ux0Var.setLoadProgress(0.0f);
                ux0Var.setAlpha(1.0f);
                ux0Var.setVisibility(0);
                if (!z8) {
                    user = ye7.t1(wx0Var.I).Y1(Long.valueOf(wx0Var.J));
                }
                ox0Var.setBotUser(user);
                if (!z8) {
                    ox0Var.p(wx0Var.I, wx0Var.J);
                }
                op7.f(ox0Var.N).d(new bv0(ox0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                x01 x01Var = ((g11) this.c).d;
                boolean z10 = !z9;
                x01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                x01Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752990;
                } else {
                    i = 2131748114;
                }
                m11.u(context, nd6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                aib aibVar = ((ku1) this.c).b.s1;
                if (aibVar != null && z11) {
                    aibVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                s92 s92Var = (s92) this.c;
                if (this.b) {
                    ((w92) s92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ja2 ja2Var = (ja2) this.c;
                ja2Var.x0.autotranslation = this.b;
                ja2Var.getMessagesController().b4(ja2Var.x0, false);
                return;
            case 12:
                uf2 uf2Var = (uf2) this.c;
                boolean z12 = this.b;
                sf2 sf2Var = uf2Var.q1;
                if (sf2Var != null && sf2Var.d != null && !uf2Var.J) {
                    uf2Var.P0(z12, true);
                    if (uf2Var.F1 != null) {
                        uf2Var.I1 = true;
                        if (!uf2Var.K0()) {
                            wallPaper = uf2Var.r1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        j04 j04Var = uf2Var.F1.a;
                        boolean z13 = j04Var.a;
                        xv1 xv1Var = uf2Var.r1;
                        if (z13) {
                            xv1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            xv1Var.q(j04Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (hm.O1() && (E0 = uf2.E0(z12)) != null && E0 != brb.I) {
                        if (z12 == uf2Var.t1) {
                            z2 = false;
                        }
                        uf2Var.c2 = z2;
                        uf2Var.T0(E0);
                    }
                    if (sf2Var.d != null) {
                        while (i3 < sf2Var.d.size()) {
                            ((tf2) sf2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        sf2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((lq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                bl3 bl3Var = (bl3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = bl3Var.getParentActivity();
                if (z14) {
                    j = bl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                jk.J(parentActivity, j, new ek3(bl3Var), bl3Var.getResourceProvider());
                return;
            case 16:
                c04 c04Var = (c04) this.c;
                if (!this.b) {
                    c04Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                ad4 ad4Var = (ad4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : ad4Var.h.entrySet()) {
                    qe4 qe4Var = (qe4) entry.getValue();
                    if (qe4Var.m == 1) {
                        Utilities.d.c(new zdc((byte) 18, qe4Var, z15));
                        hm.c3(new me4(qe4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : ad4Var.n.entrySet()) {
                    qe4 qe4Var2 = (qe4) entry2.getValue();
                    if (qe4Var2.m == 1) {
                        Utilities.d.c(new zdc((byte) 18, qe4Var2, z15));
                        hm.c3(new me4(qe4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                qe4 qe4Var3 = (qe4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = qe4Var3.p;
                if (qe4Var3.i != z16) {
                    qe4Var3.i = z16;
                    if (f21.a) {
                        fd4.b("network changed to slow = " + qe4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(qe4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    qe4Var3.b();
                    qe4Var3.b = false;
                    qe4Var3.c = false;
                    qe4Var3.k = 0;
                    qe4Var3.r = 0;
                    qe4Var3.v = 0L;
                    qe4Var3.w = 0L;
                    qe4Var3.x = 0;
                    qe4Var3.y = null;
                    qe4Var3.z = null;
                    qe4Var3.A = null;
                    qe4Var3.K = 0;
                    Arrays.fill(qe4Var3.g, 0);
                    qe4Var3.N = 0;
                    qe4Var3.P = false;
                    qe4Var3.Q.clear();
                    qe4Var3.d++;
                    if (qe4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        qe4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                nf4 nf4Var = (nf4) this.c;
                nf4Var.c0(nf4Var.P, this.b);
                return;
            case 20:
                so4 so4Var = (so4) this.c;
                so4Var.a1(so4Var.t2, this.b);
                return;
            case 21:
                yu4 yu4Var = (yu4) this.c;
                if (!this.b) {
                    yu4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                ng5 ng5Var = (ng5) this.c;
                if (!this.b) {
                    ng5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                mk3 mk3Var = ((xb6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                mk3Var.setVisibility(i2);
                return;
            case 24:
                te6 te6Var = (te6) this.c;
                if (!this.b) {
                    te6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                hf6 hf6Var = (hf6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    hf6Var.L = Boolean.FALSE;
                }
                if (!hf6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((wn3) a.i()).getLastLocation(new af6(hf6Var, (byte) 0));
                            ((wn3) a.i()).requestLocationUpdates(hf6Var.O, hf6Var.r);
                            return;
                        } catch (Throwable th) {
                            fd4.g(th, true);
                            return;
                        }
                    }
                    hf6Var.p();
                    return;
                }
                return;
            case 26:
                rj6 rj6Var = (rj6) this.c;
                if (!this.b) {
                    rj6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                c37 c37Var = (c37) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = c37Var.c;
                boolean isEmpty = TextUtils.isEmpty(c37Var.t);
                String str2 = c37Var.t;
                c37Var.w = true;
                c37Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) b10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    t27Var = new t27(c37Var, (byte) 1);
                }
                t27 t27Var2 = t27Var;
                if (isEmpty) {
                    hm.d3(t27Var2, 300L);
                }
                s27 s27Var = c37Var.i;
                long j2 = c37Var.j;
                LongSparseArray longSparseArray = c37Var.d;
                u27 u27Var = new u27(c37Var, isEmpty, t27Var2, str2, z);
                s27Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ye7.t1(s27Var.currentAccount).k1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = s27Var.getMessagesController().r1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                c37Var.v = s27Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new st0(s27Var, tL_chatInviteImporter, isEmpty2, j2, u27Var, (byte) 2));
                return;
            default:
                ye7 ye7Var = (ye7) this.c;
                boolean z20 = this.b;
                ye7Var.H0 = null;
                ye7Var.I0.clear();
                ye7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    ye7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
