package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class ytc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ytc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    private final void a() {
        kj4 kj4Var = (kj4) this.c;
        boolean z = this.b;
        for (Map.Entry entry : kj4Var.h.entrySet()) {
            dl4 dl4Var = (dl4) entry.getValue();
            if (dl4Var.m == 1) {
                Utilities.d.b(new ytc((byte) 18, dl4Var, z));
                cm.f3(new zk4(dl4Var, (byte) 2));
            }
        }
        for (Map.Entry entry2 : kj4Var.n.entrySet()) {
            dl4 dl4Var2 = (dl4) entry2.getValue();
            if (dl4Var2.m == 1) {
                Utilities.d.b(new ytc((byte) 18, dl4Var2, z));
                cm.f3(new zk4(dl4Var2, (byte) 2));
            }
        }
    }

    private final void b() {
        int i;
        dl4 dl4Var = (dl4) this.c;
        SparseIntArray sparseIntArray = dl4Var.p;
        boolean z = dl4Var.i;
        boolean z2 = this.b;
        if (z != z2) {
            dl4Var.i = z2;
            if (g31.a) {
                pj4.b("network changed to slow = " + dl4Var.i);
            }
            int i2 = 0;
            while (true) {
                i = 1;
                if (i2 >= sparseIntArray.size()) {
                    break;
                }
                ConnectionsManager.getInstance(dl4Var.a).cancelRequest(sparseIntArray.valueAt(i2), true);
                i2++;
            }
            sparseIntArray.clear();
            dl4Var.b();
            dl4Var.b = false;
            dl4Var.c = false;
            dl4Var.k = 0;
            dl4Var.r = 0;
            dl4Var.v = 0L;
            dl4Var.w = 0L;
            dl4Var.x = 0;
            dl4Var.y = null;
            dl4Var.z = null;
            dl4Var.A = null;
            dl4Var.K = 0;
            Arrays.fill(dl4Var.g, 0);
            dl4Var.N = 0;
            dl4Var.P = false;
            dl4Var.Q.clear();
            dl4Var.d++;
            if (!dl4Var.i) {
                i = 8;
            }
            for (int i3 = 0; i3 < i; i3++) {
                dl4Var.d();
            }
        }
    }

    private final void c() {
        jp6 jp6Var = (jp6) this.c;
        boolean z = this.b;
        if (!z) {
            jp6Var.O = Boolean.FALSE;
        }
        if (!jp6Var.b.isEmpty()) {
            if (z) {
                try {
                    ((re3) a.i()).getLastLocation(new cp6(jp6Var, (byte) 0));
                    ((re3) a.i()).requestLocationUpdates(jp6Var.R, jp6Var.r);
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            }
            jp6Var.p();
        }
    }

    private final void d() {
        ut6 ut6Var = (ut6) this.c;
        if (!this.b) {
            ut6Var.a0.setVisibility(8);
        }
    }

    private final void e() {
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        cd7 cd7Var = (cd7) this.c;
        ArrayList arrayList = cd7Var.c;
        boolean isEmpty = TextUtils.isEmpty(cd7Var.t);
        String str = cd7Var.t;
        cd7Var.w = true;
        cd7Var.A = false;
        tc7 tc7Var = null;
        if (isEmpty && !arrayList.isEmpty()) {
            tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) y40.g(1, arrayList);
        } else {
            tL_chatInviteImporter = null;
        }
        if (tL_chatInviteImporter == null) {
            z = true;
        } else {
            z = false;
        }
        if (isEmpty && z && this.b) {
            tc7Var = new tc7(cd7Var, (byte) 1);
        }
        if (isEmpty) {
            cm.g3(tc7Var, 300L);
        }
        sc7 sc7Var = cd7Var.i;
        long j = cd7Var.j;
        LongSparseArray longSparseArray = cd7Var.d;
        uc7 uc7Var = new uc7(cd7Var, isEmpty, tc7Var, str, z);
        sc7Var.getClass();
        boolean isEmpty2 = TextUtils.isEmpty(str);
        TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
        tL_messages_getChatInviteImporters.peer = ep7.s1(sc7Var.currentAccount).j1(-j);
        tL_messages_getChatInviteImporters.requested = true;
        tL_messages_getChatInviteImporters.limit = 30;
        if (!isEmpty2) {
            tL_messages_getChatInviteImporters.q = str;
            tL_messages_getChatInviteImporters.flags |= 4;
        }
        if (tL_chatInviteImporter == null) {
            tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            tL_messages_getChatInviteImporters.offset_user = sc7Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
            tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        cd7Var.v = sc7Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new ou0(sc7Var, tL_chatInviteImporter, isEmpty2, j, uc7Var, (byte) 2));
    }

    private final void f() {
        ep7 ep7Var = (ep7) this.c;
        ep7Var.M0 = null;
        ep7Var.N0.clear();
        ep7Var.getNotificationCenter().k(v18.P2, new Object[0]);
        if (this.b) {
            ep7Var.getNotificationCenter().k(v18.r, new Object[0]);
        }
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        i6c x0;
        boolean z2;
        long j;
        int i2;
        Object[] objArr;
        ?? r2;
        String str;
        char c = 4;
        TLRPC.User user = null;
        Bitmap bitmap = null;
        TLRPC.WallPaper wallPaper = null;
        switch (this.a) {
            case 0:
                ztc ztcVar = (ztc) this.c;
                boolean z3 = this.b;
                if (ztcVar.b) {
                    synchronized (ztcVar.a) {
                        try {
                            SharedPreferences.Editor edit = ztcVar.j().edit();
                            if (ztcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", ztc.w0);
                            }
                            edit.putBoolean("registeredForPush", ztcVar.d);
                            edit.putInt("lastSendMessageId", ztcVar.e);
                            edit.putInt("contactsSavedCount", ztcVar.h);
                            edit.putInt("lastBroadcastId", ztcVar.f);
                            edit.putInt("lastContactsSyncTime", ztcVar.r);
                            edit.putInt("lastHintsSyncTime", ztcVar.s);
                            edit.putBoolean("draftsLoaded", ztcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", ztcVar.x);
                            edit.putInt("ratingLoadTime", ztcVar.H);
                            edit.putInt("botRatingLoadTime", ztcVar.I);
                            edit.putInt("botGuestRatingLoadTime", ztcVar.J);
                            edit.putInt("webappRatingLoadTime", ztcVar.K);
                            edit.putBoolean("contactsReimported", ztcVar.L);
                            edit.putInt("loginTime", ztcVar.c0);
                            edit.putBoolean("syncContacts", ztcVar.Y);
                            edit.putBoolean("showCallsTab", ztcVar.a0);
                            edit.putBoolean("suggestContacts", ztcVar.Z);
                            edit.putBoolean("hasSecureData", ztcVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", ztcVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", ztcVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", ztcVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", ztcVar.M);
                            edit.putInt("sharingMyLocationUntil", ztcVar.U);
                            edit.putInt("lastMyLocationShareTime", ztcVar.V);
                            edit.putBoolean("filtersLoaded", ztcVar.T);
                            edit.putString("premiumGiftsStickerPack", ztcVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", ztcVar.j0);
                            edit.putString("genericAnimationsStickerPack", ztcVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", ztcVar.l0);
                            edit.putInt("6migrateOffsetId", ztcVar.N);
                            if (ztcVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", ztcVar.O);
                                edit.putLong("6migrateOffsetUserId", ztcVar.P);
                                edit.putLong("6migrateOffsetChatId", ztcVar.Q);
                                edit.putLong("6migrateOffsetChannelId", ztcVar.R);
                                edit.putLong("6migrateOffsetAccess", ztcVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = ztcVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    ztcVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            hwa.x();
                            if (ztcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                ztcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (ztcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    ztcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            pj4.g(e, true);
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
                String str2 = ovc.a;
                vc4 vc4Var = ((pc4) ((h50) ((yk2) this.c).c)).a;
                if (vc4Var.d0 != z6) {
                    vc4Var.d0 = z6;
                    vc4Var.m.e(23, new mc4((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                dt0 dt0Var = (dt0) this.c;
                boolean z7 = this.b;
                lxa lxaVar = dt0Var.J;
                if (z7) {
                    new gt0(lxaVar.a, on6.M0(2131746299, null), new di2(lxaVar, (byte) 7)).show();
                    return;
                } else {
                    lxaVar.b(dt0Var.a.E);
                    return;
                }
            case 5:
                ty0 ty0Var = (ty0) this.c;
                boolean z8 = this.b;
                ry0 ry0Var = ty0Var.I;
                ly0 ly0Var = ty0Var.H;
                if (ly0Var.getWebView() != null) {
                    ly0Var.getWebView().animate().cancel();
                    ly0Var.getWebView().animate().alpha(0.0f).start();
                }
                ry0Var.setLoadProgress(0.0f);
                ry0Var.setAlpha(1.0f);
                ry0Var.setVisibility(0);
                if (!z8) {
                    user = ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M));
                }
                ly0Var.setBotUser(user);
                if (!z8) {
                    ly0Var.p(ty0Var.L, ty0Var.M);
                }
                v18.f(ly0Var.Q).d(new yv0(ly0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                w11 w11Var = ((f21) this.c).d;
                boolean z10 = !z9;
                w11Var.getClass();
                if (z10) {
                    z = true;
                } else {
                    z = false;
                }
                w11Var.y = z;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753016;
                } else {
                    i = 2131748067;
                }
                l21.u(context, on6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                gxb gxbVar = ((kv1) this.c).b.v1;
                if (gxbVar != null && z11) {
                    gxbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                qb2 qb2Var = (qb2) this.c;
                if (this.b) {
                    ((ub2) qb2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ic2 ic2Var = (ic2) this.c;
                ic2Var.A0.autotranslation = this.b;
                ic2Var.getMessagesController().b4(ic2Var.A0, false);
                return;
            case 12:
                yh2 yh2Var = (yh2) this.c;
                boolean z12 = this.b;
                wh2 wh2Var = yh2Var.p1;
                if (wh2Var != null && wh2Var.d != null && !yh2Var.L) {
                    yh2Var.J0(z12, true);
                    if (yh2Var.E1 != null) {
                        yh2Var.H1 = true;
                        if (!yh2Var.E0()) {
                            wallPaper = yh2Var.q1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        a54 a54Var = yh2Var.E1.a;
                        boolean z13 = a54Var.a;
                        xw1 xw1Var = yh2Var.q1;
                        if (z13) {
                            xw1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            xw1Var.r(a54Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (cm.R1() && (x0 = yh2.x0(z12)) != null && x0 != j6c.I) {
                        if (z12 != yh2Var.s1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        yh2Var.b2 = z2;
                        yh2Var.N0(x0);
                    }
                    if (wh2Var.d != null) {
                        for (int i3 = 0; i3 < wh2Var.d.size(); i3++) {
                            ((xh2) wh2Var.d.get(i3)).c = z12 ? 1 : 0;
                        }
                        wh2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((vs2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                bp3 bp3Var = (bp3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = bp3Var.getParentActivity();
                if (z14) {
                    j = bp3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                ek.I(parentActivity, j, new fo3(bp3Var), bp3Var.getResourceProvider());
                return;
            case 16:
                t44 t44Var = (t44) this.c;
                if (!this.b) {
                    t44Var.H.setVisibility(8);
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                zl4 zl4Var = (zl4) this.c;
                zl4Var.j0(zl4Var.S, this.b);
                return;
            case 20:
                jv4 jv4Var = (jv4) this.c;
                jv4Var.U0(jv4Var.s2, this.b);
                return;
            case 21:
                a25 a25Var = (a25) this.c;
                if (!this.b) {
                    a25Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                yp5 yp5Var = (yp5) this.c;
                if (!this.b) {
                    yp5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z15 = this.b;
                no3 no3Var = ((xl6) this.c).b;
                if (z15) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                no3Var.setVisibility(i2);
                return;
            case 24:
                vo6 vo6Var = (vo6) this.c;
                if (!this.b) {
                    vo6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                v58 v58Var = (v58) this.c;
                boolean z16 = this.b;
                try {
                    HashMap hashMap = (HashMap) v58Var.c.e;
                    if (!z16) {
                        str = "style.json";
                    } else {
                        str = "style-dark.json";
                    }
                    String str3 = (String) hashMap.get(str);
                    if (str3 == null) {
                        str3 = (String) hashMap.get("style.json");
                    }
                    zw6 zw6Var = new zw6(str3);
                    int M = cm.M(277.0f);
                    int M2 = cm.M(195.0f);
                    long[] jArr = new long[4];
                    char c2 = 2;
                    long[] jArr2 = new long[2];
                    double[][][] dArr = v58.h;
                    int i4 = v58.n;
                    v58.n = i4 + 1;
                    double[][] dArr2 = dArr[i4 % 3];
                    int length = dArr2.length;
                    int i5 = 0;
                    while (i5 < length) {
                        try {
                            double[] dArr3 = dArr2[i5];
                            AtomicLong atomicLong = qw6.r;
                            long j2 = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            char c3 = c2;
                            char c4 = c;
                            long[] jArr3 = jArr2;
                            double[][] dArr4 = dArr2;
                            int i6 = length;
                            int i7 = i5;
                            uw6.a(new eac(v58Var.c, zw6Var, cm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr3[0] = (atomicLong.get() - j2) + jArr3[0];
                            eac eacVar = new eac(v58Var.c, zw6Var, cm.p);
                            long nanoTime2 = System.nanoTime();
                            uw6.a(eacVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            uw6.a(eacVar, dArr3[0], dArr3[1], M, M2);
                            jArr[c3] = (System.nanoTime() - nanoTime3) + jArr[c3];
                            long j3 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = uw6.a(new eac(v58Var.c, zw6Var, cm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr3[1] = (atomicLong.get() - j3) + jArr3[1];
                            i5 = i7 + 1;
                            jArr2 = jArr3;
                            dArr2 = dArr4;
                            length = i6;
                            c = c4;
                            c2 = c3;
                        } catch (Throwable th) {
                            th = th;
                            r2 = 1;
                            pj4.g(th, r2);
                            cm.f3(new u58(v58Var, th, r2));
                            return;
                        }
                    }
                    char c5 = c;
                    char c6 = c2;
                    long[] jArr4 = jArr2;
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Integer valueOf3 = Integer.valueOf(length2);
                    objArr = 1;
                    double d = length2;
                    try {
                        Double valueOf4 = Double.valueOf((jArr[0] / 1000000.0d) / d);
                        Double valueOf5 = Double.valueOf((jArr4[0] / 1024.0d) / d);
                        Double valueOf6 = Double.valueOf((jArr[1] / 1000000.0d) / d);
                        Double valueOf7 = Double.valueOf((jArr[c6] / 1000000.0d) / d);
                        Double valueOf8 = Double.valueOf((jArr[3] / 1000000.0d) / d);
                        Double valueOf9 = Double.valueOf((jArr4[1] / 1024.0d) / d);
                        Object[] objArr2 = new Object[9];
                        objArr2[0] = valueOf;
                        objArr2[1] = valueOf2;
                        objArr2[c6] = valueOf3;
                        objArr2[3] = valueOf4;
                        objArr2[c5] = valueOf5;
                        objArr2[5] = valueOf6;
                        objArr2[6] = valueOf7;
                        objArr2[7] = valueOf8;
                        objArr2[8] = valueOf9;
                        String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", objArr2);
                        Log.i("OfflineMap", format.replace('\n', ' '));
                        cm.f3(new ln7((Object) v58Var, format, (Object) bitmap, (byte) 23));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = objArr;
                        pj4.g(th, r2);
                        cm.f3(new u58(v58Var, th, r2));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objArr = 1;
                }
        }
    }
}
