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
public final class zx3 implements Runnable {
    public final byte a;
    public final Object b;

    public zx3(o84 o84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = o84Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        ArrayList arrayList;
        bd4 bd4Var;
        int i2;
        String str;
        int i3;
        int i4;
        long j;
        ArrayList arrayList2;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        switch (this.a) {
            case 0:
                u31.e();
                mr8 mr8Var = new mr8((e) new pv0((y28) this.b), 14, false);
                mr8Var.setOnDismissListener(new h5((byte) 6));
                mr8Var.show();
                return;
            case 1:
                ((ly3) this.b).F();
                return;
            case 2:
                sy3 sy3Var = (sy3) this.b;
                ArrayList arrayList3 = sy3Var.w;
                ArrayList arrayList4 = sy3Var.s;
                ty3 ty3Var = sy3Var.O;
                ez3 ez3Var = ty3Var.s;
                int i8 = ez3.y1;
                sw6 d0 = sw6.d0(ez3Var.a);
                String str2 = sy3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList j0 = d0.j0(7, false);
                    sy3Var.y = 0;
                    arrayList4.clear();
                    arrayList3.clear();
                    sy3Var.E.clear();
                    sy3Var.n.clear();
                    sy3Var.y++;
                    arrayList4.add(null);
                    arrayList3.add(0L);
                    arrayList4.addAll(j0);
                    sy3Var.y = j0.size() + sy3Var.y;
                    sy3Var.J = sy3Var.I;
                    sy3Var.f();
                    jy3 jy3Var = ty3Var.b;
                    int i9 = jy3.q3;
                    jy3Var.F1(0, 0);
                    ty3Var.f.c(false);
                    ty3Var.e.n(false);
                    return;
                } else if (ty3Var.a == 1 && ux3.d(sy3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = sy3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(ez3Var.a).sendRequest(tL_messages_getStickers, new ry3(sy3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] G0 = pl.G0();
                    String[] strArr = sy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        sw6.d0(ez3Var.a).O(G0, false);
                    }
                    sy3Var.K = G0;
                    d0.X(G0, sy3Var.I, false, new bw2(sy3Var, str2, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                xy3 xy3Var = (xy3) ((c7) this.b).b;
                if (!xy3Var.n) {
                    xy3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                bz3 bz3Var = (bz3) ((az3) this.b).b;
                ArrayList arrayList5 = bz3Var.o;
                if (!arrayList5.isEmpty()) {
                    bz3Var.l.e(true, 0.0f);
                    int i10 = bz3Var.k + 1;
                    bz3Var.k = i10;
                    if (i10 > arrayList5.size() - 1) {
                        bz3Var.k = 0;
                    }
                    ha9 ha9Var = bz3Var.j;
                    ha9Var.e((nb9) arrayList5.get(bz3Var.k));
                    bz3Var.j = bz3Var.i;
                    bz3Var.i = ha9Var;
                    bz3Var.p.invalidate();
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
                            char[] cArr = oz3.a;
                            int i11 = sparseIntArray.get(8);
                            if (i11 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i11);
                                emojiView.E(i11, pl.M(-9.0f));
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
                    ArrayList arrayList6 = new ArrayList();
                    s34Var.G.W.d(true);
                    s34Var.F(new d24(r34Var, arrayList6, (byte) 3), arrayList6, true);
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
                t84 t84Var = (t84) this.b;
                sx4 sx4Var = t84Var.C;
                Context context = t84Var.e;
                String str3 = wjc.a;
                int generateAudioSessionId = h10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((gob) sx4Var.c).a.getLooper()) {
                    obj = sx4Var.e;
                } else {
                    if (myLooper == ((gob) sx4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q4f.p(z);
                    obj = sx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sx4Var.f = valueOf;
                    xe0 xe0Var = new xe0(sx4Var, valueOf, (byte) 0);
                    gob gobVar = (gob) sx4Var.c;
                    if (gobVar.a.getLooper().getThread().isAlive()) {
                        gobVar.e(xe0Var);
                    }
                    gob gobVar2 = t84Var.l.h;
                    fob b = gobVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = gobVar2.a;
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
                zm8 zm8Var = (zm8) this.b;
                try {
                    synchronized (zm8Var) {
                    }
                    zm8Var.a.d(zm8Var.c, zm8Var.d);
                    zm8Var.a(true);
                    return;
                } catch (f84 e) {
                    qnd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    xob.d(e);
                    return;
                }
            case 13:
                new bya(((ai5) this.b).getContext()).show();
                return;
            case 14:
                qa4 qa4Var = (qa4) this.b;
                LongSparseArray longSparseArray = qa4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList7 = new ArrayList(hashMap.keySet());
                    qa4Var.d.addAll(arrayList7);
                    dcc dccVar = new dcc(qa4Var, keyAt, arrayList7, hashMap, (byte) 4);
                    if (arrayList7.isEmpty()) {
                        dccVar.a(new ArrayList());
                    } else {
                        ak7 a0 = ak7.a0(qa4Var.a);
                        a0.a.b(new dx2(a0, arrayList7, dccVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 15:
                xc4 xc4Var = (xc4) this.b;
                xc4Var.a(xc4Var.L);
                return;
            case 16:
                ((yc4) this.b).b();
                return;
            case 17:
                ((fd4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                ld4 ld4Var = (ld4) this.b;
                HashMap hashMap2 = ld4Var.c;
                ed4 ed4Var = ld4Var.a;
                String str6 = ed4Var.a;
                ArrayList arrayList8 = ld4Var.b;
                ld4Var.h = false;
                ld4Var.g = false;
                if (!ld4Var.f) {
                    ld4Var.b();
                    int i12 = nic.t0;
                    for (int i13 = 0; i13 < 4; i13++) {
                        if (str6.equals(gd4.i(i13))) {
                            i12 = i13;
                        }
                    }
                    int g = gd4.g(i12);
                    int size = arrayList8.size();
                    Iterator it = arrayList8.iterator();
                    while (it.hasNext()) {
                        jd4 jd4Var = (jd4) it.next();
                        int i14 = g - jd4Var.j;
                        Integer num = jd4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i14 - i5 >= 3600) {
                            jd4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(jd4Var.c));
                        }
                    }
                    if (arrayList8.size() < size) {
                        ld4Var.c();
                    }
                    if (!arrayList8.isEmpty()) {
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int size2 = arrayList8.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            Object obj2 = arrayList8.get(i15);
                            i15++;
                            jd4 jd4Var2 = (jd4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(jd4Var2.c))) {
                                arrayList2 = arrayList10;
                            } else {
                                arrayList2 = arrayList9;
                            }
                            arrayList2.add(jd4Var2);
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList9);
                        arrayList8.addAll(arrayList10);
                        if (arrayList9.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(ld4Var.j, arrayList9.size());
                        }
                        for (int i16 = 0; i16 < min; i16++) {
                            jd4 jd4Var3 = (jd4) arrayList8.get(i16);
                            if (jd4Var3.g.equals("feed.likePost") || jd4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i16);
                            }
                        }
                        ArrayList arrayList11 = new ArrayList(arrayList8.subList(0, min));
                        ld4Var.f = true;
                        int i17 = ld4Var.k + 1;
                        ld4Var.k = i17;
                        kf kfVar = new kf(ld4Var, i17, arrayList11, (byte) 5);
                        int i18 = -1;
                        for (int i19 = 0; i19 < 4; i19++) {
                            if (str6.equals(gd4.i(i19))) {
                                i18 = i19;
                            }
                        }
                        if (i18 < 0) {
                            gd4.e.postRunnable(new dd4(kfVar, (byte) 0), 0L);
                            i = i17;
                            arrayList = arrayList11;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList11.size();
                            int i20 = 0;
                            while (i20 < size3) {
                                Object obj3 = arrayList11.get(i20);
                                i20++;
                                jd4 jd4Var4 = (jd4) obj3;
                                arrayList = arrayList11;
                                long j2 = jd4Var4.a;
                                hd4 hd4Var = jd4Var4.f;
                                int i21 = jd4Var4.d;
                                String str7 = str5;
                                TLRPC.InputPeer j3 = gd4.j(i18, j2, jd4Var4.b, jd4Var4.k, jd4Var4.l);
                                if (j3 == null) {
                                    gd4.e.postRunnable(new dd4(kfVar, (byte) 1), 0L);
                                    i = i17;
                                } else if (!jd4Var4.g.equals(str7) && !jd4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i21;
                                    tL_inputFeedEvent.action = jd4Var4.g;
                                    tL_inputFeedEvent.surface = jd4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (hd4Var != null) {
                                        String str8 = hd4Var.c;
                                        if (str8 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = 0;
                                        }
                                        Long l = hd4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = 0;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            str = str4;
                                            i2 = i17;
                                            j = l.longValue();
                                        } else {
                                            i2 = i17;
                                            str = str4;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = hd4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str8;
                                    } else {
                                        i2 = i17;
                                        str = str4;
                                    }
                                    String str9 = jd4Var4.h;
                                    if (str9 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str9;
                                    }
                                    Integer num2 = jd4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = jd4Var4.j;
                                    tL_inputFeedEvent.random_id = jd4Var4.c;
                                    tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                                    arrayList11 = arrayList;
                                    str5 = str7;
                                    str4 = str;
                                    i17 = i2;
                                } else {
                                    i = i17;
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i21;
                                    tL_feed_likePost.msg_id = i21;
                                    if (jd4Var4.g.equals(str7)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    } else {
                                        tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    }
                                    int[] iArr = {0};
                                    int i22 = i18;
                                    pl.e3(new zb7(ed4Var, iArr, i22, tL_messages_reportFeedEvents, kfVar, (byte) 14));
                                    bd4Var = new bd4((byte) 1, i22, iArr);
                                    gd4.e.postRunnable(new pt6(ld4Var, i, bd4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i17;
                            arrayList = arrayList11;
                            int[] iArr2 = {0};
                            int i222 = i18;
                            pl.e3(new zb7(ed4Var, iArr2, i222, tL_messages_reportFeedEvents, kfVar, (byte) 14));
                            bd4Var = new bd4((byte) 1, i222, iArr2);
                            gd4.e.postRunnable(new pt6(ld4Var, i, bd4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        bd4Var = null;
                        gd4.e.postRunnable(new pt6(ld4Var, i, bd4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                lf4 lf4Var = (lf4) this.b;
                lf4Var.c();
                try {
                    lf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    lf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList12 = lvb.F;
                int size4 = arrayList12.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((kvb) arrayList12.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            lvb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((ug4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((nh4) this.b).j0(true);
                return;
            case 24:
                ((lh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                kj4 kj4Var = (kj4) ((jj4) this.b).g;
                ArrayList arrayList13 = kj4Var.h;
                if (!nic.h(nic.t0).p()) {
                    for (int i24 = 0; i24 < arrayList13.size(); i24++) {
                        if (((gj4) arrayList13.get(i24)).e && i24 != 0) {
                            q30 q30Var = kj4Var.J;
                            kj4 kj4Var2 = (kj4) q30Var.e;
                            ArrayList arrayList14 = kj4Var2.h;
                            SparseIntArray sparseIntArray2 = kj4Var2.m0;
                            int size5 = arrayList14.size();
                            if (i24 >= 0 && i24 < size5) {
                                ArrayList T0 = kh7.s1(nic.t0).T0();
                                int i25 = sparseIntArray2.get(i24);
                                int i26 = ((gj4) arrayList14.get(i24)).a;
                                for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                    sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                                }
                                qg7 qg7Var = (qg7) T0.remove(i24);
                                qg7Var.f = 0;
                                T0.add(0, qg7Var);
                                sparseIntArray2.put(0, i25);
                                arrayList14.add(0, (gj4) arrayList14.remove(i24));
                                ((gj4) arrayList14.get(0)).a = i26;
                                for (int i28 = 0; i28 <= i24; i28++) {
                                    ((gj4) arrayList14.get(i28)).a = i28;
                                    ((qg7) T0.get(i28)).f = i28;
                                }
                                for (int i29 = 0; i29 <= i24; i29++) {
                                    if (kj4Var2.L == i29) {
                                        if (i29 == i24) {
                                            i7 = 0;
                                        } else {
                                            i7 = i29 + 1;
                                        }
                                        kj4Var2.M = i7;
                                        kj4Var2.L = i7;
                                    }
                                    if (kj4Var2.s0 == i29) {
                                        if (i29 == i24) {
                                            i6 = 0;
                                        } else {
                                            i6 = i29 + 1;
                                        }
                                        kj4Var2.t0 = i6;
                                        kj4Var2.s0 = i6;
                                    }
                                }
                                q30Var.j(i24, 0);
                                kj4Var2.K.l(((gj4) arrayList14.get(i24)).a, i26);
                                kj4Var2.o();
                                kj4Var2.E = true;
                                kj4Var2.G.setItemAnimator(kj4Var2.u0);
                            }
                            kj4Var.G.z0(0);
                            kj4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                ek4 ek4Var = (ek4) this.b;
                pl.r(ek4Var.o0);
                ek4Var.a.a(false, true);
                return;
            case 27:
                ek4 ek4Var2 = ((sj4) this.b).a;
                ek4Var2.h(ek4Var2.F, ek4Var2.G, ek4Var2.I, ek4Var2.H, ek4Var2.E, ek4Var2.K, ek4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((su) this.b).g3).getMessagesController().q3();
                return;
            default:
                jk4 jk4Var = (jk4) this.b;
                jk4Var.s.a();
                jk4Var.n.invalidate();
                jk4Var.I.g0(true);
                return;
        }
    }

    public zx3(d94 d94Var, zm8 zm8Var) {
        this.a = (byte) 12;
        this.b = zm8Var;
    }

    public zx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
