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
public final class xfc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public xfc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        ysb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        z37 z37Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                yfc yfcVar = (yfc) this.c;
                boolean z3 = this.b;
                if (yfcVar.b) {
                    synchronized (yfcVar.a) {
                        try {
                            SharedPreferences.Editor edit = yfcVar.j().edit();
                            if (yfcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", yfc.t0);
                            }
                            edit.putBoolean("registeredForPush", yfcVar.d);
                            edit.putInt("lastSendMessageId", yfcVar.e);
                            edit.putInt("contactsSavedCount", yfcVar.h);
                            edit.putInt("lastBroadcastId", yfcVar.f);
                            edit.putInt("lastContactsSyncTime", yfcVar.r);
                            edit.putInt("lastHintsSyncTime", yfcVar.s);
                            edit.putBoolean("draftsLoaded", yfcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", yfcVar.x);
                            edit.putInt("ratingLoadTime", yfcVar.E);
                            edit.putInt("botRatingLoadTime", yfcVar.F);
                            edit.putInt("botGuestRatingLoadTime", yfcVar.G);
                            edit.putInt("webappRatingLoadTime", yfcVar.H);
                            edit.putBoolean("contactsReimported", yfcVar.I);
                            edit.putInt("loginTime", yfcVar.Z);
                            edit.putBoolean("syncContacts", yfcVar.V);
                            edit.putBoolean("showCallsTab", yfcVar.X);
                            edit.putBoolean("suggestContacts", yfcVar.W);
                            edit.putBoolean("hasSecureData", yfcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", yfcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", yfcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", yfcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", yfcVar.J);
                            edit.putInt("sharingMyLocationUntil", yfcVar.R);
                            edit.putInt("lastMyLocationShareTime", yfcVar.S);
                            edit.putBoolean("filtersLoaded", yfcVar.Q);
                            edit.putString("premiumGiftsStickerPack", yfcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", yfcVar.g0);
                            edit.putString("genericAnimationsStickerPack", yfcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", yfcVar.i0);
                            edit.putInt("6migrateOffsetId", yfcVar.K);
                            if (yfcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", yfcVar.L);
                                edit.putLong("6migrateOffsetUserId", yfcVar.M);
                                edit.putLong("6migrateOffsetChatId", yfcVar.N);
                                edit.putLong("6migrateOffsetChannelId", yfcVar.O);
                                edit.putLong("6migrateOffsetAccess", yfcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = yfcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    yfcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            sja.x();
                            if (yfcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                yfcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (yfcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    yfcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            zd4.g(e, true);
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
                String str = ghc.a;
                y74 y74Var = ((t74) ((y30) ((ni2) this.c).c)).a;
                if (y74Var.d0 != z6) {
                    y74Var.d0 = z6;
                    y74Var.m.e(23, new q74((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                rr0 rr0Var = (rr0) this.c;
                boolean z7 = this.b;
                xka xkaVar = rr0Var.a0;
                if (z7) {
                    new ur0(xkaVar.a, ue6.M0(2131746412, null), new wf2(xkaVar, (byte) 8)).show();
                    return;
                } else {
                    xkaVar.b(rr0Var.a.E);
                    return;
                }
            case 5:
                ix0 ix0Var = (ix0) this.c;
                boolean z8 = this.b;
                gx0 gx0Var = ix0Var.F;
                ax0 ax0Var = ix0Var.E;
                if (ax0Var.getWebView() != null) {
                    ax0Var.getWebView().animate().cancel();
                    ax0Var.getWebView().animate().alpha(0.0f).start();
                }
                gx0Var.setLoadProgress(0.0f);
                gx0Var.setAlpha(1.0f);
                gx0Var.setVisibility(0);
                if (!z8) {
                    user = fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J));
                }
                ax0Var.setBotUser(user);
                if (!z8) {
                    ax0Var.p(ix0Var.I, ix0Var.J);
                }
                kr7.f(ax0Var.N).d(new nu0(ax0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                j01 j01Var = ((s01) this.c).d;
                boolean z10 = !z9;
                j01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                j01Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753014;
                } else {
                    i = 2131748138;
                }
                y01.u(context, ue6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                zjb zjbVar = ((zt1) this.c).b.s1;
                if (zjbVar != null && z11) {
                    zjbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                q92 q92Var = (q92) this.c;
                if (this.b) {
                    ((u92) q92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ha2 ha2Var = (ha2) this.c;
                ha2Var.x0.autotranslation = this.b;
                ha2Var.getMessagesController().a4(ha2Var.x0, false);
                return;
            case 12:
                rf2 rf2Var = (rf2) this.c;
                boolean z12 = this.b;
                pf2 pf2Var = rf2Var.m1;
                if (pf2Var != null && pf2Var.d != null && !rf2Var.I) {
                    rf2Var.J0(z12, true);
                    if (rf2Var.B1 != null) {
                        rf2Var.E1 = true;
                        if (!rf2Var.E0()) {
                            wallPaper = rf2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        m04 m04Var = rf2Var.B1.a;
                        boolean z13 = m04Var.a;
                        mv1 mv1Var = rf2Var.n1;
                        if (z13) {
                            mv1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            mv1Var.q(m04Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (gl.P1() && (y0 = rf2.y0(z12)) != null && y0 != zsb.I) {
                        if (z12 == rf2Var.p1) {
                            z2 = false;
                        }
                        rf2Var.Y1 = z2;
                        rf2Var.N0(y0);
                    }
                    if (pf2Var.d != null) {
                        while (i3 < pf2Var.d.size()) {
                            ((qf2) pf2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        pf2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((iq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                yk3 yk3Var = (yk3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = yk3Var.getParentActivity();
                if (z14) {
                    j = yk3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                ij.I(parentActivity, j, new ck3(yk3Var), yk3Var.getResourceProvider());
                return;
            case 16:
                f04 f04Var = (f04) this.c;
                if (!this.b) {
                    f04Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                ud4 ud4Var = (ud4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : ud4Var.h.entrySet()) {
                    kf4 kf4Var = (kf4) entry.getValue();
                    if (kf4Var.m == 1) {
                        Utilities.d.c(new xfc((byte) 18, kf4Var, z15));
                        gl.d3(new gf4(kf4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : ud4Var.n.entrySet()) {
                    kf4 kf4Var2 = (kf4) entry2.getValue();
                    if (kf4Var2.m == 1) {
                        Utilities.d.c(new xfc((byte) 18, kf4Var2, z15));
                        gl.d3(new gf4(kf4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                kf4 kf4Var3 = (kf4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = kf4Var3.p;
                if (kf4Var3.i != z16) {
                    kf4Var3.i = z16;
                    if (r11.a) {
                        zd4.b("network changed to slow = " + kf4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(kf4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    kf4Var3.b();
                    kf4Var3.b = false;
                    kf4Var3.c = false;
                    kf4Var3.k = 0;
                    kf4Var3.r = 0;
                    kf4Var3.v = 0L;
                    kf4Var3.w = 0L;
                    kf4Var3.x = 0;
                    kf4Var3.y = null;
                    kf4Var3.z = null;
                    kf4Var3.A = null;
                    kf4Var3.K = 0;
                    Arrays.fill(kf4Var3.g, 0);
                    kf4Var3.N = 0;
                    kf4Var3.P = false;
                    kf4Var3.Q.clear();
                    kf4Var3.d++;
                    if (kf4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        kf4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                hg4 hg4Var = (hg4) this.c;
                hg4Var.b0(hg4Var.P, this.b);
                return;
            case 20:
                op4 op4Var = (op4) this.c;
                op4Var.U0(op4Var.p2, this.b);
                return;
            case 21:
                uv4 uv4Var = (uv4) this.c;
                if (!this.b) {
                    uv4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                th5 th5Var = (th5) this.c;
                if (!this.b) {
                    th5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                kk3 kk3Var = ((dd6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                kk3Var.setVisibility(i2);
                return;
            case 24:
                ag6 ag6Var = (ag6) this.c;
                if (!this.b) {
                    ag6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                og6 og6Var = (og6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    og6Var.L = Boolean.FALSE;
                }
                if (!og6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((un3) a.i()).getLastLocation(new hg6(og6Var, (byte) 0));
                            ((un3) a.i()).requestLocationUpdates(og6Var.O, og6Var.r);
                            return;
                        } catch (Throwable th) {
                            zd4.g(th, true);
                            return;
                        }
                    }
                    og6Var.p();
                    return;
                }
                return;
            case 26:
                xk6 xk6Var = (xk6) this.c;
                if (!this.b) {
                    xk6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                i47 i47Var = (i47) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = i47Var.c;
                boolean isEmpty = TextUtils.isEmpty(i47Var.t);
                String str2 = i47Var.t;
                i47Var.w = true;
                i47Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) m00.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    z37Var = new z37(i47Var, (byte) 1);
                }
                z37 z37Var2 = z37Var;
                if (isEmpty) {
                    gl.e3(z37Var2, 300L);
                }
                y37 y37Var = i47Var.i;
                long j2 = i47Var.j;
                LongSparseArray longSparseArray = i47Var.d;
                a47 a47Var = new a47(i47Var, isEmpty, z37Var2, str2, z);
                y37Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = fg7.s1(y37Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = y37Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                i47Var.v = y37Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new dt0(y37Var, tL_chatInviteImporter, isEmpty2, j2, a47Var, (byte) 2));
                return;
            default:
                fg7 fg7Var = (fg7) this.c;
                boolean z20 = this.b;
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
