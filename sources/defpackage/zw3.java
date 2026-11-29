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
public final class zw3 implements Runnable {
    public final byte a;
    public final Object b;

    public zw3(q74 q74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = q74Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        cb4 cb4Var;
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
                v31.e();
                jn8 jn8Var = new jn8((e) new qv0((az7) this.b), 14, false);
                jn8Var.setOnDismissListener(new h5((byte) 6));
                jn8Var.show();
                return;
            case 1:
                ((mx3) this.b).F();
                return;
            case 2:
                tx3 tx3Var = (tx3) this.b;
                ArrayList arrayList2 = tx3Var.w;
                ArrayList arrayList3 = tx3Var.s;
                ux3 ux3Var = tx3Var.O;
                fy3 fy3Var = ux3Var.s;
                int i9 = fy3.C1;
                iu6 d0 = iu6.d0(fy3Var.a);
                String str = tx3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    tx3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    tx3Var.E.clear();
                    tx3Var.n.clear();
                    tx3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    tx3Var.y = j0.size() + tx3Var.y;
                    tx3Var.J = tx3Var.I;
                    tx3Var.f();
                    jx3 jx3Var = ux3Var.b;
                    int i10 = jx3.q3;
                    jx3Var.B1(0, 0);
                    ux3Var.f.c(false);
                    ux3Var.e.n(false);
                    return;
                } else if (ux3Var.a == 1 && uw3.d(tx3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = tx3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(fy3Var.a).sendRequest(tL_messages_getStickers, new sx3(tx3Var, str, (byte) 0));
                    return;
                } else {
                    String[] F0 = hm.F0();
                    String[] strArr = tx3Var.K;
                    if (strArr == null || !Arrays.equals(F0, strArr)) {
                        iu6.d0(fy3Var.a).O(F0, false);
                    }
                    tx3Var.K = F0;
                    d0.X(F0, tx3Var.I, false, new kv2(tx3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                yx3 yx3Var = (yx3) ((b7) this.b).b;
                if (!yx3Var.n) {
                    yx3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                cy3 cy3Var = (cy3) ((by3) this.b).b;
                ArrayList arrayList4 = cy3Var.o;
                if (!arrayList4.isEmpty()) {
                    cy3Var.l.e(true, 0.0f);
                    int i11 = cy3Var.k + 1;
                    cy3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        cy3Var.k = 0;
                    }
                    f69 f69Var = cy3Var.j;
                    f69Var.e((l79) arrayList4.get(cy3Var.k));
                    cy3Var.j = cy3Var.i;
                    cy3Var.i = f69Var;
                    cy3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((mz3) this.b).a(true, true);
                return;
            case 6:
                s14 s14Var = (s14) this.b;
                if (s14Var.a0.getEmojiView() != null) {
                    t34 emojiView = s14Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = py3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.E0();
                                emojiView.U(i12);
                                emojiView.E(i12, hm.L(-9.0f));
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
                s24 s24Var = (s24) this.b;
                t24 t24Var = s24Var.a;
                if (!t24Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    t24Var.G.W.d(true);
                    t24Var.F(new lx3(s24Var, arrayList5, (byte) 5), arrayList5, true);
                    return;
                }
                return;
            case 8:
                l24 l24Var = (l24) this.b;
                l24Var.x.f = true;
                l24Var.a(true);
                return;
            case 9:
                hm.P3(((h34) this.b).h, true, true);
                return;
            case 10:
                v74 v74Var = (v74) this.b;
                sv4 sv4Var = v74Var.C;
                Context context = v74Var.e;
                String str2 = ifc.a;
                int generateAudioSessionId = i10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sv4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((xjb) sv4Var.c).a.getLooper()) {
                    obj = sv4Var.e;
                } else {
                    if (myLooper == ((xjb) sv4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kze.p(z);
                    obj = sv4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sv4Var.f = valueOf;
                    ze0 ze0Var = new ze0(sv4Var, valueOf, (byte) 0);
                    xjb xjbVar = (xjb) sv4Var.c;
                    if (xjbVar.a.getLooper().getThread().isAlive()) {
                        xjbVar.e(ze0Var);
                    }
                    xjb xjbVar2 = v74Var.l.h;
                    wjb b = xjbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = xjbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                v74 v74Var2 = ((q74) this.b).a;
                v74Var2.q1(null);
                v74Var2.f1(0, 0);
                return;
            case 12:
                xi8 xi8Var = (xi8) this.b;
                try {
                    synchronized (xi8Var) {
                    }
                    xi8Var.a.d(xi8Var.c, xi8Var.d);
                    xi8Var.a(true);
                    return;
                } catch (i74 e) {
                    rid.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    okb.i(e);
                    return;
                }
            case 13:
                new rta(((qf5) this.b).getContext()).show();
                return;
            case 14:
                int i13 = 0;
                t94 t94Var = (t94) this.b;
                LongSparseArray longSparseArray = t94Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    t94Var.d.addAll(arrayList6);
                    s7c s7cVar = new s7c(t94Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        s7cVar.a(new ArrayList());
                    } else {
                        nh7 a0 = nh7.a0(t94Var.a);
                        a0.a.c(new iw2(a0, arrayList6, s7cVar, (byte) 24));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((ya4) this.b).requestLayout();
                return;
            case 16:
                ((za4) this.b).b();
                return;
            case 17:
                ((gb4) this.b).a();
                return;
            case 18:
                String str3 = "feed.likePost";
                mb4 mb4Var = (mb4) this.b;
                HashMap hashMap2 = mb4Var.c;
                fb4 fb4Var = mb4Var.a;
                String str4 = fb4Var.a;
                ArrayList arrayList7 = mb4Var.b;
                mb4Var.h = false;
                mb4Var.g = false;
                if (!mb4Var.f) {
                    mb4Var.b();
                    int i15 = aec.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(hb4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = hb4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        kb4 kb4Var = (kb4) it.next();
                        int i17 = g - kb4Var.j;
                        Integer num = kb4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            kb4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(kb4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        mb4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            kb4 kb4Var2 = (kb4) obj2;
                            int i19 = size2;
                            if (hashMap2.containsKey(Long.valueOf(kb4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(kb4Var2);
                            size2 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(mb4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            kb4 kb4Var3 = (kb4) arrayList7.get(i20);
                            if (kb4Var3.g.equals("feed.likePost") || kb4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        mb4Var.f = true;
                        int i21 = mb4Var.k + 1;
                        mb4Var.k = i21;
                        cg cgVar = new cg(mb4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(hb4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            hb4.e.postRunnable(new eb4(cgVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                kb4 kb4Var4 = (kb4) obj3;
                                int i25 = size3;
                                long j2 = kb4Var4.a;
                                ib4 ib4Var = kb4Var4.f;
                                i2 = i8;
                                int i26 = kb4Var4.d;
                                String str5 = str3;
                                i = i21;
                                TLRPC.InputPeer j3 = hb4.j(i22, j2, kb4Var4.b, kb4Var4.k, kb4Var4.l);
                                if (j3 == null) {
                                    hb4.e.postRunnable(new eb4(cgVar, (byte) 1), 0L);
                                } else if (!kb4Var4.g.equals(str5) && !kb4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = kb4Var4.g;
                                    tL_inputFeedEvent.surface = kb4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (ib4Var != null) {
                                        String str6 = ib4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = ib4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = ib4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = kb4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = kb4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = kb4Var4.j;
                                    tL_inputFeedEvent.random_id = kb4Var4.c;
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
                                    if (kb4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i27 = i22;
                                    hm.c3(new o97(fb4Var, iArr, i27, tL_messages_reportFeedEvents, cgVar, (byte) 14));
                                    cb4Var = new cb4((byte) 1, i27, iArr);
                                    hb4.e.postRunnable(new er6(mb4Var, i, cb4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i272 = i22;
                            hm.c3(new o97(fb4Var, iArr2, i272, tL_messages_reportFeedEvents, cgVar, (byte) 14));
                            cb4Var = new cb4((byte) 1, i272, iArr2);
                            hb4.e.postRunnable(new er6(mb4Var, i, cb4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        cb4Var = null;
                        hb4.e.postRunnable(new er6(mb4Var, i, cb4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                ld4 ld4Var = (ld4) this.b;
                ld4Var.c();
                try {
                    ld4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ld4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = brb.F;
                int size4 = arrayList11.size();
                for (int i28 = 0; i28 < size4; i28++) {
                    TLRPC.TL_theme tL_theme2 = ((arb) arrayList11.get(i28)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            brb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((ue4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((nf4) this.b).j0(true);
                return;
            case 24:
                ((lf4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                kh4 kh4Var = (kh4) ((jh4) this.b).g;
                ArrayList arrayList12 = kh4Var.h;
                if (!aec.h(aec.t0).p()) {
                    for (int i29 = 0; i29 < arrayList12.size(); i29++) {
                        if (((gh4) arrayList12.get(i29)).e && i29 != 0) {
                            s30 s30Var = kh4Var.J;
                            kh4 kh4Var2 = (kh4) s30Var.e;
                            ArrayList arrayList13 = kh4Var2.h;
                            SparseIntArray sparseIntArray2 = kh4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i29 >= 0 && i29 < size5) {
                                ArrayList U0 = ye7.t1(aec.t0).U0();
                                int i30 = sparseIntArray2.get(i29);
                                int i31 = ((gh4) arrayList13.get(i29)).a;
                                for (int i32 = i29 - 1; i32 >= 0; i32--) {
                                    sparseIntArray2.put(i32 + 1, sparseIntArray2.get(i32));
                                }
                                ee7 ee7Var = (ee7) U0.remove(i29);
                                ee7Var.f = 0;
                                U0.add(0, ee7Var);
                                sparseIntArray2.put(0, i30);
                                arrayList13.add(0, (gh4) arrayList13.remove(i29));
                                ((gh4) arrayList13.get(0)).a = i31;
                                for (int i33 = 0; i33 <= i29; i33++) {
                                    ((gh4) arrayList13.get(i33)).a = i33;
                                    ((ee7) U0.get(i33)).f = i33;
                                }
                                for (int i34 = 0; i34 <= i29; i34++) {
                                    if (kh4Var2.L == i34) {
                                        if (i34 == i29) {
                                            i7 = 0;
                                        } else {
                                            i7 = i34 + 1;
                                        }
                                        kh4Var2.M = i7;
                                        kh4Var2.L = i7;
                                    }
                                    if (kh4Var2.s0 == i34) {
                                        if (i34 == i29) {
                                            i6 = 0;
                                        } else {
                                            i6 = i34 + 1;
                                        }
                                        kh4Var2.t0 = i6;
                                        kh4Var2.s0 = i6;
                                    }
                                }
                                s30Var.j(i29, 0);
                                kh4Var2.K.k(((gh4) arrayList13.get(i29)).a, i31);
                                kh4Var2.o();
                                kh4Var2.E = true;
                                kh4Var2.G.setItemAnimator(kh4Var2.u0);
                            }
                            kh4Var.G.x0(0);
                            kh4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                fi4 fi4Var = (fi4) this.b;
                hm.r(fi4Var.o0);
                fi4Var.a.a(false, true);
                return;
            case 27:
                fi4 fi4Var2 = ((sh4) this.b).a;
                fi4Var2.h(fi4Var2.F, fi4Var2.G, fi4Var2.I, fi4Var2.H, fi4Var2.E, fi4Var2.K, fi4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((fv) this.b).g3).getMessagesController().r3();
                return;
            default:
                ji4 ji4Var = (ji4) this.b;
                ji4Var.s.a();
                ji4Var.n.invalidate();
                ji4Var.I.g0(true);
                return;
        }
    }

    public zw3(f84 f84Var, xi8 xi8Var) {
        this.a = (byte) 12;
        this.b = xi8Var;
    }

    public zw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
