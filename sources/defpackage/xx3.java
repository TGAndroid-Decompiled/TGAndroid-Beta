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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class xx3 implements Runnable {
    public final byte a;
    public final Object b;

    public xx3(y74 y74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 12;
        this.b = y74Var;
    }

    @Override
    public final void run() {
        xx3 xx3Var;
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        Object obj2;
        ArrayList arrayList;
        pc4 pc4Var;
        int i3;
        int i4;
        long j;
        ArrayList arrayList2;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        int i8 = 0;
        switch (this.a) {
            case 0:
                by3 by3Var = (by3) this.b;
                ArrayList arrayList3 = by3Var.y;
                ArrayList arrayList4 = by3Var.x;
                if (by3Var.r != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = by3Var.r;
                    tLObject.emoticon = by3Var.w;
                    tLObject.interaction = new TLObject();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList3.get(i9)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList4.get(i9)).longValue()) / 1000.0f);
                            jSONArray.put(i9, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tLObject.interaction.data = jSONObject.toString();
                        ?? tLMethod = new TLMethod();
                        long j2 = by3Var.N;
                        if (j2 != 0) {
                            tLMethod.top_msg_id = (int) j2;
                            tLMethod.flags |= 1;
                        }
                        tLMethod.action = tLObject;
                        tLMethod.peer = gg7.w1(by3Var.b).n1(by3Var.M);
                        ConnectionsManager.getInstance(by3Var.b).sendRequest(tLMethod, null);
                        by3Var.r = 0;
                        by3Var.w = null;
                        by3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        by3Var.r = 0;
                        xx3Var = null;
                        by3Var.w = null;
                        by3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        qe4.g(e, true);
                    }
                }
                xx3Var = null;
                by3Var.H = xx3Var;
                return;
            case 1:
                c41.e();
                gq8 gq8Var = new gq8((e) new wv0((w28) this.b), 14, false);
                gq8Var.setOnDismissListener(new j5((byte) 6));
                gq8Var.show();
                return;
            case 2:
                ((my3) this.b).F();
                return;
            case 3:
                ty3 ty3Var = (ty3) this.b;
                ArrayList arrayList5 = ty3Var.w;
                ArrayList arrayList6 = ty3Var.s;
                uy3 uy3Var = ty3Var.R;
                fz3 fz3Var = uy3Var.s;
                int i10 = fz3.B1;
                cw6 e0 = cw6.e0(fz3Var.a);
                String str = ty3Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList k0 = e0.k0(7, false);
                    ty3Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    ty3Var.H.clear();
                    ty3Var.n.clear();
                    ty3Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(k0);
                    ty3Var.y = k0.size() + ty3Var.y;
                    ty3Var.M = ty3Var.L;
                    ty3Var.f();
                    ky3 ky3Var = uy3Var.b;
                    int i11 = ky3.r3;
                    ky3Var.I1(0, 0);
                    uy3Var.f.c(false);
                    uy3Var.e.n(false);
                    return;
                } else if (uy3Var.a == 1 && wx3.d(ty3Var.L)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.emoticon = ty3Var.L;
                    tLMethod2.hash = 0L;
                    ConnectionsManager.getInstance(fz3Var.a).sendRequest(tLMethod2, new sy3(ty3Var, str, (byte) 0));
                    return;
                } else {
                    String[] H0 = pm.H0();
                    String[] strArr = ty3Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        cw6.e0(fz3Var.a).P(H0, false);
                    }
                    ty3Var.N = H0;
                    e0.Y(H0, ty3Var.L, false, new qu2(ty3Var, str, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 4:
                yy3 yy3Var = (yy3) ((u) this.b).b;
                if (!yy3Var.n) {
                    yy3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 5:
                cz3 cz3Var = (cz3) ((bz3) this.b).b;
                ArrayList arrayList7 = cz3Var.o;
                if (!arrayList7.isEmpty()) {
                    cz3Var.l.f(true, 0.0f);
                    int i12 = cz3Var.k + 1;
                    cz3Var.k = i12;
                    if (i12 > arrayList7.size() - 1) {
                        cz3Var.k = 0;
                    }
                    l89 l89Var = cz3Var.j;
                    l89Var.e((p99) arrayList7.get(cz3Var.k));
                    cz3Var.j = cz3Var.i;
                    cz3Var.i = l89Var;
                    cz3Var.p.invalidate();
                    return;
                }
                return;
            case 6:
                ((h04) this.b).a(true, true);
                return;
            case 7:
                f24 f24Var = (f24) this.b;
                if (f24Var.e0.getEmojiView() != null) {
                    w34 emojiView = f24Var.e0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = pz3.a;
                            int i13 = sparseIntArray.get(8);
                            if (i13 > 0) {
                                emojiView.T.I0();
                                emojiView.U(i13);
                                emojiView.D(i13, pm.M(-9.0f));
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
                y24 y24Var = (y24) this.b;
                z24 z24Var = y24Var.a;
                if (!z24Var.J.c0.J) {
                    ArrayList arrayList8 = new ArrayList();
                    z24Var.J.c0.d(true);
                    z24Var.F(new ly3(y24Var, arrayList8, (byte) 5), arrayList8, true);
                    return;
                }
                return;
            case 9:
                s24 s24Var = (s24) this.b;
                s24Var.x.f = true;
                s24Var.a(true);
                return;
            case 10:
                pm.U3(((o14) this.b).h, true, true);
                return;
            case 11:
                e84 e84Var = (e84) this.b;
                dx4 dx4Var = e84Var.C;
                Context context = e84Var.e;
                String str2 = pjf.a;
                int generateAudioSessionId = f20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                dx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((zjb) dx4Var.c).a.getLooper()) {
                    obj = dx4Var.e;
                } else {
                    if (myLooper == ((zjb) dx4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a7i.q(z);
                    obj = dx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    dx4Var.f = valueOf;
                    rf0 rf0Var = new rf0(dx4Var, valueOf, (byte) 0);
                    zjb zjbVar = (zjb) dx4Var.c;
                    if (zjbVar.a.getLooper().getThread().isAlive()) {
                        zjbVar.f(rf0Var);
                    }
                    zjb zjbVar2 = e84Var.l.h;
                    yjb b = zjbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = zjbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 12:
                e84 e84Var2 = ((y74) this.b).a;
                e84Var2.t1(null);
                e84Var2.g1(0, 0);
                return;
            case 13:
                wl8 wl8Var = (wl8) this.b;
                try {
                    synchronized (wl8Var) {
                    }
                    wl8Var.a.d(wl8Var.c, wl8Var.d);
                    wl8Var.a(true);
                    return;
                } catch (n74 e2) {
                    log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    une.c(e2);
                    return;
                }
            case 14:
                new zta(((ho2) this.b).getContext()).show();
                return;
            case 15:
                v94 v94Var = (v94) this.b;
                ((pmf) v94Var.a).f(new t94(v94Var, (byte) 5), true);
                return;
            case 16:
                int i14 = 0;
                ia4 ia4Var = (ia4) this.b;
                LongSparseArray longSparseArray = ia4Var.c;
                while (longSparseArray.size() > 0) {
                    int i15 = i14;
                    long keyAt = longSparseArray.keyAt(i15);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i15);
                    longSparseArray.removeAt(i15);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    ia4Var.d.addAll(arrayList9);
                    sbf sbfVar = new sbf(ia4Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        sbfVar.a(new ArrayList());
                    } else {
                        wi7 c0 = wi7.c0(ia4Var.a);
                        c0.a.b(new ov2(c0, arrayList9, sbfVar, (byte) 23));
                    }
                    i14 = 0;
                }
                longSparseArray.clear();
                return;
            case 17:
                mc4 mc4Var = (mc4) this.b;
                mc4Var.a(mc4Var.O);
                return;
            case 18:
                ((nc4) this.b).b();
                return;
            case 19:
                ((mo6) this.b).q();
                return;
            case 20:
                String str3 = "feed.likePost";
                yc4 yc4Var = (yc4) this.b;
                HashMap hashMap2 = yc4Var.c;
                ud3 ud3Var = yc4Var.a;
                String str4 = ud3Var.a;
                ArrayList arrayList10 = yc4Var.b;
                yc4Var.h = false;
                yc4Var.g = false;
                if (!yc4Var.f) {
                    yc4Var.c();
                    int i16 = zhf.w0;
                    for (int i17 = 0; i17 < 4; i17++) {
                        if (str4.equals(sc4.i(i17))) {
                            i16 = i17;
                        }
                    }
                    int g = sc4.g(i16);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        vc4 vc4Var = (vc4) it.next();
                        int i18 = g - vc4Var.j;
                        Integer num = vc4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i18 - i5 >= 3600) {
                            vc4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(vc4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        yc4Var.d();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i19 = 0;
                        while (i19 < size2) {
                            Object obj3 = arrayList10.get(i19);
                            i19++;
                            vc4 vc4Var2 = (vc4) obj3;
                            int i20 = size2;
                            if (hashMap2.containsKey(Long.valueOf(vc4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(vc4Var2);
                            size2 = i20;
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(yc4Var.j, arrayList11.size());
                        }
                        for (int i21 = 0; i21 < min; i21++) {
                            vc4 vc4Var3 = (vc4) arrayList10.get(i21);
                            if (vc4Var3.g.equals("feed.likePost") || vc4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i21);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        yc4Var.f = true;
                        int i22 = yc4Var.k + 1;
                        yc4Var.k = i22;
                        ug ugVar = new ug(yc4Var, i22, arrayList13, (byte) 5);
                        int i23 = -1;
                        for (int i24 = 0; i24 < 4; i24++) {
                            if (str4.equals(sc4.i(i24))) {
                                i23 = i24;
                            }
                        }
                        if (i23 < 0) {
                            sc4.e.postRunnable(new rc4(ugVar, (byte) 0), 0L);
                            i = i22;
                        } else {
                            ?? tLMethod3 = new TLMethod();
                            tLMethod3.events = new ArrayList<>();
                            int size3 = arrayList13.size();
                            int i25 = 0;
                            while (i25 < size3) {
                                Object obj4 = arrayList13.get(i25);
                                i25++;
                                vc4 vc4Var4 = (vc4) obj4;
                                int i26 = size3;
                                long j3 = vc4Var4.a;
                                tc4 tc4Var = vc4Var4.f;
                                i2 = i8;
                                int i27 = vc4Var4.d;
                                String str5 = str3;
                                i = i22;
                                h4c j4 = sc4.j(i23, j3, vc4Var4.b, vc4Var4.k, vc4Var4.l);
                                if (j4 == null) {
                                    sc4.e.postRunnable(new rc4(ugVar, (byte) 1), 0L);
                                } else if (!vc4Var4.g.equals(str5) && !vc4Var4.g.equals("feed.dislikePost")) {
                                    ?? tLObject2 = new TLObject();
                                    tLObject2.peer = j4;
                                    tLObject2.msg_id = i27;
                                    tLObject2.action = vc4Var4.g;
                                    tLObject2.surface = vc4Var4.e;
                                    tLObject2.flags = 96;
                                    if (tc4Var != null) {
                                        String str6 = tc4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = tc4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = i2;
                                        }
                                        tLObject2.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            j = l.longValue();
                                        } else {
                                            j = 0;
                                        }
                                        tLObject2.recommendation_id = j;
                                        tLObject2.recommendation_rank = tc4Var.b;
                                        tLObject2.recommendation_role = str6;
                                    }
                                    String str7 = vc4Var4.h;
                                    if (str7 != null) {
                                        tLObject2.flags |= 8;
                                        tLObject2.kind = str7;
                                    }
                                    Integer num2 = vc4Var4.i;
                                    if (num2 != null) {
                                        tLObject2.flags |= 16;
                                        tLObject2.duration_ms = num2.intValue();
                                    }
                                    tLObject2.event_time = vc4Var4.j;
                                    tLObject2.random_id = vc4Var4.c;
                                    tLMethod3.events.add(tLObject2);
                                    str3 = str5;
                                    size3 = i26;
                                    i8 = i2;
                                    i22 = i;
                                } else {
                                    ?? tLMethod4 = new TLMethod();
                                    ?? tLMethod5 = new TLMethod();
                                    tLMethod5.peer = j4;
                                    tLMethod4.peer = j4;
                                    tLMethod5.msg_id = i27;
                                    tLMethod4.msg_id = i27;
                                    obj2 = tLMethod5;
                                    if (vc4Var4.g.equals(str5)) {
                                        obj2 = tLMethod4;
                                    }
                                    arrayList = arrayList13;
                                    int[] iArr = {i2};
                                    int i28 = i23;
                                    pm.h3(new rg(ud3Var, iArr, i28, obj2, ugVar, arrayList, (byte) 6));
                                    pc4Var = new pc4((byte) 1, i28, iArr);
                                    sc4.e.postRunnable(new jt6(yc4Var, i, pc4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i22;
                            i2 = i8;
                            obj2 = tLMethod3;
                            arrayList = arrayList13;
                            int[] iArr2 = {i2};
                            int i282 = i23;
                            pm.h3(new rg(ud3Var, iArr2, i282, obj2, ugVar, arrayList, (byte) 6));
                            pc4Var = new pc4((byte) 1, i282, iArr2);
                            sc4.e.postRunnable(new jt6(yc4Var, i, pc4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        arrayList = arrayList13;
                        pc4Var = null;
                        sc4.e.postRunnable(new jt6(yc4Var, i, pc4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 22:
                ye4 ye4Var = (ye4) this.b;
                ye4Var.c();
                try {
                    ye4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ye4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 23:
                c1d c1dVar = (c1d) this.b;
                ArrayList arrayList14 = ave.F;
                int size4 = arrayList14.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    c1d c1dVar2 = ((zue) arrayList14.get(i29)).J;
                    if (c1dVar2 != null && c1dVar2.id == c1dVar.id) {
                        TLRPC.Document document2 = c1dVar2.document;
                        if (document2 != null && (document = c1dVar.document) != null) {
                            document2.file_reference = document.file_reference;
                            ave.x1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 24:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((hg4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 25:
                ((zg4) this.b).q0(true);
                return;
            case 26:
                ((yg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 27:
                qi4 qi4Var = (qi4) ((pi4) this.b).g;
                ArrayList arrayList15 = qi4Var.h;
                if (!zhf.h(zhf.w0).p()) {
                    for (int i30 = 0; i30 < arrayList15.size(); i30++) {
                        if (((mi4) arrayList15.get(i30)).e && i30 != 0) {
                            st stVar = qi4Var.M;
                            qi4 qi4Var2 = (qi4) stVar.e;
                            ArrayList arrayList16 = qi4Var2.h;
                            SparseIntArray sparseIntArray2 = qi4Var2.p0;
                            int size5 = arrayList16.size();
                            if (i30 >= 0 && i30 < size5) {
                                ArrayList V0 = gg7.w1(zhf.w0).V0();
                                int i31 = sparseIntArray2.get(i30);
                                int i32 = ((mi4) arrayList16.get(i30)).a;
                                for (int i33 = i30 - 1; i33 >= 0; i33--) {
                                    sparseIntArray2.put(i33 + 1, sparseIntArray2.get(i33));
                                }
                                mf7 mf7Var = (mf7) V0.remove(i30);
                                mf7Var.f = 0;
                                V0.add(0, mf7Var);
                                sparseIntArray2.put(0, i31);
                                arrayList16.add(0, (mi4) arrayList16.remove(i30));
                                ((mi4) arrayList16.get(0)).a = i32;
                                for (int i34 = 0; i34 <= i30; i34++) {
                                    ((mi4) arrayList16.get(i34)).a = i34;
                                    ((mf7) V0.get(i34)).f = i34;
                                }
                                for (int i35 = 0; i35 <= i30; i35++) {
                                    if (qi4Var2.O == i35) {
                                        if (i35 == i30) {
                                            i7 = 0;
                                        } else {
                                            i7 = i35 + 1;
                                        }
                                        qi4Var2.P = i7;
                                        qi4Var2.O = i7;
                                    }
                                    if (qi4Var2.v0 == i35) {
                                        if (i35 == i30) {
                                            i6 = 0;
                                        } else {
                                            i6 = i35 + 1;
                                        }
                                        qi4Var2.w0 = i6;
                                        qi4Var2.v0 = i6;
                                    }
                                }
                                stVar.j(i30, 0);
                                qi4Var2.N.p0(((mi4) arrayList16.get(i30)).a, i32);
                                qi4Var2.o();
                                qi4Var2.H = true;
                                qi4Var2.J.setItemAnimator(qi4Var2.x0);
                            }
                            qi4Var.J.B0(0);
                            qi4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 28:
                hj4 hj4Var = (hj4) this.b;
                pm.r(hj4Var.r0);
                hj4Var.a.a(false, true);
                return;
            default:
                hj4 hj4Var2 = (hj4) ((qo2) this.b).b;
                hj4Var2.h(hj4Var2.I, hj4Var2.J, hj4Var2.L, hj4Var2.K, hj4Var2.H, hj4Var2.N, hj4Var2.x, false);
                return;
        }
    }

    public xx3(o84 o84Var, wl8 wl8Var) {
        this.a = (byte) 13;
        this.b = wl8Var;
    }

    public xx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
