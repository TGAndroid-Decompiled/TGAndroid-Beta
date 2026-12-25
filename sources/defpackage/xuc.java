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
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;
public final class xuc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public xuc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        c7c z0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r2 = null;
        r2 = null;
        rd7 rd7Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                yuc yucVar = (yuc) this.c;
                boolean z3 = this.b;
                if (yucVar.b) {
                    synchronized (yucVar.a) {
                        try {
                            SharedPreferences.Editor edit = yucVar.j().edit();
                            if (yucVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", yuc.w0);
                            }
                            edit.putBoolean("registeredForPush", yucVar.d);
                            edit.putInt("lastSendMessageId", yucVar.e);
                            edit.putInt("contactsSavedCount", yucVar.h);
                            edit.putInt("lastBroadcastId", yucVar.f);
                            edit.putInt("lastContactsSyncTime", yucVar.r);
                            edit.putInt("lastHintsSyncTime", yucVar.s);
                            edit.putBoolean("draftsLoaded", yucVar.w);
                            edit.putBoolean("unreadDialogsLoaded", yucVar.x);
                            edit.putInt("ratingLoadTime", yucVar.H);
                            edit.putInt("botRatingLoadTime", yucVar.I);
                            edit.putInt("botGuestRatingLoadTime", yucVar.J);
                            edit.putInt("webappRatingLoadTime", yucVar.K);
                            edit.putBoolean("contactsReimported", yucVar.L);
                            edit.putInt("loginTime", yucVar.c0);
                            edit.putBoolean("syncContacts", yucVar.Y);
                            edit.putBoolean("showCallsTab", yucVar.a0);
                            edit.putBoolean("suggestContacts", yucVar.Z);
                            edit.putBoolean("hasSecureData", yucVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", yucVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", yucVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", yucVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", yucVar.M);
                            edit.putInt("sharingMyLocationUntil", yucVar.U);
                            edit.putInt("lastMyLocationShareTime", yucVar.V);
                            edit.putBoolean("filtersLoaded", yucVar.T);
                            edit.putString("premiumGiftsStickerPack", yucVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", yucVar.j0);
                            edit.putString("genericAnimationsStickerPack", yucVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", yucVar.l0);
                            edit.putInt("6migrateOffsetId", yucVar.N);
                            if (yucVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", yucVar.O);
                                edit.putLong("6migrateOffsetUserId", yucVar.P);
                                edit.putLong("6migrateOffsetChatId", yucVar.Q);
                                edit.putLong("6migrateOffsetChannelId", yucVar.R);
                                edit.putLong("6migrateOffsetAccess", yucVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = yucVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    yucVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            xwa.z();
                            if (yucVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                yucVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (yucVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    yucVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z4 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z4;
                if (z4) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z4);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z5 = this.b;
                t7Var.P = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.u0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = swc.a;
                yd4 yd4Var = ((sd4) ((h60) ((la7) this.c).c)).a;
                if (yd4Var.d0 != z6) {
                    yd4Var.d0 = z6;
                    yd4Var.m.e(23, new pd4((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                cu0 cu0Var = (cu0) this.c;
                boolean z7 = this.b;
                cya cyaVar = cu0Var.J;
                if (z7) {
                    new fu0(cyaVar.a, uo6.M0(2131746257, null), new fj2(cyaVar, (byte) 7)).show();
                    return;
                } else {
                    cyaVar.b(cu0Var.a.E);
                    return;
                }
            case 5:
                rz0 rz0Var = (rz0) this.c;
                boolean z8 = this.b;
                pz0 pz0Var = rz0Var.I;
                jz0 jz0Var = rz0Var.H;
                if (jz0Var.getWebView() != null) {
                    jz0Var.getWebView().animate().cancel();
                    jz0Var.getWebView().animate().alpha(0.0f).start();
                }
                pz0Var.setLoadProgress(0.0f);
                pz0Var.setAlpha(1.0f);
                pz0Var.setVisibility(0);
                if (!z8) {
                    user = cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M));
                }
                jz0Var.setBotUser(user);
                if (!z8) {
                    jz0Var.p(rz0Var.L, rz0Var.M);
                }
                v28.f(jz0Var.Q).d(new ww0(jz0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                u21 u21Var = ((d31) this.c).d;
                boolean z10 = !z9;
                u21Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                u21Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752984;
                } else {
                    i = 2131748026;
                }
                k31.u(context, uo6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                cyb cybVar = ((gw1) this.c).b.w1;
                if (cybVar != null && z11) {
                    cybVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                pc2 pc2Var = (pc2) this.c;
                if (this.b) {
                    ((tc2) pc2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                id2 id2Var = (id2) this.c;
                id2Var.B0.autotranslation = this.b;
                id2Var.getMessagesController().g4(id2Var.B0, false);
                return;
            case 12:
                aj2 aj2Var = (aj2) this.c;
                boolean z12 = this.b;
                yi2 yi2Var = aj2Var.p1;
                if (yi2Var != null && yi2Var.d != null && !aj2Var.L) {
                    aj2Var.K0(z12, true);
                    if (aj2Var.E1 != null) {
                        aj2Var.H1 = true;
                        if (!aj2Var.F0()) {
                            wallPaper = aj2Var.q1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        f64 f64Var = aj2Var.E1.a;
                        boolean z13 = f64Var.a;
                        ux1 ux1Var = aj2Var.q1;
                        if (z13) {
                            ux1Var.s(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            ux1Var.s(f64Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (cn.S1() && (z0 = aj2.z0(z12)) != null && z0 != d7c.I) {
                        if (z12 == aj2Var.s1) {
                            z2 = false;
                        }
                        aj2Var.b2 = z2;
                        aj2Var.O0(z0);
                    }
                    if (yi2Var.d != null) {
                        while (i3 < yi2Var.d.size()) {
                            ((zi2) yi2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        yi2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((wt2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                eq3 eq3Var = (eq3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = eq3Var.getParentActivity();
                if (z14) {
                    j = eq3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                el.I(parentActivity, j, new ip3(eq3Var), eq3Var.getResourceProvider());
                return;
            case 16:
                y54 y54Var = (y54) this.c;
                if (!this.b) {
                    y54Var.H.setVisibility(8);
                    return;
                }
                return;
            case 17:
                mk4 mk4Var = (mk4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : mk4Var.h.entrySet()) {
                    fm4 fm4Var = (fm4) entry.getValue();
                    if (fm4Var.m == 1) {
                        Utilities.d.b(new xuc((byte) 18, fm4Var, z15));
                        cn.g3(new bm4(fm4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : mk4Var.n.entrySet()) {
                    fm4 fm4Var2 = (fm4) entry2.getValue();
                    if (fm4Var2.m == 1) {
                        Utilities.d.b(new xuc((byte) 18, fm4Var2, z15));
                        cn.g3(new bm4(fm4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                fm4 fm4Var3 = (fm4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = fm4Var3.p;
                if (fm4Var3.i != z16) {
                    fm4Var3.i = z16;
                    if (e41.a) {
                        rk4.b("network changed to slow = " + fm4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(fm4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    fm4Var3.b();
                    fm4Var3.b = false;
                    fm4Var3.c = false;
                    fm4Var3.k = 0;
                    fm4Var3.r = 0;
                    fm4Var3.v = 0L;
                    fm4Var3.w = 0L;
                    fm4Var3.x = 0;
                    fm4Var3.y = null;
                    fm4Var3.z = null;
                    fm4Var3.A = null;
                    fm4Var3.K = 0;
                    Arrays.fill(fm4Var3.g, 0);
                    fm4Var3.N = 0;
                    fm4Var3.P = false;
                    fm4Var3.Q.clear();
                    fm4Var3.d++;
                    if (fm4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        fm4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                bn4 bn4Var = (bn4) this.c;
                bn4Var.j0(bn4Var.S, this.b);
                return;
            case 20:
                lw4 lw4Var = (lw4) this.c;
                lw4Var.V0(lw4Var.s2, this.b);
                return;
            case 21:
                c35 c35Var = (c35) this.c;
                if (!this.b) {
                    c35Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                br5 br5Var = (br5) this.c;
                if (!this.b) {
                    br5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                qp3 qp3Var = ((dn6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                qp3Var.setVisibility(i2);
                return;
            case 24:
                bq6 bq6Var = (bq6) this.c;
                if (!this.b) {
                    bq6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                pq6 pq6Var = (pq6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    pq6Var.O = Boolean.FALSE;
                }
                if (!pq6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((z63) a.i()).getLastLocation(new iq6(pq6Var, (byte) 0));
                            ((z63) a.i()).requestLocationUpdates(pq6Var.R, pq6Var.r);
                            return;
                        } catch (Throwable th) {
                            rk4.g(th, true);
                            return;
                        }
                    }
                    pq6Var.p();
                    return;
                }
                return;
            case 26:
                bv6 bv6Var = (bv6) this.c;
                if (!this.b) {
                    bv6Var.a0.setVisibility(8);
                    return;
                }
                return;
            case 27:
                be7 be7Var = (be7) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = be7Var.c;
                boolean isEmpty = TextUtils.isEmpty(be7Var.t);
                String str2 = be7Var.t;
                be7Var.w = true;
                be7Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) y50.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    rd7Var = new rd7(be7Var, (byte) 1);
                }
                rd7 rd7Var2 = rd7Var;
                if (isEmpty) {
                    cn.h3(rd7Var2, 300L);
                }
                qd7 qd7Var = be7Var.i;
                long j2 = be7Var.j;
                LongSparseArray longSparseArray = be7Var.d;
                sd7 sd7Var = new sd7(be7Var, isEmpty, rd7Var2, str2, z);
                qd7Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
                tLMethod_messages_getChatInviteImporters.peer = cq7.w1(qd7Var.currentAccount).n1(-j2);
                tLMethod_messages_getChatInviteImporters.requested = true;
                tLMethod_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tLMethod_messages_getChatInviteImporters.q = str2;
                }
                if (tL_chatInviteImporter == null) {
                    tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tLMethod_messages_getChatInviteImporters.offset_user = qd7Var.getMessagesController().u1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                be7Var.v = qd7Var.getConnectionsManager().sendRequest(tLMethod_messages_getChatInviteImporters, new nv0(qd7Var, tL_chatInviteImporter, isEmpty2, j2, sd7Var, (byte) 2));
                return;
            case 28:
                cq7 cq7Var = (cq7) this.c;
                boolean z20 = this.b;
                cq7Var.M0 = null;
                cq7Var.N0.clear();
                cq7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    cq7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                xc8 xc8Var = (xc8) this.c;
                if (!this.b) {
                    xc8Var.B0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
