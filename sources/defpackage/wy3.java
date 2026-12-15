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
public final class wy3 implements Runnable {
    public final byte a;
    public final Object b;

    public wy3(m94 m94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = m94Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        zd4 zd4Var;
        String str;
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
                e41.e();
                ut8 ut8Var = new ut8((e) new zv0((j58) this.b), 14, false);
                ut8Var.setOnDismissListener(new h5((byte) 6));
                ut8Var.show();
                return;
            case 1:
                ((iz3) this.b).F();
                return;
            case 2:
                pz3 pz3Var = (pz3) this.b;
                ArrayList arrayList2 = pz3Var.w;
                ArrayList arrayList3 = pz3Var.s;
                qz3 qz3Var = pz3Var.O;
                b04 b04Var = qz3Var.s;
                int i9 = b04.y1;
                sy6 d0 = sy6.d0(b04Var.a);
                String str2 = pz3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList j0 = d0.j0(7, false);
                    pz3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    pz3Var.E.clear();
                    pz3Var.n.clear();
                    pz3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    pz3Var.y = j0.size() + pz3Var.y;
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    gz3 gz3Var = qz3Var.b;
                    int i10 = gz3.r3;
                    gz3Var.G1(0, 0);
                    qz3Var.f.c(false);
                    qz3Var.e.n(false);
                    return;
                } else if (qz3Var.a == 1 && ry3.d(pz3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = pz3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(b04Var.a).sendRequest(tL_messages_getStickers, new oz3(pz3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] G0 = bm.G0();
                    String[] strArr = pz3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        sy6.d0(b04Var.a).O(G0, false);
                    }
                    pz3Var.K = G0;
                    d0.X(G0, pz3Var.I, false, new ww2(pz3Var, str2, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                uz3 uz3Var = (uz3) ((d7) this.b).b;
                if (!uz3Var.n) {
                    uz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                yz3 yz3Var = (yz3) ((xz3) this.b).b;
                ArrayList arrayList4 = yz3Var.o;
                if (!arrayList4.isEmpty()) {
                    yz3Var.l.e(true, 0.0f);
                    int i11 = yz3Var.k + 1;
                    yz3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        yz3Var.k = 0;
                    }
                    uc9 uc9Var = yz3Var.j;
                    uc9Var.e((ae9) arrayList4.get(yz3Var.k));
                    yz3Var.j = yz3Var.i;
                    yz3Var.i = uc9Var;
                    yz3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((i14) this.b).a(true, true);
                return;
            case 6:
                o34 o34Var = (o34) this.b;
                if (o34Var.a0.getEmojiView() != null) {
                    p54 emojiView = o34Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = l04.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.H0();
                                emojiView.V(i12);
                                emojiView.F(i12, bm.M(-9.0f));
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
                o44 o44Var = (o44) this.b;
                p44 p44Var = o44Var.a;
                if (!p44Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    p44Var.G.W.d(true);
                    p44Var.F(new a34(o44Var, arrayList5, (byte) 2), arrayList5, true);
                    return;
                }
                return;
            case 8:
                h44 h44Var = (h44) this.b;
                h44Var.x.f = true;
                h44Var.a(true);
                return;
            case 9:
                bm.S3(((d54) this.b).h, true, true);
                return;
            case 10:
                r94 r94Var = (r94) this.b;
                ty4 ty4Var = r94Var.C;
                Context context = r94Var.e;
                String str3 = smc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ty4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((erb) ty4Var.c).a.getLooper()) {
                    obj = ty4Var.e;
                } else {
                    if (myLooper == ((erb) ty4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o7f.p(z);
                    obj = ty4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ty4Var.f = valueOf;
                    if0 if0Var = new if0(ty4Var, valueOf, (byte) 0);
                    erb erbVar = (erb) ty4Var.c;
                    if (erbVar.a.getLooper().getThread().isAlive()) {
                        erbVar.e(if0Var);
                    }
                    erb erbVar2 = r94Var.l.h;
                    drb b = erbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = erbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                r94 r94Var2 = ((m94) this.b).a;
                r94Var2.q1(null);
                r94Var2.f1(0, 0);
                return;
            case 12:
                jp8 jp8Var = (jp8) this.b;
                try {
                    synchronized (jp8Var) {
                    }
                    jp8Var.a.d(jp8Var.c, jp8Var.d);
                    jp8Var.a(true);
                    return;
                } catch (d94 e) {
                    nqd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    vrb.c(e);
                    return;
                }
            case 13:
                new q0b(((jk5) this.b).getContext()).show();
                return;
            case 14:
                int i13 = 0;
                ob4 ob4Var = (ob4) this.b;
                LongSparseArray longSparseArray = ob4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    ob4Var.d.addAll(arrayList6);
                    bfc bfcVar = new bfc(ob4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        bfcVar.a(new ArrayList());
                    } else {
                        cm7 a0 = cm7.a0(ob4Var.a);
                        a0.a.b(new g33(a0, arrayList6, bfcVar, (byte) 21));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                vd4 vd4Var = (vd4) this.b;
                vd4Var.a(vd4Var.L);
                return;
            case 16:
                ((wd4) this.b).b();
                return;
            case 17:
                ((de4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                je4 je4Var = (je4) this.b;
                HashMap hashMap2 = je4Var.c;
                ce4 ce4Var = je4Var.a;
                String str5 = ce4Var.a;
                ArrayList arrayList7 = je4Var.b;
                je4Var.h = false;
                je4Var.g = false;
                if (!je4Var.f) {
                    je4Var.b();
                    int i15 = ilc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str5.equals(ee4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = ee4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        he4 he4Var = (he4) it.next();
                        int i17 = g - he4Var.j;
                        Integer num = he4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            he4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(he4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        je4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            int i19 = i18 + 1;
                            he4 he4Var2 = (he4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(he4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(he4Var2);
                            i18 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(je4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            he4 he4Var3 = (he4) arrayList7.get(i20);
                            if (he4Var3.g.equals("feed.likePost") || he4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        je4Var.f = true;
                        int i21 = je4Var.k + 1;
                        je4Var.k = i21;
                        wf wfVar = new wf(je4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str5.equals(ee4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            ee4.e.postRunnable(new be4(wfVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                he4 he4Var4 = (he4) obj3;
                                int i25 = size3;
                                long j2 = he4Var4.a;
                                i2 = i8;
                                fe4 fe4Var = he4Var4.f;
                                int i26 = he4Var4.d;
                                i = i21;
                                TLRPC.InputPeer j3 = ee4.j(i22, j2, he4Var4.b, he4Var4.k, he4Var4.l);
                                if (j3 == null) {
                                    ee4.e.postRunnable(new be4(wfVar, (byte) 1), 0L);
                                } else if (!he4Var4.g.equals("feed.likePost") && !he4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = he4Var4.g;
                                    tL_inputFeedEvent.surface = he4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (fe4Var != null) {
                                        String str6 = fe4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = fe4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = i2;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            str = str4;
                                            j = l.longValue();
                                        } else {
                                            str = str4;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = fe4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    } else {
                                        str = str4;
                                    }
                                    String str7 = he4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = he4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = he4Var4.j;
                                    tL_inputFeedEvent.random_id = he4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    size3 = i25;
                                    i8 = i2;
                                    str4 = str;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (he4Var4.g.equals("feed.likePost")) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    bm.f3(new de7(ce4Var, iArr, i22, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                                    zd4Var = new zd4((byte) 1, i22, iArr);
                                    ee4.e.postRunnable(new pv6(je4Var, i, zd4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            bm.f3(new de7(ce4Var, iArr2, i22, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                            zd4Var = new zd4((byte) 1, i22, iArr2);
                            ee4.e.postRunnable(new pv6(je4Var, i, zd4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        zd4Var = null;
                        ee4.e.postRunnable(new pv6(je4Var, i, zd4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                jg4 jg4Var = (jg4) this.b;
                jg4Var.c();
                try {
                    jg4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    jg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = gyb.F;
                int size4 = arrayList11.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    TLRPC.TL_theme tL_theme2 = ((fyb) arrayList11.get(i27)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            gyb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((rh4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((ki4) this.b).k0(true);
                return;
            case 24:
                ((ii4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                gk4 gk4Var = (gk4) ((fk4) this.b).g;
                ArrayList arrayList12 = gk4Var.h;
                if (!ilc.h(ilc.t0).p()) {
                    for (int i28 = 0; i28 < arrayList12.size(); i28++) {
                        if (((ck4) arrayList12.get(i28)).e && i28 != 0) {
                            t82 t82Var = gk4Var.J;
                            gk4 gk4Var2 = (gk4) t82Var.e;
                            ArrayList arrayList13 = gk4Var2.h;
                            SparseIntArray sparseIntArray2 = gk4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i28 >= 0 && i28 < size5) {
                                ArrayList T0 = oj7.s1(ilc.t0).T0();
                                int i29 = sparseIntArray2.get(i28);
                                int i30 = ((ck4) arrayList13.get(i28)).a;
                                for (int i31 = i28 - 1; i31 >= 0; i31--) {
                                    sparseIntArray2.put(i31 + 1, sparseIntArray2.get(i31));
                                }
                                ti7 ti7Var = (ti7) T0.remove(i28);
                                ti7Var.f = 0;
                                T0.add(0, ti7Var);
                                sparseIntArray2.put(0, i29);
                                arrayList13.add(0, (ck4) arrayList13.remove(i28));
                                ((ck4) arrayList13.get(0)).a = i30;
                                for (int i32 = 0; i32 <= i28; i32++) {
                                    ((ck4) arrayList13.get(i32)).a = i32;
                                    ((ti7) T0.get(i32)).f = i32;
                                }
                                for (int i33 = 0; i33 <= i28; i33++) {
                                    if (gk4Var2.L == i33) {
                                        if (i33 == i28) {
                                            i7 = 0;
                                        } else {
                                            i7 = i33 + 1;
                                        }
                                        gk4Var2.M = i7;
                                        gk4Var2.L = i7;
                                    }
                                    if (gk4Var2.s0 == i33) {
                                        if (i33 == i28) {
                                            i6 = 0;
                                        } else {
                                            i6 = i33 + 1;
                                        }
                                        gk4Var2.t0 = i6;
                                        gk4Var2.s0 = i6;
                                    }
                                }
                                t82Var.j(i28, 0);
                                gk4Var2.K.M(((ck4) arrayList13.get(i28)).a, i30);
                                gk4Var2.o();
                                gk4Var2.E = true;
                                gk4Var2.G.setItemAnimator(gk4Var2.u0);
                            }
                            gk4Var.G.A0(0);
                            gk4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                zk4 zk4Var = (zk4) this.b;
                bm.r(zk4Var.o0);
                zk4Var.a.a(false, true);
                return;
            case 27:
                zk4 zk4Var2 = ((nk4) this.b).a;
                zk4Var2.h(zk4Var2.F, zk4Var2.G, zk4Var2.I, zk4Var2.H, zk4Var2.E, zk4Var2.K, zk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            default:
                el4 el4Var = (el4) this.b;
                el4Var.s.a();
                el4Var.n.invalidate();
                el4Var.I.h0(true);
                return;
        }
    }

    public wy3(ba4 ba4Var, jp8 jp8Var) {
        this.a = (byte) 12;
        this.b = jp8Var;
    }

    public wy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
