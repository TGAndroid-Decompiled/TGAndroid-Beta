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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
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

    public zw3(t74 t74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 12;
        this.b = t74Var;
    }

    @Override
    public final void run() {
        zw3 zw3Var;
        boolean z;
        Object obj;
        int min;
        int i;
        ArrayList arrayList;
        wb4 wb4Var;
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
                dx3 dx3Var = (dx3) this.b;
                ArrayList arrayList3 = dx3Var.y;
                ArrayList arrayList4 = dx3Var.x;
                if (dx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = dx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = dx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList3.get(i8)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList4.get(i8)).longValue()) / 1000.0f);
                            jSONArray.put(i8, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = dx3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = fg7.s1(dx3Var.b).j1(dx3Var.J);
                        ConnectionsManager.getInstance(dx3Var.b).sendRequest(tL_messages_setTyping, null);
                        dx3Var.r = 0;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        dx3Var.r = 0;
                        zw3Var = null;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        zd4.g(e, true);
                    }
                }
                zw3Var = null;
                dx3Var.E = zw3Var;
                return;
            case 1:
                h31.e();
                kp8 kp8Var = new kp8((e) new cv0((x08) this.b), 14, false);
                kp8Var.setOnDismissListener(new h5((byte) 6));
                kp8Var.show();
                return;
            case 2:
                ((px3) this.b).F();
                return;
            case 3:
                wx3 wx3Var = (wx3) this.b;
                ArrayList arrayList5 = wx3Var.w;
                ArrayList arrayList6 = wx3Var.s;
                xx3 xx3Var = wx3Var.O;
                iy3 iy3Var = xx3Var.s;
                int i9 = iy3.y1;
                nv6 d0 = nv6.d0(iy3Var.a);
                String str2 = wx3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList j0 = d0.j0(7, false);
                    wx3Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    wx3Var.E.clear();
                    wx3Var.n.clear();
                    wx3Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(j0);
                    wx3Var.y = j0.size() + wx3Var.y;
                    wx3Var.J = wx3Var.I;
                    wx3Var.f();
                    nx3 nx3Var = xx3Var.b;
                    int i10 = nx3.q3;
                    nx3Var.F1(0, 0);
                    xx3Var.f.c(false);
                    xx3Var.e.n(false);
                    return;
                } else if (xx3Var.a == 1 && yw3.d(wx3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = wx3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(iy3Var.a).sendRequest(tL_messages_getStickers, new vx3(wx3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] G0 = gl.G0();
                    String[] strArr = wx3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        nv6.d0(iy3Var.a).O(G0, false);
                    }
                    wx3Var.K = G0;
                    d0.X(G0, wx3Var.I, false, new iv2(wx3Var, str2, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 4:
                by3 by3Var = (by3) ((b7) this.b).b;
                if (!by3Var.n) {
                    by3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 5:
                fy3 fy3Var = (fy3) ((ey3) this.b).b;
                ArrayList arrayList7 = fy3Var.o;
                if (!arrayList7.isEmpty()) {
                    fy3Var.l.e(true, 0.0f);
                    int i11 = fy3Var.k + 1;
                    fy3Var.k = i11;
                    if (i11 > arrayList7.size() - 1) {
                        fy3Var.k = 0;
                    }
                    d89 d89Var = fy3Var.j;
                    d89Var.e((k99) arrayList7.get(fy3Var.k));
                    fy3Var.j = fy3Var.i;
                    fy3Var.i = d89Var;
                    fy3Var.p.invalidate();
                    return;
                }
                return;
            case 6:
                ((pz3) this.b).a(true, true);
                return;
            case 7:
                v14 v14Var = (v14) this.b;
                if (v14Var.a0.getEmojiView() != null) {
                    w34 emojiView = v14Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = sy3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i12);
                                emojiView.F(i12, gl.M(-9.0f));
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
            case 8:
                v24 v24Var = (v24) this.b;
                w24 w24Var = v24Var.a;
                if (!w24Var.G.W.G) {
                    ArrayList arrayList8 = new ArrayList();
                    w24Var.G.W.d(true);
                    w24Var.F(new h14(v24Var, arrayList8, (byte) 3), arrayList8, true);
                    return;
                }
                return;
            case 9:
                o24 o24Var = (o24) this.b;
                o24Var.x.f = true;
                o24Var.a(true);
                return;
            case 10:
                gl.Q3(((k34) this.b).h, true, true);
                return;
            case 11:
                y74 y74Var = (y74) this.b;
                ow4 ow4Var = y74Var.C;
                Context context = y74Var.e;
                String str3 = ghc.a;
                int generateAudioSessionId = t00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ow4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((wlb) ow4Var.c).a.getLooper()) {
                    obj = ow4Var.e;
                } else {
                    if (myLooper == ((wlb) ow4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u1f.p(z);
                    obj = ow4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ow4Var.f = valueOf;
                    je0 je0Var = new je0(ow4Var, valueOf, (byte) 0);
                    wlb wlbVar = (wlb) ow4Var.c;
                    if (wlbVar.a.getLooper().getThread().isAlive()) {
                        wlbVar.e(je0Var);
                    }
                    wlb wlbVar2 = y74Var.l.h;
                    vlb b = wlbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = wlbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 12:
                y74 y74Var2 = ((t74) this.b).a;
                y74Var2.q1(null);
                y74Var2.f1(0, 0);
                return;
            case 13:
                yk8 yk8Var = (yk8) this.b;
                try {
                    synchronized (yk8Var) {
                    }
                    yk8Var.a.d(yk8Var.c, yk8Var.d);
                    yk8Var.a(true);
                    return;
                } catch (k74 e2) {
                    xkd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    nmb.h(e2);
                    return;
                }
            case 14:
                new rva(((wg5) this.b).getContext()).show();
                return;
            case 15:
                w94 w94Var = (w94) this.b;
                LongSparseArray longSparseArray = w94Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    w94Var.d.addAll(arrayList9);
                    r9c r9cVar = new r9c(w94Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        r9cVar.a(new ArrayList());
                    } else {
                        ui7 a0 = ui7.a0(w94Var.a);
                        a0.a.c(new kw2(a0, arrayList9, r9cVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 16:
                ((tb4) this.b).b();
                return;
            case 17:
                ((ac4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                gc4 gc4Var = (gc4) this.b;
                HashMap hashMap2 = gc4Var.c;
                zb4 zb4Var = gc4Var.a;
                String str6 = zb4Var.a;
                ArrayList arrayList10 = gc4Var.b;
                gc4Var.h = false;
                gc4Var.g = false;
                if (!gc4Var.f) {
                    gc4Var.b();
                    int i13 = yfc.t0;
                    for (int i14 = 0; i14 < 4; i14++) {
                        if (str6.equals(bc4.i(i14))) {
                            i13 = i14;
                        }
                    }
                    int g = bc4.g(i13);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        ec4 ec4Var = (ec4) it.next();
                        int i15 = g - ec4Var.j;
                        Integer num = ec4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i15 - i5 >= 3600) {
                            ec4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(ec4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        gc4Var.c();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            Object obj2 = arrayList10.get(i16);
                            i16++;
                            ec4 ec4Var2 = (ec4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(ec4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(ec4Var2);
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(gc4Var.j, arrayList11.size());
                        }
                        for (int i17 = 0; i17 < min; i17++) {
                            ec4 ec4Var3 = (ec4) arrayList10.get(i17);
                            if (ec4Var3.g.equals("feed.likePost") || ec4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i17);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        gc4Var.f = true;
                        int i18 = gc4Var.k + 1;
                        gc4Var.k = i18;
                        af afVar = new af(gc4Var, i18, arrayList13, (byte) 5);
                        int i19 = -1;
                        for (int i20 = 0; i20 < 4; i20++) {
                            if (str6.equals(bc4.i(i20))) {
                                i19 = i20;
                            }
                        }
                        if (i19 < 0) {
                            bc4.e.postRunnable(new yb4(afVar, (byte) 0), 0L);
                            i = i18;
                            arrayList = arrayList13;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList13.size();
                            int i21 = 0;
                            while (i21 < size3) {
                                Object obj3 = arrayList13.get(i21);
                                i21++;
                                ec4 ec4Var4 = (ec4) obj3;
                                arrayList = arrayList13;
                                long j3 = ec4Var4.a;
                                cc4 cc4Var = ec4Var4.f;
                                int i22 = ec4Var4.d;
                                String str7 = str5;
                                TLRPC.InputPeer j4 = bc4.j(i19, j3, ec4Var4.b, ec4Var4.k, ec4Var4.l);
                                if (j4 == null) {
                                    bc4.e.postRunnable(new yb4(afVar, (byte) 1), 0L);
                                    i = i18;
                                } else if (!ec4Var4.g.equals(str7) && !ec4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j4;
                                    tL_inputFeedEvent.msg_id = i22;
                                    tL_inputFeedEvent.action = ec4Var4.g;
                                    tL_inputFeedEvent.surface = ec4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (cc4Var != null) {
                                        String str8 = cc4Var.c;
                                        if (str8 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = 0;
                                        }
                                        Long l = cc4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = 0;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            str = str4;
                                            i2 = i18;
                                            j = l.longValue();
                                        } else {
                                            i2 = i18;
                                            str = str4;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = cc4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str8;
                                    } else {
                                        i2 = i18;
                                        str = str4;
                                    }
                                    String str9 = ec4Var4.h;
                                    if (str9 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str9;
                                    }
                                    Integer num2 = ec4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = ec4Var4.j;
                                    tL_inputFeedEvent.random_id = ec4Var4.c;
                                    tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                                    arrayList13 = arrayList;
                                    str5 = str7;
                                    str4 = str;
                                    i18 = i2;
                                } else {
                                    i = i18;
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j4;
                                    tL_feed_likePost.peer = j4;
                                    tL_feed_dislikePost.msg_id = i22;
                                    tL_feed_likePost.msg_id = i22;
                                    if (ec4Var4.g.equals(str7)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    } else {
                                        tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    }
                                    int[] iArr = {0};
                                    int i23 = i19;
                                    gl.d3(new va7(zb4Var, iArr, i23, tL_messages_reportFeedEvents, afVar, (byte) 14));
                                    wb4Var = new wb4((byte) 1, i23, iArr);
                                    bc4.e.postRunnable(new ks6(gc4Var, i, wb4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i18;
                            arrayList = arrayList13;
                            int[] iArr2 = {0};
                            int i232 = i19;
                            gl.d3(new va7(zb4Var, iArr2, i232, tL_messages_reportFeedEvents, afVar, (byte) 14));
                            wb4Var = new wb4((byte) 1, i232, iArr2);
                            bc4.e.postRunnable(new ks6(gc4Var, i, wb4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        wb4Var = null;
                        bc4.e.postRunnable(new ks6(gc4Var, i, wb4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                fe4 fe4Var = (fe4) this.b;
                fe4Var.c();
                try {
                    fe4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    fe4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList14 = zsb.F;
                int size4 = arrayList14.size();
                for (int i24 = 0; i24 < size4; i24++) {
                    TLRPC.TL_theme tL_theme2 = ((ysb) arrayList14.get(i24)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            zsb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((of4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((hg4) this.b).i0(true);
                return;
            case 24:
                ((fg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                fi4 fi4Var = (fi4) ((ei4) this.b).g;
                ArrayList arrayList15 = fi4Var.h;
                if (!yfc.h(yfc.t0).p()) {
                    for (int i25 = 0; i25 < arrayList15.size(); i25++) {
                        if (((bi4) arrayList15.get(i25)).e && i25 != 0) {
                            c30 c30Var = fi4Var.J;
                            fi4 fi4Var2 = (fi4) c30Var.e;
                            ArrayList arrayList16 = fi4Var2.h;
                            SparseIntArray sparseIntArray2 = fi4Var2.m0;
                            int size5 = arrayList16.size();
                            if (i25 >= 0 && i25 < size5) {
                                ArrayList T0 = fg7.s1(yfc.t0).T0();
                                int i26 = sparseIntArray2.get(i25);
                                int i27 = ((bi4) arrayList16.get(i25)).a;
                                for (int i28 = i25 - 1; i28 >= 0; i28--) {
                                    sparseIntArray2.put(i28 + 1, sparseIntArray2.get(i28));
                                }
                                lf7 lf7Var = (lf7) T0.remove(i25);
                                lf7Var.f = 0;
                                T0.add(0, lf7Var);
                                sparseIntArray2.put(0, i26);
                                arrayList16.add(0, (bi4) arrayList16.remove(i25));
                                ((bi4) arrayList16.get(0)).a = i27;
                                for (int i29 = 0; i29 <= i25; i29++) {
                                    ((bi4) arrayList16.get(i29)).a = i29;
                                    ((lf7) T0.get(i29)).f = i29;
                                }
                                for (int i30 = 0; i30 <= i25; i30++) {
                                    if (fi4Var2.L == i30) {
                                        if (i30 == i25) {
                                            i7 = 0;
                                        } else {
                                            i7 = i30 + 1;
                                        }
                                        fi4Var2.M = i7;
                                        fi4Var2.L = i7;
                                    }
                                    if (fi4Var2.s0 == i30) {
                                        if (i30 == i25) {
                                            i6 = 0;
                                        } else {
                                            i6 = i30 + 1;
                                        }
                                        fi4Var2.t0 = i6;
                                        fi4Var2.s0 = i6;
                                    }
                                }
                                c30Var.j(i25, 0);
                                fi4Var2.K.s(((bi4) arrayList16.get(i25)).a, i27);
                                fi4Var2.o();
                                fi4Var2.E = true;
                                fi4Var2.G.setItemAnimator(fi4Var2.u0);
                            }
                            fi4Var.G.z0(0);
                            fi4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                zi4 zi4Var = (zi4) this.b;
                gl.r(zi4Var.o0);
                zi4Var.a.a(false, true);
                return;
            case 27:
                zi4 zi4Var2 = ((ni4) this.b).a;
                zi4Var2.h(zi4Var2.F, zi4Var2.G, zi4Var2.I, zi4Var2.H, zi4Var2.E, zi4Var2.K, zi4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((eu) this.b).g3).getMessagesController().q3();
                return;
            default:
                ej4 ej4Var = (ej4) this.b;
                ej4Var.s.a();
                ej4Var.n.invalidate();
                ej4Var.I.f0(true);
                return;
        }
    }

    public zw3(i84 i84Var, yk8 yk8Var) {
        this.a = (byte) 13;
        this.b = yk8Var;
    }

    public zw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
