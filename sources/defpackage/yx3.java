package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class yx3 implements Runnable {
    public final byte a;
    public final Object b;

    public yx3(p84 p84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = p84Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        rc4 rc4Var;
        int i3;
        int i4;
        long j;
        ArrayList arrayList;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        int i8 = 0;
        switch (this.a) {
            case 0:
                u31.e();
                dq8 dq8Var = new dq8((e) new pv0((r18) this.b), 14, false);
                dq8Var.setOnDismissListener(new h5((byte) 6));
                dq8Var.show();
                return;
            case 1:
                ((ky3) this.b).F();
                return;
            case 2:
                ry3 ry3Var = (ry3) this.b;
                ArrayList arrayList2 = ry3Var.w;
                ArrayList arrayList3 = ry3Var.s;
                sy3 sy3Var = ry3Var.O;
                dz3 dz3Var = sy3Var.s;
                int i9 = dz3.y1;
                iw6 d0 = iw6.d0(dz3Var.a);
                String str = ry3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    ry3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    ry3Var.E.clear();
                    ry3Var.n.clear();
                    ry3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    ry3Var.y = j0.size() + ry3Var.y;
                    ry3Var.J = ry3Var.I;
                    ry3Var.f();
                    iy3 iy3Var = sy3Var.b;
                    int i10 = iy3.q3;
                    iy3Var.G1(0, 0);
                    sy3Var.f.c(false);
                    sy3Var.e.n(false);
                    return;
                } else if (sy3Var.a == 1 && tx3.d(ry3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = ry3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(dz3Var.a).sendRequest(tL_messages_getStickers, new qy3(ry3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = pl.G0();
                    String[] strArr = ry3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        iw6.d0(dz3Var.a).O(G0, false);
                    }
                    ry3Var.K = G0;
                    d0.X(G0, ry3Var.I, false, new cw2(ry3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                wy3 wy3Var = (wy3) ((b7) this.b).b;
                if (!wy3Var.n) {
                    wy3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                az3 az3Var = (az3) ((zy3) this.b).b;
                ArrayList arrayList4 = az3Var.o;
                if (!arrayList4.isEmpty()) {
                    az3Var.l.e(true, 0.0f);
                    int i11 = az3Var.k + 1;
                    az3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        az3Var.k = 0;
                    }
                    z89 z89Var = az3Var.j;
                    z89Var.e((ga9) arrayList4.get(az3Var.k));
                    az3Var.j = az3Var.i;
                    az3Var.i = z89Var;
                    az3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((l04) this.b).a(true, true);
                return;
            case 6:
                r24 r24Var = (r24) this.b;
                if (r24Var.a0.getEmojiView() != null) {
                    s44 emojiView = r24Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = nz3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i12);
                                emojiView.E(i12, pl.M(-9.0f));
                                emojiView.j(0, null);
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                r34 r34Var = (r34) this.b;
                s34 s34Var = r34Var.a;
                if (!s34Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    s34Var.G.W.d(true);
                    s34Var.F(new d24(r34Var, arrayList5, (byte) 3), arrayList5, true);
                    return;
                }
                return;
            case 8:
                k34 k34Var = (k34) this.b;
                k34Var.x.f = true;
                k34Var.a(true);
                return;
            case 9:
                pl.R3(((g44) this.b).h, true, true);
                return;
            case 10:
                u84 u84Var = (u84) this.b;
                kx4 kx4Var = u84Var.C;
                Context context = u84Var.e;
                String str2 = hic.a;
                int generateAudioSessionId = h10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                kx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((tmb) kx4Var.c).a.getLooper()) {
                    obj = kx4Var.e;
                } else {
                    if (myLooper == ((tmb) kx4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v2f.p(z);
                    obj = kx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    kx4Var.f = valueOf;
                    xe0 xe0Var = new xe0(kx4Var, valueOf, (byte) 0);
                    tmb tmbVar = (tmb) kx4Var.c;
                    if (tmbVar.a.getLooper().getThread().isAlive()) {
                        tmbVar.e(xe0Var);
                    }
                    tmb tmbVar2 = u84Var.l.h;
                    smb b = tmbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = tmbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                u84 u84Var2 = ((p84) this.b).a;
                u84Var2.q1(null);
                u84Var2.f1(0, 0);
                return;
            case 12:
                sl8 sl8Var = (sl8) this.b;
                try {
                    synchronized (sl8Var) {
                    }
                    sl8Var.a.d(sl8Var.c, sl8Var.d);
                    sl8Var.a(true);
                    return;
                } catch (g84 e) {
                    amd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    knb.h(e);
                    return;
                }
            case 13:
                new owa(((sh5) this.b).getContext()).show();
                return;
            case 14:
                int i13 = 0;
                ra4 ra4Var = (ra4) this.b;
                LongSparseArray longSparseArray = ra4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    ra4Var.d.addAll(arrayList6);
                    qac qacVar = new qac(ra4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        qacVar.a(new ArrayList());
                    } else {
                        pj7 a0 = pj7.a0(ra4Var.a);
                        a0.a.b(new ex2(a0, arrayList6, qacVar, (byte) 23));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((oc4) this.b).b();
                return;
            case 16:
                ((vc4) this.b).a();
                return;
            case 17:
                String str3 = "feed.likePost";
                bd4 bd4Var = (bd4) this.b;
                HashMap hashMap2 = bd4Var.c;
                uc4 uc4Var = bd4Var.a;
                String str4 = uc4Var.a;
                ArrayList arrayList7 = bd4Var.b;
                bd4Var.h = false;
                bd4Var.g = false;
                if (!bd4Var.f) {
                    bd4Var.b();
                    int i15 = ygc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(wc4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = wc4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        zc4 zc4Var = (zc4) it.next();
                        int i17 = g - zc4Var.j;
                        Integer num = zc4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            zc4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(zc4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        bd4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            int i19 = i18 + 1;
                            zc4 zc4Var2 = (zc4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(zc4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(zc4Var2);
                            i18 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(bd4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            zc4 zc4Var3 = (zc4) arrayList7.get(i20);
                            if (zc4Var3.g.equals("feed.likePost") || zc4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        bd4Var.f = true;
                        int i21 = bd4Var.k + 1;
                        bd4Var.k = i21;
                        kf kfVar = new kf(bd4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(wc4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            wc4.e.postRunnable(new tc4(kfVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                zc4 zc4Var4 = (zc4) obj3;
                                int i25 = size3;
                                long j2 = zc4Var4.a;
                                xc4 xc4Var = zc4Var4.f;
                                i2 = i8;
                                int i26 = zc4Var4.d;
                                String str5 = str3;
                                i = i21;
                                TLRPC.InputPeer j3 = wc4.j(i22, j2, zc4Var4.b, zc4Var4.k, zc4Var4.l);
                                if (j3 == null) {
                                    wc4.e.postRunnable(new tc4(kfVar, (byte) 1), 0L);
                                } else if (!zc4Var4.g.equals(str5) && !zc4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = zc4Var4.g;
                                    tL_inputFeedEvent.surface = zc4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (xc4Var != null) {
                                        String str6 = xc4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = xc4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = i2;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            j = l.longValue();
                                        } else {
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = xc4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = zc4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = zc4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = zc4Var4.j;
                                    tL_inputFeedEvent.random_id = zc4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    str3 = str5;
                                    size3 = i25;
                                    i8 = i2;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (zc4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i27 = i22;
                                    pl.e3(new ob7(uc4Var, iArr, i27, tL_messages_reportFeedEvents, kfVar, (byte) 14));
                                    rc4Var = new rc4((byte) 1, i27, iArr);
                                    wc4.e.postRunnable(new ft6(bd4Var, i, rc4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i272 = i22;
                            pl.e3(new ob7(uc4Var, iArr2, i272, tL_messages_reportFeedEvents, kfVar, (byte) 14));
                            rc4Var = new rc4((byte) 1, i272, iArr2);
                            wc4.e.postRunnable(new ft6(bd4Var, i, rc4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        rc4Var = null;
                        wc4.e.postRunnable(new ft6(bd4Var, i, rc4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 19:
                cf4 cf4Var = (cf4) this.b;
                cf4Var.c();
                try {
                    cf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    cf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 20:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = wtb.F;
                int size4 = arrayList11.size();
                for (int i28 = 0; i28 < size4; i28++) {
                    TLRPC.TL_theme tL_theme2 = ((vtb) arrayList11.get(i28)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            wtb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 21:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((kg4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 22:
                ((dh4) this.b).j0(true);
                return;
            case 23:
                ((bh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 24:
                aj4 aj4Var = (aj4) ((zi4) this.b).g;
                ArrayList arrayList12 = aj4Var.h;
                if (!ygc.h(ygc.t0).p()) {
                    for (int i29 = 0; i29 < arrayList12.size(); i29++) {
                        if (((wi4) arrayList12.get(i29)).e && i29 != 0) {
                            q30 q30Var = aj4Var.J;
                            aj4 aj4Var2 = (aj4) q30Var.e;
                            ArrayList arrayList13 = aj4Var2.h;
                            SparseIntArray sparseIntArray2 = aj4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i29 >= 0 && i29 < size5) {
                                ArrayList T0 = ah7.s1(ygc.t0).T0();
                                int i30 = sparseIntArray2.get(i29);
                                int i31 = ((wi4) arrayList13.get(i29)).a;
                                for (int i32 = i29 - 1; i32 >= 0; i32--) {
                                    sparseIntArray2.put(i32 + 1, sparseIntArray2.get(i32));
                                }
                                gg7 gg7Var = (gg7) T0.remove(i29);
                                gg7Var.f = 0;
                                T0.add(0, gg7Var);
                                sparseIntArray2.put(0, i30);
                                arrayList13.add(0, (wi4) arrayList13.remove(i29));
                                ((wi4) arrayList13.get(0)).a = i31;
                                for (int i33 = 0; i33 <= i29; i33++) {
                                    ((wi4) arrayList13.get(i33)).a = i33;
                                    ((gg7) T0.get(i33)).f = i33;
                                }
                                for (int i34 = 0; i34 <= i29; i34++) {
                                    if (aj4Var2.L == i34) {
                                        if (i34 == i29) {
                                            i7 = 0;
                                        } else {
                                            i7 = i34 + 1;
                                        }
                                        aj4Var2.M = i7;
                                        aj4Var2.L = i7;
                                    }
                                    if (aj4Var2.s0 == i34) {
                                        if (i34 == i29) {
                                            i6 = 0;
                                        } else {
                                            i6 = i34 + 1;
                                        }
                                        aj4Var2.t0 = i6;
                                        aj4Var2.s0 = i6;
                                    }
                                }
                                q30Var.j(i29, 0);
                                aj4Var2.K.r(((wi4) arrayList13.get(i29)).a, i31);
                                aj4Var2.o();
                                aj4Var2.E = true;
                                aj4Var2.G.setItemAnimator(aj4Var2.u0);
                            }
                            aj4Var.G.z0(0);
                            aj4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 25:
                uj4 uj4Var = (uj4) this.b;
                pl.r(uj4Var.o0);
                uj4Var.a.a(false, true);
                return;
            case 26:
                uj4 uj4Var2 = ((ij4) this.b).a;
                uj4Var2.h(uj4Var2.F, uj4Var2.G, uj4Var2.I, uj4Var2.H, uj4Var2.E, uj4Var2.K, uj4Var2.x, false);
                return;
            case 27:
                ((FiltersSetupActivity) ((su) this.b).g3).getMessagesController().q3();
                return;
            case 28:
                zj4 zj4Var = (zj4) this.b;
                zj4Var.s.a();
                zj4Var.n.invalidate();
                zj4Var.I.g0(true);
                return;
            default:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((zi4) this.b).g;
                if (!ygc.h(ygc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i35 = 0;
                    while (true) {
                        if (i35 < T02.size()) {
                            if (((gg7) T02.get(i35)).d() && i35 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList14 = filtersSetupActivity2.getMessagesController().I0;
                                if (i35 >= 0 && i35 < arrayList14.size()) {
                                    arrayList14.add(0, (gg7) arrayList14.remove(i35));
                                    for (int i36 = 0; i36 <= i35; i36++) {
                                        ((gg7) arrayList14.get(i36)).f = i36;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                c41.b0(filtersSetupActivity).J(2131624018, pl.U2(qf6.a0("LimitReachedReorderFolder", null, 2131748687, qf6.M0(2131750764, null))), qf6.M0(2131746749, null), 5000, false, new xj4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i35++;
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
        }
    }

    public yx3(e94 e94Var, sl8 sl8Var) {
        this.a = (byte) 12;
        this.b = sl8Var;
    }

    public yx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
