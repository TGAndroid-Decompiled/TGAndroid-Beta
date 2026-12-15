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
public final class vy3 implements Runnable {
    public final byte a;
    public final Object b;

    public vy3(l94 l94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = l94Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        yd4 yd4Var;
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
                rt8 rt8Var = new rt8((e) new zv0((g58) this.b), 14, false);
                rt8Var.setOnDismissListener(new h5((byte) 6));
                rt8Var.show();
                return;
            case 1:
                ((hz3) this.b).F();
                return;
            case 2:
                oz3 oz3Var = (oz3) this.b;
                ArrayList arrayList2 = oz3Var.w;
                ArrayList arrayList3 = oz3Var.s;
                pz3 pz3Var = oz3Var.O;
                a04 a04Var = pz3Var.s;
                int i9 = a04.y1;
                py6 d0 = py6.d0(a04Var.a);
                String str2 = oz3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList j0 = d0.j0(7, false);
                    oz3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    oz3Var.E.clear();
                    oz3Var.n.clear();
                    oz3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    oz3Var.y = j0.size() + oz3Var.y;
                    oz3Var.J = oz3Var.I;
                    oz3Var.f();
                    fz3 fz3Var = pz3Var.b;
                    int i10 = fz3.r3;
                    fz3Var.G1(0, 0);
                    pz3Var.f.c(false);
                    pz3Var.e.n(false);
                    return;
                } else if (pz3Var.a == 1 && qy3.d(oz3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = oz3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(a04Var.a).sendRequest(tL_messages_getStickers, new nz3(oz3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] G0 = bm.G0();
                    String[] strArr = oz3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        py6.d0(a04Var.a).O(G0, false);
                    }
                    oz3Var.K = G0;
                    d0.X(G0, oz3Var.I, false, new ww2(oz3Var, str2, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                tz3 tz3Var = (tz3) ((d7) this.b).b;
                if (!tz3Var.n) {
                    tz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                xz3 xz3Var = (xz3) ((wz3) this.b).b;
                ArrayList arrayList4 = xz3Var.o;
                if (!arrayList4.isEmpty()) {
                    xz3Var.l.e(true, 0.0f);
                    int i11 = xz3Var.k + 1;
                    xz3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        xz3Var.k = 0;
                    }
                    rc9 rc9Var = xz3Var.j;
                    rc9Var.e((xd9) arrayList4.get(xz3Var.k));
                    xz3Var.j = xz3Var.i;
                    xz3Var.i = rc9Var;
                    xz3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((h14) this.b).a(true, true);
                return;
            case 6:
                n34 n34Var = (n34) this.b;
                if (n34Var.a0.getEmojiView() != null) {
                    o54 emojiView = n34Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = k04.a;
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
                n44 n44Var = (n44) this.b;
                o44 o44Var = n44Var.a;
                if (!o44Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    o44Var.G.W.d(true);
                    o44Var.F(new z24(n44Var, arrayList5, (byte) 2), arrayList5, true);
                    return;
                }
                return;
            case 8:
                g44 g44Var = (g44) this.b;
                g44Var.x.f = true;
                g44Var.a(true);
                return;
            case 9:
                bm.S3(((c54) this.b).h, true, true);
                return;
            case 10:
                q94 q94Var = (q94) this.b;
                qy4 qy4Var = q94Var.C;
                Context context = q94Var.e;
                String str3 = nmc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                qy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((yqb) qy4Var.c).a.getLooper()) {
                    obj = qy4Var.e;
                } else {
                    if (myLooper == ((yqb) qy4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k7f.p(z);
                    obj = qy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    qy4Var.f = valueOf;
                    if0 if0Var = new if0(qy4Var, valueOf, (byte) 0);
                    yqb yqbVar = (yqb) qy4Var.c;
                    if (yqbVar.a.getLooper().getThread().isAlive()) {
                        yqbVar.e(if0Var);
                    }
                    yqb yqbVar2 = q94Var.l.h;
                    xqb b = yqbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = yqbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                q94 q94Var2 = ((l94) this.b).a;
                q94Var2.q1(null);
                q94Var2.f1(0, 0);
                return;
            case 12:
                gp8 gp8Var = (gp8) this.b;
                try {
                    synchronized (gp8Var) {
                    }
                    gp8Var.a.d(gp8Var.c, gp8Var.d);
                    gp8Var.a(true);
                    return;
                } catch (c94 e) {
                    jqd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    prb.c(e);
                    return;
                }
            case 13:
                new n0b(((gk5) this.b).getContext()).show();
                return;
            case 14:
                int i13 = 0;
                nb4 nb4Var = (nb4) this.b;
                LongSparseArray longSparseArray = nb4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    nb4Var.d.addAll(arrayList6);
                    xec xecVar = new xec(nb4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        xecVar.a(new ArrayList());
                    } else {
                        zl7 a0 = zl7.a0(nb4Var.a);
                        a0.a.b(new g33(a0, arrayList6, xecVar, (byte) 21));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ud4 ud4Var = (ud4) this.b;
                ud4Var.a(ud4Var.L);
                return;
            case 16:
                ((vd4) this.b).b();
                return;
            case 17:
                ((ce4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                ie4 ie4Var = (ie4) this.b;
                HashMap hashMap2 = ie4Var.c;
                be4 be4Var = ie4Var.a;
                String str5 = be4Var.a;
                ArrayList arrayList7 = ie4Var.b;
                ie4Var.h = false;
                ie4Var.g = false;
                if (!ie4Var.f) {
                    ie4Var.b();
                    int i15 = dlc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str5.equals(de4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = de4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        ge4 ge4Var = (ge4) it.next();
                        int i17 = g - ge4Var.j;
                        Integer num = ge4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            ge4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(ge4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        ie4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            int i19 = i18 + 1;
                            ge4 ge4Var2 = (ge4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(ge4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(ge4Var2);
                            i18 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(ie4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            ge4 ge4Var3 = (ge4) arrayList7.get(i20);
                            if (ge4Var3.g.equals("feed.likePost") || ge4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        ie4Var.f = true;
                        int i21 = ie4Var.k + 1;
                        ie4Var.k = i21;
                        wf wfVar = new wf(ie4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str5.equals(de4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            de4.e.postRunnable(new ae4(wfVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                ge4 ge4Var4 = (ge4) obj3;
                                int i25 = size3;
                                long j2 = ge4Var4.a;
                                i2 = i8;
                                ee4 ee4Var = ge4Var4.f;
                                int i26 = ge4Var4.d;
                                i = i21;
                                TLRPC.InputPeer j3 = de4.j(i22, j2, ge4Var4.b, ge4Var4.k, ge4Var4.l);
                                if (j3 == null) {
                                    de4.e.postRunnable(new ae4(wfVar, (byte) 1), 0L);
                                } else if (!ge4Var4.g.equals("feed.likePost") && !ge4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = ge4Var4.g;
                                    tL_inputFeedEvent.surface = ge4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (ee4Var != null) {
                                        String str6 = ee4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = ee4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = ee4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    } else {
                                        str = str4;
                                    }
                                    String str7 = ge4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = ge4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = ge4Var4.j;
                                    tL_inputFeedEvent.random_id = ge4Var4.c;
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
                                    if (ge4Var4.g.equals("feed.likePost")) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    bm.f3(new ae7(be4Var, iArr, i22, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                                    yd4Var = new yd4((byte) 1, i22, iArr);
                                    de4.e.postRunnable(new mv6(ie4Var, i, yd4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            bm.f3(new ae7(be4Var, iArr2, i22, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                            yd4Var = new yd4((byte) 1, i22, iArr2);
                            de4.e.postRunnable(new mv6(ie4Var, i, yd4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        yd4Var = null;
                        de4.e.postRunnable(new mv6(ie4Var, i, yd4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                ig4 ig4Var = (ig4) this.b;
                ig4Var.c();
                try {
                    ig4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ig4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = cyb.F;
                int size4 = arrayList11.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    TLRPC.TL_theme tL_theme2 = ((byb) arrayList11.get(i27)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            cyb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((qh4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((ji4) this.b).k0(true);
                return;
            case 24:
                ((hi4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                fk4 fk4Var = (fk4) ((ek4) this.b).g;
                ArrayList arrayList12 = fk4Var.h;
                if (!dlc.h(dlc.t0).p()) {
                    for (int i28 = 0; i28 < arrayList12.size(); i28++) {
                        if (((bk4) arrayList12.get(i28)).e && i28 != 0) {
                            t82 t82Var = fk4Var.J;
                            fk4 fk4Var2 = (fk4) t82Var.e;
                            ArrayList arrayList13 = fk4Var2.h;
                            SparseIntArray sparseIntArray2 = fk4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i28 >= 0 && i28 < size5) {
                                ArrayList T0 = lj7.s1(dlc.t0).T0();
                                int i29 = sparseIntArray2.get(i28);
                                int i30 = ((bk4) arrayList13.get(i28)).a;
                                for (int i31 = i28 - 1; i31 >= 0; i31--) {
                                    sparseIntArray2.put(i31 + 1, sparseIntArray2.get(i31));
                                }
                                qi7 qi7Var = (qi7) T0.remove(i28);
                                qi7Var.f = 0;
                                T0.add(0, qi7Var);
                                sparseIntArray2.put(0, i29);
                                arrayList13.add(0, (bk4) arrayList13.remove(i28));
                                ((bk4) arrayList13.get(0)).a = i30;
                                for (int i32 = 0; i32 <= i28; i32++) {
                                    ((bk4) arrayList13.get(i32)).a = i32;
                                    ((qi7) T0.get(i32)).f = i32;
                                }
                                for (int i33 = 0; i33 <= i28; i33++) {
                                    if (fk4Var2.L == i33) {
                                        if (i33 == i28) {
                                            i7 = 0;
                                        } else {
                                            i7 = i33 + 1;
                                        }
                                        fk4Var2.M = i7;
                                        fk4Var2.L = i7;
                                    }
                                    if (fk4Var2.s0 == i33) {
                                        if (i33 == i28) {
                                            i6 = 0;
                                        } else {
                                            i6 = i33 + 1;
                                        }
                                        fk4Var2.t0 = i6;
                                        fk4Var2.s0 = i6;
                                    }
                                }
                                t82Var.j(i28, 0);
                                fk4Var2.K.M(((bk4) arrayList13.get(i28)).a, i30);
                                fk4Var2.o();
                                fk4Var2.E = true;
                                fk4Var2.G.setItemAnimator(fk4Var2.u0);
                            }
                            fk4Var.G.A0(0);
                            fk4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                yk4 yk4Var = (yk4) this.b;
                bm.r(yk4Var.o0);
                yk4Var.a.a(false, true);
                return;
            case 27:
                yk4 yk4Var2 = ((mk4) this.b).a;
                yk4Var2.h(yk4Var2.F, yk4Var2.G, yk4Var2.I, yk4Var2.H, yk4Var2.E, yk4Var2.K, yk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            default:
                dl4 dl4Var = (dl4) this.b;
                dl4Var.s.a();
                dl4Var.n.invalidate();
                dl4Var.I.h0(true);
                return;
        }
    }

    public vy3(aa4 aa4Var, gp8 gp8Var) {
        this.a = (byte) 12;
        this.b = gp8Var;
    }

    public vy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
