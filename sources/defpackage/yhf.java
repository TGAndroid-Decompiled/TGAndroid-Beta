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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class yhf implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public yhf(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        zue y0;
        long j;
        csb csbVar;
        boolean z;
        int i2 = 8;
        s8d s8dVar = null;
        r3 = null;
        r3 = null;
        k47 k47Var = null;
        ibd ibdVar = null;
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                zhf zhfVar = (zhf) this.c;
                boolean z4 = this.b;
                if (zhfVar.b) {
                    synchronized (zhfVar.a) {
                        try {
                            SharedPreferences.Editor edit = zhfVar.j().edit();
                            if (zhfVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", zhf.w0);
                            }
                            edit.putBoolean("registeredForPush", zhfVar.d);
                            edit.putInt("lastSendMessageId", zhfVar.e);
                            edit.putInt("contactsSavedCount", zhfVar.h);
                            edit.putInt("lastBroadcastId", zhfVar.f);
                            edit.putInt("lastContactsSyncTime", zhfVar.r);
                            edit.putInt("lastHintsSyncTime", zhfVar.s);
                            edit.putBoolean("draftsLoaded", zhfVar.w);
                            edit.putBoolean("unreadDialogsLoaded", zhfVar.x);
                            edit.putInt("ratingLoadTime", zhfVar.H);
                            edit.putInt("botRatingLoadTime", zhfVar.I);
                            edit.putInt("botGuestRatingLoadTime", zhfVar.J);
                            edit.putInt("webappRatingLoadTime", zhfVar.K);
                            edit.putBoolean("contactsReimported", zhfVar.L);
                            edit.putInt("loginTime", zhfVar.c0);
                            edit.putBoolean("syncContacts", zhfVar.Y);
                            edit.putBoolean("showCallsTab", zhfVar.a0);
                            edit.putBoolean("suggestContacts", zhfVar.Z);
                            edit.putBoolean("hasSecureData", zhfVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", zhfVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", zhfVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", zhfVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", zhfVar.M);
                            edit.putInt("sharingMyLocationUntil", zhfVar.U);
                            edit.putInt("lastMyLocationShareTime", zhfVar.V);
                            edit.putBoolean("filtersLoaded", zhfVar.T);
                            edit.putString("premiumGiftsStickerPack", zhfVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", zhfVar.j0);
                            edit.putString("genericAnimationsStickerPack", zhfVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", zhfVar.l0);
                            edit.putInt("6migrateOffsetId", zhfVar.N);
                            if (zhfVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", zhfVar.O);
                                edit.putLong("6migrateOffsetUserId", zhfVar.P);
                                edit.putLong("6migrateOffsetChatId", zhfVar.Q);
                                edit.putLong("6migrateOffsetChannelId", zhfVar.R);
                                edit.putLong("6migrateOffsetAccess", zhfVar.S);
                            }
                            okd okdVar = zhfVar.d0;
                            if (okdVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(okdVar.getObjectSize());
                                    zhfVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            oia.z();
                            if (zhfVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                zhfVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (zhfVar.c != null) {
                                if (z4) {
                                    SerializedData serializedData3 = new SerializedData();
                                    zhfVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z5 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z5;
                if (z5) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z5);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z6 = this.b;
                t7Var.P = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z6) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.V(null, null);
                t7Var.u0 = true;
                return;
            case 3:
                boolean z7 = this.b;
                String str = pjf.a;
                e84 e84Var = ((y74) ((l50) ((e17) this.c).c)).a;
                if (e84Var.d0 != z7) {
                    e84Var.d0 = z7;
                    e84Var.m.e(23, new v74((byte) 1, z7));
                    return;
                }
                return;
            case 4:
                qs0 qs0Var = (qs0) this.c;
                boolean z8 = this.b;
                rja rjaVar = qs0Var.J;
                if (z8) {
                    new ts0(rjaVar.a, rf6.M0(2131746224, null), new af2(rjaVar, (byte) 7)).show();
                    return;
                } else {
                    rjaVar.b(qs0Var.a.E);
                    return;
                }
            case 5:
                cy0 cy0Var = (cy0) this.c;
                boolean z9 = this.b;
                ay0 ay0Var = cy0Var.I;
                ux0 ux0Var = cy0Var.H;
                if (ux0Var.getWebView() != null) {
                    ux0Var.getWebView().animate().cancel();
                    ux0Var.getWebView().animate().alpha(0.0f).start();
                }
                ay0Var.setLoadProgress(0.0f);
                ay0Var.setAlpha(1.0f);
                ay0Var.setVisibility(0);
                if (!z9) {
                    s8dVar = gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M));
                }
                ux0Var.setBotUser(s8dVar);
                if (!z9) {
                    ux0Var.p(cy0Var.L, cy0Var.M);
                }
                ws7.f(ux0Var.Q).d(new hv0(ux0Var, (byte) 1));
                return;
            case 6:
                boolean z10 = this.b;
                e11 e11Var = ((n11) this.c).d;
                boolean z11 = !z10;
                e11Var.getClass();
                if (z11) {
                    z2 = true;
                }
                e11Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752984;
                } else {
                    i = 2131747993;
                }
                j4h.u(context, rf6.M0(i, null));
                return;
            case 9:
                boolean z12 = this.b;
                bib bibVar = ((pt1) this.c).b.w1;
                if (bibVar != null && z12) {
                    bibVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                b92 b92Var = (b92) this.c;
                if (this.b) {
                    ((f92) b92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                u92 u92Var = (u92) this.c;
                u92Var.B0.autotranslation = this.b;
                u92Var.getMessagesController().f4(false, u92Var.B0);
                return;
            case 12:
                we2 we2Var = (we2) this.c;
                boolean z13 = this.b;
                ue2 ue2Var = we2Var.p1;
                if (ue2Var != null && ue2Var.d != null && !we2Var.L) {
                    we2Var.K0(z13, true);
                    if (we2Var.E1 != null) {
                        we2Var.H1 = true;
                        if (!we2Var.E0()) {
                            ibdVar = we2Var.q1.g;
                        }
                        ibd ibdVar2 = ibdVar;
                        e14 e14Var = we2Var.E1.a;
                        boolean z14 = e14Var.a;
                        uu1 uu1Var = we2Var.q1;
                        if (z14) {
                            uu1Var.s(null, ibdVar2, false, Boolean.valueOf(z13), false);
                        } else {
                            uu1Var.s(e14Var, ibdVar2, false, Boolean.valueOf(z13), false);
                        }
                    }
                    if (pm.S1() && (y0 = we2.y0(z13)) != null && y0 != ave.I) {
                        if (z13 == we2Var.s1) {
                            z3 = false;
                        }
                        we2Var.b2 = z3;
                        we2Var.O0(y0);
                    }
                    if (ue2Var.d != null) {
                        for (int i4 = 0; i4 < ue2Var.d.size(); i4++) {
                            ((ve2) ue2Var.d.get(i4)).c = z13 ? 1 : 0;
                        }
                        ue2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((np2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                jl3 jl3Var = (jl3) this.c;
                boolean z15 = this.b;
                Activity parentActivity = jl3Var.getParentActivity();
                if (z15) {
                    j = jl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                sk.I(parentActivity, j, new pk3(jl3Var), jl3Var.getResourceProvider());
                return;
            case 16:
                x04 x04Var = (x04) this.c;
                if (!this.b) {
                    x04Var.H.setVisibility(8);
                    return;
                }
                return;
            case 17:
                le4 le4Var = (le4) this.c;
                boolean z16 = this.b;
                for (Map.Entry entry : le4Var.h.entrySet()) {
                    eg4 eg4Var = (eg4) entry.getValue();
                    if (eg4Var.m == 1) {
                        Utilities.d.b(new yhf(eg4Var, z16, (byte) 18));
                        pm.h3(new ag4(eg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : le4Var.n.entrySet()) {
                    eg4 eg4Var2 = (eg4) entry2.getValue();
                    if (eg4Var2.m == 1) {
                        Utilities.d.b(new yhf(eg4Var2, z16, (byte) 18));
                        pm.h3(new ag4(eg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                eg4 eg4Var3 = (eg4) this.c;
                boolean z17 = this.b;
                SparseIntArray sparseIntArray = eg4Var3.p;
                if (eg4Var3.i != z17) {
                    eg4Var3.i = z17;
                    if (n21.a) {
                        qe4.b("network changed to slow = " + eg4Var3.i);
                    }
                    for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                        ConnectionsManager.getInstance(eg4Var3.a).cancelRequest(sparseIntArray.valueAt(i5), true);
                    }
                    sparseIntArray.clear();
                    eg4Var3.b();
                    eg4Var3.b = false;
                    eg4Var3.c = false;
                    eg4Var3.k = 0;
                    eg4Var3.r = 0;
                    eg4Var3.v = 0L;
                    eg4Var3.w = 0L;
                    eg4Var3.x = 0;
                    eg4Var3.y = null;
                    eg4Var3.z = null;
                    eg4Var3.A = null;
                    eg4Var3.K = 0;
                    Arrays.fill(eg4Var3.g, 0);
                    eg4Var3.N = 0;
                    eg4Var3.P = false;
                    eg4Var3.Q.clear();
                    eg4Var3.d++;
                    if (eg4Var3.i) {
                        i2 = 1;
                    }
                    for (int i6 = 0; i6 < i2; i6++) {
                        eg4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                zg4 zg4Var = (zg4) this.c;
                zg4Var.j0(zg4Var.S, this.b);
                return;
            case 20:
                vp4 vp4Var = (vp4) this.c;
                vp4Var.V0(vp4Var.s2, this.b);
                return;
            case 21:
                jw4 jw4Var = (jw4) this.c;
                if (!this.b) {
                    jw4Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                hi5 hi5Var = (hi5) this.c;
                if (!this.b) {
                    hi5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z18 = this.b;
                wk3 wk3Var = ((jd6) this.c).b;
                if (z18) {
                    i2 = 0;
                }
                wk3Var.setVisibility(i2);
                return;
            case 24:
                String str2 = (String) this.c;
                boolean z19 = this.b;
                cf6.j.remove(str2);
                ArrayList arrayList = (ArrayList) cf6.k.remove(str2);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((yjf) obj).a(Boolean.valueOf(z19));
                    }
                }
                cf6.n();
                return;
            case 25:
                vg6 vg6Var = (vg6) this.c;
                if (!this.b) {
                    vg6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 26:
                ih6 ih6Var = (ih6) this.c;
                boolean z20 = this.b;
                if (!z20) {
                    ih6Var.O = Boolean.FALSE;
                }
                if (!ih6Var.b.isEmpty()) {
                    if (z20) {
                        try {
                            ((oh2) a.i()).getLastLocation(new zg6(ih6Var, (byte) 1));
                            ((oh2) a.i()).requestLocationUpdates(ih6Var.R, ih6Var.r);
                            return;
                        } catch (Throwable th) {
                            qe4.g(th, true);
                            return;
                        }
                    }
                    ih6Var.p();
                    return;
                }
                return;
            case 27:
                tl6 tl6Var = (tl6) this.c;
                if (!this.b) {
                    tl6Var.a0.setVisibility(8);
                    return;
                }
                return;
            case 28:
                i47 i47Var = (i47) this.c;
                boolean z21 = this.b;
                ArrayList arrayList2 = i47Var.c;
                boolean isEmpty = TextUtils.isEmpty(i47Var.t);
                String str3 = i47Var.t;
                i47Var.w = true;
                i47Var.A = false;
                if (isEmpty && !arrayList2.isEmpty()) {
                    csbVar = (csb) c50.g(1, arrayList2);
                } else {
                    csbVar = null;
                }
                if (csbVar == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z21) {
                    k47Var = new k47(i47Var, (byte) 1);
                }
                k47 k47Var2 = k47Var;
                if (isEmpty) {
                    pm.i3(k47Var2, 300L);
                }
                j47 j47Var = i47Var.i;
                long j2 = i47Var.j;
                LongSparseArray longSparseArray = i47Var.d;
                l47 l47Var = new l47(i47Var, isEmpty, k47Var2, str3, z);
                j47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str3);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(j47Var.currentAccount).n1(-j2);
                tLMethod.requested = true;
                tLMethod.limit = 30;
                if (!isEmpty2) {
                    tLMethod.q = str3;
                }
                if (csbVar == null) {
                    tLMethod.offset_user = new TLObject();
                } else {
                    tLMethod.offset_user = j47Var.getMessagesController().u1((s8d) longSparseArray.get(csbVar.user_id));
                    tLMethod.offset_date = csbVar.date;
                }
                i47Var.v = j47Var.getConnectionsManager().sendRequest(tLMethod, new yt0(j47Var, csbVar, isEmpty2, j2, l47Var, (byte) 2));
                return;
            default:
                gg7 gg7Var = (gg7) this.c;
                boolean z22 = this.b;
                gg7Var.M0 = null;
                gg7Var.N0.clear();
                gg7Var.getNotificationCenter().k(186, new Object[0]);
                if (z22) {
                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
