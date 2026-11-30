package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.CancellationSignal;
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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class xw3 implements Runnable {
    public final byte a;
    public final Object b;

    public xw3(y64 y64Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 9;
        this.b = y64Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        bb4 bb4Var;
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
                zw3 zw3Var = (zw3) this.b;
                ArrayList arrayList2 = zw3Var.w;
                ArrayList arrayList3 = zw3Var.s;
                ax3 ax3Var = zw3Var.O;
                lx3 lx3Var = ax3Var.s;
                int i9 = lx3.C1;
                qu6 d0 = qu6.d0(lx3Var.a);
                String str = zw3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    zw3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    zw3Var.E.clear();
                    zw3Var.n.clear();
                    zw3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    zw3Var.y = j0.size() + zw3Var.y;
                    zw3Var.J = zw3Var.I;
                    zw3Var.f();
                    pw3 pw3Var = ax3Var.b;
                    int i10 = pw3.q3;
                    pw3Var.C1(0, 0);
                    ax3Var.f.c(false);
                    ax3Var.e.n(false);
                    return;
                } else if (ax3Var.a == 1 && bw3.d(zw3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = zw3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(lx3Var.a).sendRequest(tL_messages_getStickers, new yw3(zw3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = hl.G0();
                    String[] strArr = zw3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        qu6.d0(lx3Var.a).O(G0, false);
                    }
                    zw3Var.K = G0;
                    d0.X(G0, zw3Var.I, false, new pu2(zw3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 1:
                ex3 ex3Var = (ex3) ((b7) this.b).b;
                if (!ex3Var.n) {
                    ex3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 2:
                ix3 ix3Var = (ix3) ((hx3) this.b).b;
                ArrayList arrayList4 = ix3Var.o;
                if (!arrayList4.isEmpty()) {
                    ix3Var.l.e(true, 0.0f);
                    int i11 = ix3Var.k + 1;
                    ix3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        ix3Var.k = 0;
                    }
                    d79 d79Var = ix3Var.j;
                    d79Var.e((k89) arrayList4.get(ix3Var.k));
                    ix3Var.j = ix3Var.i;
                    ix3Var.i = d79Var;
                    ix3Var.p.invalidate();
                    return;
                }
                return;
            case 3:
                ((ty3) this.b).a(true, true);
                return;
            case 4:
                z04 z04Var = (z04) this.b;
                if (z04Var.a0.getEmojiView() != null) {
                    a34 emojiView = z04Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = vx3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.F0();
                                emojiView.U(i12);
                                emojiView.E(i12, hl.M(-9.0f));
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
            case 5:
                z14 z14Var = (z14) this.b;
                a24 a24Var = z14Var.a;
                if (!a24Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    a24Var.G.W.d(true);
                    a24Var.F(new hy3(z14Var, arrayList5, (byte) 4), arrayList5, true);
                    return;
                }
                return;
            case 6:
                s14 s14Var = (s14) this.b;
                s14Var.x.f = true;
                s14Var.a(true);
                return;
            case 7:
                hl.Q3(((o24) this.b).h, true, true);
                return;
            case 8:
                d74 d74Var = (d74) this.b;
                sv4 sv4Var = d74Var.C;
                Context context = d74Var.e;
                String str2 = egc.a;
                int generateAudioSessionId = i00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sv4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((ukb) sv4Var.c).a.getLooper()) {
                    obj = sv4Var.e;
                } else {
                    if (myLooper == ((ukb) sv4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u0f.p(z);
                    obj = sv4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sv4Var.f = valueOf;
                    zd0 zd0Var = new zd0(sv4Var, valueOf, (byte) 0);
                    ukb ukbVar = (ukb) sv4Var.c;
                    if (ukbVar.a.getLooper().getThread().isAlive()) {
                        ukbVar.e(zd0Var);
                    }
                    ukb ukbVar2 = d74Var.l.h;
                    tkb b = ukbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = ukbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 9:
                d74 d74Var2 = ((y64) this.b).a;
                d74Var2.q1(null);
                d74Var2.f1(0, 0);
                return;
            case 10:
                wj8 wj8Var = (wj8) this.b;
                try {
                    synchronized (wj8Var) {
                    }
                    wj8Var.a.d(wj8Var.c, wj8Var.d);
                    wj8Var.a(true);
                    return;
                } catch (p64 e) {
                    xjd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    llb.h(e);
                    return;
                }
            case 11:
                new qua(((zf5) this.b).getContext()).show();
                return;
            case 12:
                int i13 = 0;
                b94 b94Var = (b94) this.b;
                LongSparseArray longSparseArray = b94Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    b94Var.d.addAll(arrayList6);
                    p8c p8cVar = new p8c(b94Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        p8cVar.a(new ArrayList());
                    } else {
                        uh7 a0 = uh7.a0(b94Var.a);
                        a0.a.c(new nv2(a0, arrayList6, p8cVar, (byte) 24));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 13:
                ((ya4) this.b).b();
                return;
            case 14:
                ((fb4) this.b).a();
                return;
            case 15:
                String str3 = "feed.likePost";
                lb4 lb4Var = (lb4) this.b;
                HashMap hashMap2 = lb4Var.c;
                eb4 eb4Var = lb4Var.a;
                String str4 = eb4Var.a;
                ArrayList arrayList7 = lb4Var.b;
                lb4Var.h = false;
                lb4Var.g = false;
                if (!lb4Var.f) {
                    lb4Var.b();
                    int i15 = wec.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(gb4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = gb4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        jb4 jb4Var = (jb4) it.next();
                        int i17 = g - jb4Var.j;
                        Integer num = jb4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            jb4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(jb4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        lb4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            jb4 jb4Var2 = (jb4) obj2;
                            int i19 = size2;
                            if (hashMap2.containsKey(Long.valueOf(jb4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(jb4Var2);
                            size2 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(lb4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            jb4 jb4Var3 = (jb4) arrayList7.get(i20);
                            if (jb4Var3.g.equals("feed.likePost") || jb4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        lb4Var.f = true;
                        int i21 = lb4Var.k + 1;
                        lb4Var.k = i21;
                        bf bfVar = new bf(lb4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(gb4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            gb4.e.postRunnable(new db4(bfVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                int i25 = i24 + 1;
                                jb4 jb4Var4 = (jb4) obj3;
                                long j2 = jb4Var4.a;
                                hb4 hb4Var = jb4Var4.f;
                                i2 = i8;
                                int i26 = jb4Var4.d;
                                String str5 = str3;
                                int i27 = size3;
                                i = i21;
                                TLRPC.InputPeer j3 = gb4.j(i22, j2, jb4Var4.b, jb4Var4.k, jb4Var4.l);
                                if (j3 == null) {
                                    gb4.e.postRunnable(new db4(bfVar, (byte) 1), 0L);
                                } else if (!jb4Var4.g.equals(str5) && !jb4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = jb4Var4.g;
                                    tL_inputFeedEvent.surface = jb4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (hb4Var != null) {
                                        String str6 = hb4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = hb4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = hb4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = jb4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = jb4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = jb4Var4.j;
                                    tL_inputFeedEvent.random_id = jb4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    size3 = i27;
                                    str3 = str5;
                                    i8 = i2;
                                    i24 = i25;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (jb4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i28 = i22;
                                    hl.d3(new u97(eb4Var, iArr, i28, tL_messages_reportFeedEvents, bfVar, (byte) 14));
                                    bb4Var = new bb4((byte) 1, i28, iArr);
                                    gb4.e.postRunnable(new nr6(lb4Var, i, bb4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i282 = i22;
                            hl.d3(new u97(eb4Var, iArr2, i282, tL_messages_reportFeedEvents, bfVar, (byte) 14));
                            bb4Var = new bb4((byte) 1, i282, iArr2);
                            gb4.e.postRunnable(new nr6(lb4Var, i, bb4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        bb4Var = null;
                        gb4.e.postRunnable(new nr6(lb4Var, i, bb4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 17:
                kd4 kd4Var = (kd4) this.b;
                kd4Var.c();
                try {
                    kd4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    kd4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 18:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = xrb.F;
                int size4 = arrayList11.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    TLRPC.TL_theme tL_theme2 = ((wrb) arrayList11.get(i29)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            xrb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 19:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((te4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 20:
                ((mf4) this.b).i0(true);
                return;
            case 21:
                ((kf4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 22:
                ih4 ih4Var = (ih4) ((hh4) this.b).g;
                ArrayList arrayList12 = ih4Var.h;
                if (!wec.h(wec.t0).p()) {
                    for (int i30 = 0; i30 < arrayList12.size(); i30++) {
                        if (((eh4) arrayList12.get(i30)).e && i30 != 0) {
                            s20 s20Var = ih4Var.J;
                            ih4 ih4Var2 = (ih4) s20Var.e;
                            ArrayList arrayList13 = ih4Var2.h;
                            SparseIntArray sparseIntArray2 = ih4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i30 >= 0 && i30 < size5) {
                                ArrayList T0 = ef7.s1(wec.t0).T0();
                                int i31 = sparseIntArray2.get(i30);
                                int i32 = ((eh4) arrayList13.get(i30)).a;
                                for (int i33 = i30 - 1; i33 >= 0; i33--) {
                                    sparseIntArray2.put(i33 + 1, sparseIntArray2.get(i33));
                                }
                                ke7 ke7Var = (ke7) T0.remove(i30);
                                ke7Var.f = 0;
                                T0.add(0, ke7Var);
                                sparseIntArray2.put(0, i31);
                                arrayList13.add(0, (eh4) arrayList13.remove(i30));
                                ((eh4) arrayList13.get(0)).a = i32;
                                for (int i34 = 0; i34 <= i30; i34++) {
                                    ((eh4) arrayList13.get(i34)).a = i34;
                                    ((ke7) T0.get(i34)).f = i34;
                                }
                                for (int i35 = 0; i35 <= i30; i35++) {
                                    if (ih4Var2.L == i35) {
                                        if (i35 == i30) {
                                            i7 = 0;
                                        } else {
                                            i7 = i35 + 1;
                                        }
                                        ih4Var2.M = i7;
                                        ih4Var2.L = i7;
                                    }
                                    if (ih4Var2.s0 == i35) {
                                        if (i35 == i30) {
                                            i6 = 0;
                                        } else {
                                            i6 = i35 + 1;
                                        }
                                        ih4Var2.t0 = i6;
                                        ih4Var2.s0 = i6;
                                    }
                                }
                                s20Var.j(i30, 0);
                                ih4Var2.K.m(((eh4) arrayList13.get(i30)).a, i32);
                                ih4Var2.o();
                                ih4Var2.E = true;
                                ih4Var2.G.setItemAnimator(ih4Var2.u0);
                            }
                            ih4Var.G.y0(0);
                            ih4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                ci4 ci4Var = (ci4) this.b;
                hl.r(ci4Var.o0);
                ci4Var.a.a(false, true);
                return;
            case 24:
                ci4 ci4Var2 = ((ph4) this.b).a;
                ci4Var2.h(ci4Var2.F, ci4Var2.G, ci4Var2.I, ci4Var2.H, ci4Var2.E, ci4Var2.K, ci4Var2.x, false);
                return;
            case 25:
                ((FiltersSetupActivity) ((fu) this.b).g3).getMessagesController().q3();
                return;
            case 26:
                ii4 ii4Var = (ii4) this.b;
                ii4Var.s.a();
                ii4Var.n.invalidate();
                ii4Var.I.f0(true);
                return;
            case 27:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((hh4) this.b).g;
                if (!wec.h(wec.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i36 = 0;
                    while (true) {
                        if (i36 < T02.size()) {
                            if (((ke7) T02.get(i36)).d() && i36 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList14 = filtersSetupActivity2.getMessagesController().G0;
                                if (i36 >= 0 && i36 < arrayList14.size()) {
                                    arrayList14.add(0, (ke7) arrayList14.remove(i36));
                                    for (int i37 = 0; i37 <= i36; i37++) {
                                        ((ke7) arrayList14.get(i37)).f = i37;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.f0(true);
                                }
                                filtersSetupActivity.a.y0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                e31.b0(filtersSetupActivity).J(2131624018, hl.T2(xd6.a0("LimitReachedReorderFolder", null, 2131748690, xd6.M0(2131750764, null))), xd6.M0(2131746754, null), 5000, false, new fi4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i36++;
                            }
                        }
                    }
                }
                filtersSetupActivity.e0(null);
                return;
            case 28:
                ((CancellationSignal) this.b).cancel();
                return;
            default:
                uk4 uk4Var = (uk4) this.b;
                if (!uk4Var.c) {
                    uk4Var.setLayerType(0, null);
                    return;
                }
                return;
        }
    }

    public xw3(n74 n74Var, wj8 wj8Var) {
        this.a = (byte) 10;
        this.b = wj8Var;
    }

    public xw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
