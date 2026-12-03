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
public final class xx3 implements Runnable {
    public final byte a;
    public final Object b;

    public xx3(o84 o84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = o84Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        qc4 qc4Var;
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
                t31.e();
                cq8 cq8Var = new cq8((e) new ov0((q18) this.b), 14, false);
                cq8Var.setOnDismissListener(new h5((byte) 6));
                cq8Var.show();
                return;
            case 1:
                ((jy3) this.b).F();
                return;
            case 2:
                qy3 qy3Var = (qy3) this.b;
                ArrayList arrayList2 = qy3Var.w;
                ArrayList arrayList3 = qy3Var.s;
                ry3 ry3Var = qy3Var.O;
                cz3 cz3Var = ry3Var.s;
                int i9 = cz3.y1;
                gw6 d0 = gw6.d0(cz3Var.a);
                String str = qy3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    qy3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    qy3Var.E.clear();
                    qy3Var.n.clear();
                    qy3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    qy3Var.y = j0.size() + qy3Var.y;
                    qy3Var.J = qy3Var.I;
                    qy3Var.f();
                    hy3 hy3Var = ry3Var.b;
                    int i10 = hy3.q3;
                    hy3Var.G1(0, 0);
                    ry3Var.f.c(false);
                    ry3Var.e.n(false);
                    return;
                } else if (ry3Var.a == 1 && sx3.d(qy3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = qy3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(cz3Var.a).sendRequest(tL_messages_getStickers, new py3(qy3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = ol.G0();
                    String[] strArr = qy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        gw6.d0(cz3Var.a).O(G0, false);
                    }
                    qy3Var.K = G0;
                    d0.X(G0, qy3Var.I, false, new bw2(qy3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                vy3 vy3Var = (vy3) ((b7) this.b).b;
                if (!vy3Var.n) {
                    vy3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                zy3 zy3Var = (zy3) ((yy3) this.b).b;
                ArrayList arrayList4 = zy3Var.o;
                if (!arrayList4.isEmpty()) {
                    zy3Var.l.e(true, 0.0f);
                    int i11 = zy3Var.k + 1;
                    zy3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        zy3Var.k = 0;
                    }
                    y89 y89Var = zy3Var.j;
                    y89Var.e((ea9) arrayList4.get(zy3Var.k));
                    zy3Var.j = zy3Var.i;
                    zy3Var.i = y89Var;
                    zy3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((k04) this.b).a(true, true);
                return;
            case 6:
                q24 q24Var = (q24) this.b;
                if (q24Var.a0.getEmojiView() != null) {
                    r44 emojiView = q24Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = mz3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i12);
                                emojiView.E(i12, ol.M(-9.0f));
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
                q34 q34Var = (q34) this.b;
                r34 r34Var = q34Var.a;
                if (!r34Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    r34Var.G.W.d(true);
                    r34Var.F(new c24(q34Var, arrayList5, (byte) 3), arrayList5, true);
                    return;
                }
                return;
            case 8:
                j34 j34Var = (j34) this.b;
                j34Var.x.f = true;
                j34Var.a(true);
                return;
            case 9:
                ol.Q3(((f44) this.b).h, true, true);
                return;
            case 10:
                t84 t84Var = (t84) this.b;
                ix4 ix4Var = t84Var.C;
                Context context = t84Var.e;
                String str2 = gic.a;
                int generateAudioSessionId = g10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ix4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((smb) ix4Var.c).a.getLooper()) {
                    obj = ix4Var.e;
                } else {
                    if (myLooper == ((smb) ix4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v2f.p(z);
                    obj = ix4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ix4Var.f = valueOf;
                    we0 we0Var = new we0(ix4Var, valueOf, (byte) 0);
                    smb smbVar = (smb) ix4Var.c;
                    if (smbVar.a.getLooper().getThread().isAlive()) {
                        smbVar.e(we0Var);
                    }
                    smb smbVar2 = t84Var.l.h;
                    rmb b = smbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = smbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                t84 t84Var2 = ((o84) this.b).a;
                t84Var2.q1(null);
                t84Var2.f1(0, 0);
                return;
            case 12:
                rl8 rl8Var = (rl8) this.b;
                try {
                    synchronized (rl8Var) {
                    }
                    rl8Var.a.d(rl8Var.c, rl8Var.d);
                    rl8Var.a(true);
                    return;
                } catch (f84 e) {
                    amd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    jnb.h(e);
                    return;
                }
            case 13:
                new nwa(((qh5) this.b).getContext()).show();
                return;
            case 14:
                int i13 = 0;
                qa4 qa4Var = (qa4) this.b;
                LongSparseArray longSparseArray = qa4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    qa4Var.d.addAll(arrayList6);
                    pac pacVar = new pac(qa4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        pacVar.a(new ArrayList());
                    } else {
                        oj7 a0 = oj7.a0(qa4Var.a);
                        a0.a.c(new dx2(a0, arrayList6, pacVar, (byte) 23));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((nc4) this.b).b();
                return;
            case 16:
                ((uc4) this.b).a();
                return;
            case 17:
                String str3 = "feed.likePost";
                ad4 ad4Var = (ad4) this.b;
                HashMap hashMap2 = ad4Var.c;
                tc4 tc4Var = ad4Var.a;
                String str4 = tc4Var.a;
                ArrayList arrayList7 = ad4Var.b;
                ad4Var.h = false;
                ad4Var.g = false;
                if (!ad4Var.f) {
                    ad4Var.b();
                    int i15 = xgc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(vc4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = vc4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        yc4 yc4Var = (yc4) it.next();
                        int i17 = g - yc4Var.j;
                        Integer num = yc4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            yc4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(yc4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        ad4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            int i19 = i18 + 1;
                            yc4 yc4Var2 = (yc4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(yc4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(yc4Var2);
                            i18 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(ad4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            yc4 yc4Var3 = (yc4) arrayList7.get(i20);
                            if (yc4Var3.g.equals("feed.likePost") || yc4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        ad4Var.f = true;
                        int i21 = ad4Var.k + 1;
                        ad4Var.k = i21;
                        jf jfVar = new jf(ad4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(vc4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            vc4.e.postRunnable(new sc4(jfVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                yc4 yc4Var4 = (yc4) obj3;
                                int i25 = size3;
                                long j2 = yc4Var4.a;
                                wc4 wc4Var = yc4Var4.f;
                                i2 = i8;
                                int i26 = yc4Var4.d;
                                String str5 = str3;
                                i = i21;
                                TLRPC.InputPeer j3 = vc4.j(i22, j2, yc4Var4.b, yc4Var4.k, yc4Var4.l);
                                if (j3 == null) {
                                    vc4.e.postRunnable(new sc4(jfVar, (byte) 1), 0L);
                                } else if (!yc4Var4.g.equals(str5) && !yc4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = yc4Var4.g;
                                    tL_inputFeedEvent.surface = yc4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (wc4Var != null) {
                                        String str6 = wc4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = wc4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = wc4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = yc4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = yc4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = yc4Var4.j;
                                    tL_inputFeedEvent.random_id = yc4Var4.c;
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
                                    if (yc4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i27 = i22;
                                    ol.d3(new nb7(tc4Var, iArr, i27, tL_messages_reportFeedEvents, jfVar, (byte) 14));
                                    qc4Var = new qc4((byte) 1, i27, iArr);
                                    vc4.e.postRunnable(new dt6(ad4Var, i, qc4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i272 = i22;
                            ol.d3(new nb7(tc4Var, iArr2, i272, tL_messages_reportFeedEvents, jfVar, (byte) 14));
                            qc4Var = new qc4((byte) 1, i272, iArr2);
                            vc4.e.postRunnable(new dt6(ad4Var, i, qc4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        qc4Var = null;
                        vc4.e.postRunnable(new dt6(ad4Var, i, qc4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 19:
                af4 af4Var = (af4) this.b;
                af4Var.c();
                try {
                    af4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    af4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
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
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((jg4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 22:
                ((ch4) this.b).j0(true);
                return;
            case 23:
                ((ah4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 24:
                zi4 zi4Var = (zi4) ((yi4) this.b).g;
                ArrayList arrayList12 = zi4Var.h;
                if (!xgc.h(xgc.t0).p()) {
                    for (int i29 = 0; i29 < arrayList12.size(); i29++) {
                        if (((vi4) arrayList12.get(i29)).e && i29 != 0) {
                            p30 p30Var = zi4Var.J;
                            zi4 zi4Var2 = (zi4) p30Var.e;
                            ArrayList arrayList13 = zi4Var2.h;
                            SparseIntArray sparseIntArray2 = zi4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i29 >= 0 && i29 < size5) {
                                ArrayList T0 = yg7.s1(xgc.t0).T0();
                                int i30 = sparseIntArray2.get(i29);
                                int i31 = ((vi4) arrayList13.get(i29)).a;
                                for (int i32 = i29 - 1; i32 >= 0; i32--) {
                                    sparseIntArray2.put(i32 + 1, sparseIntArray2.get(i32));
                                }
                                eg7 eg7Var = (eg7) T0.remove(i29);
                                eg7Var.f = 0;
                                T0.add(0, eg7Var);
                                sparseIntArray2.put(0, i30);
                                arrayList13.add(0, (vi4) arrayList13.remove(i29));
                                ((vi4) arrayList13.get(0)).a = i31;
                                for (int i33 = 0; i33 <= i29; i33++) {
                                    ((vi4) arrayList13.get(i33)).a = i33;
                                    ((eg7) T0.get(i33)).f = i33;
                                }
                                for (int i34 = 0; i34 <= i29; i34++) {
                                    if (zi4Var2.L == i34) {
                                        if (i34 == i29) {
                                            i7 = 0;
                                        } else {
                                            i7 = i34 + 1;
                                        }
                                        zi4Var2.M = i7;
                                        zi4Var2.L = i7;
                                    }
                                    if (zi4Var2.s0 == i34) {
                                        if (i34 == i29) {
                                            i6 = 0;
                                        } else {
                                            i6 = i34 + 1;
                                        }
                                        zi4Var2.t0 = i6;
                                        zi4Var2.s0 = i6;
                                    }
                                }
                                p30Var.j(i29, 0);
                                zi4Var2.K.r(((vi4) arrayList13.get(i29)).a, i31);
                                zi4Var2.o();
                                zi4Var2.E = true;
                                zi4Var2.G.setItemAnimator(zi4Var2.u0);
                            }
                            zi4Var.G.z0(0);
                            zi4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 25:
                tj4 tj4Var = (tj4) this.b;
                ol.r(tj4Var.o0);
                tj4Var.a.a(false, true);
                return;
            case 26:
                tj4 tj4Var2 = ((hj4) this.b).a;
                tj4Var2.h(tj4Var2.F, tj4Var2.G, tj4Var2.I, tj4Var2.H, tj4Var2.E, tj4Var2.K, tj4Var2.x, false);
                return;
            case 27:
                ((FiltersSetupActivity) ((ru) this.b).g3).getMessagesController().p3();
                return;
            case 28:
                yj4 yj4Var = (yj4) this.b;
                yj4Var.s.a();
                yj4Var.n.invalidate();
                yj4Var.I.g0(true);
                return;
            default:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((yi4) this.b).g;
                if (!xgc.h(xgc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i35 = 0;
                    while (true) {
                        if (i35 < T02.size()) {
                            if (((eg7) T02.get(i35)).d() && i35 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList14 = filtersSetupActivity2.getMessagesController().G0;
                                if (i35 >= 0 && i35 < arrayList14.size()) {
                                    arrayList14.add(0, (eg7) arrayList14.remove(i35));
                                    for (int i36 = 0; i36 <= i35; i36++) {
                                        ((eg7) arrayList14.get(i36)).f = i36;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                b41.b0(filtersSetupActivity).J(2131624018, ol.T2(of6.a0("LimitReachedReorderFolder", null, 2131748687, of6.M0(2131750764, null))), of6.M0(2131746749, null), 5000, false, new wj4(filtersSetupActivity, (byte) 2)).j();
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

    public xx3(d94 d94Var, rl8 rl8Var) {
        this.a = (byte) 12;
        this.b = rl8Var;
    }

    public xx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
