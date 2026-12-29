package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.widget.ImageView;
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
import org.webrtc.EglBase;
public final class xy3 implements Runnable {
    public final byte a;
    public final Object b;

    public xy3(z94 z94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 15;
        this.b = z94Var;
    }

    @Override
    public final void run() {
        xy3 xy3Var;
        boolean z;
        Object obj;
        int min;
        int i;
        Object obj2;
        ArrayList arrayList;
        qe4 qe4Var;
        int i2;
        int i3;
        long j;
        ArrayList arrayList2;
        int i4;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((EglBase.EglConnection) this.b).release();
                return;
            case 1:
                f21.u(((hz3) ((bw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                hz3 hz3Var = ((gz3) this.b).a;
                hz3Var.q1.setVisibility(4);
                hz3Var.p1.setVisibility(4);
                ImageView imageView = hz3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 3:
                sz3 sz3Var = (sz3) this.b;
                ArrayList arrayList3 = sz3Var.y;
                ArrayList arrayList4 = sz3Var.x;
                if (sz3Var.r != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = sz3Var.r;
                    tLObject.emoticon = sz3Var.w;
                    tLObject.interaction = new TLObject();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList3.get(i5)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList4.get(i5)).longValue()) / 1000.0f);
                            jSONArray.put(i5, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tLObject.interaction.data = jSONObject.toString();
                        ?? tLMethod = new TLMethod();
                        long j2 = sz3Var.N;
                        if (j2 != 0) {
                            tLMethod.top_msg_id = (int) j2;
                            tLMethod.flags |= 1;
                        }
                        tLMethod.action = tLObject;
                        tLMethod.peer = mk7.w1(sz3Var.b).n1(sz3Var.M);
                        ConnectionsManager.getInstance(sz3Var.b).sendRequest(tLMethod, null);
                        sz3Var.r = 0;
                        sz3Var.w = null;
                        sz3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        sz3Var.r = 0;
                        xy3Var = null;
                        sz3Var.w = null;
                        sz3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        ug4.g(e, true);
                    }
                }
                xy3Var = null;
                sz3Var.H = xy3Var;
                return;
            case 4:
                o41.e();
                dv8 dv8Var = new dv8((e) new hw0((g78) this.b), 14, false);
                dv8Var.setOnDismissListener(new h5((byte) 6));
                dv8Var.show();
                return;
            case 5:
                ((d04) this.b).F();
                return;
            case 6:
                k04 k04Var = (k04) this.b;
                ArrayList arrayList5 = k04Var.w;
                ArrayList arrayList6 = k04Var.s;
                l04 l04Var = k04Var.R;
                w04 w04Var = l04Var.s;
                int i6 = w04.B1;
                zz6 e0 = zz6.e0(w04Var.a);
                String str = k04Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList k0 = e0.k0(7, false);
                    k04Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    k04Var.H.clear();
                    k04Var.n.clear();
                    k04Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(k0);
                    k04Var.y = k0.size() + k04Var.y;
                    k04Var.M = k04Var.L;
                    k04Var.f();
                    b04 b04Var = l04Var.b;
                    int i7 = b04.r3;
                    b04Var.I1(0, 0);
                    l04Var.f.c(false);
                    l04Var.e.n(false);
                    return;
                } else if (l04Var.a == 1 && oz3.d(k04Var.L)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.emoticon = k04Var.L;
                    tLMethod2.hash = 0L;
                    ConnectionsManager.getInstance(w04Var.a).sendRequest(tLMethod2, new j04(k04Var, str, (byte) 0));
                    return;
                } else {
                    String[] H0 = nm.H0();
                    String[] strArr = k04Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        zz6.e0(w04Var.a).P(H0, false);
                    }
                    k04Var.N = H0;
                    e0.Y(H0, k04Var.L, false, new fw2(k04Var, str, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 7:
                p04 p04Var = (p04) ((u) this.b).b;
                if (!p04Var.n) {
                    p04Var.r.setVisibility(8);
                    return;
                }
                return;
            case 8:
                t04 t04Var = (t04) ((s04) this.b).b;
                ArrayList arrayList7 = t04Var.o;
                if (!arrayList7.isEmpty()) {
                    t04Var.l.f(true, 0.0f);
                    int i8 = t04Var.k + 1;
                    t04Var.k = i8;
                    if (i8 > arrayList7.size() - 1) {
                        t04Var.k = 0;
                    }
                    wd9 wd9Var = t04Var.j;
                    wd9Var.e((af9) arrayList7.get(t04Var.k));
                    t04Var.j = t04Var.i;
                    t04Var.i = wd9Var;
                    t04Var.p.invalidate();
                    return;
                }
                return;
            case 9:
                ((b24) this.b).a(true, true);
                return;
            case 10:
                z34 z34Var = (z34) this.b;
                if (z34Var.e0.getEmojiView() != null) {
                    u54 emojiView = z34Var.e0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = g14.a;
                            int i9 = sparseIntArray.get(8);
                            if (i9 > 0) {
                                emojiView.T.I0();
                                emojiView.U(i9);
                                emojiView.D(i9, nm.M(-9.0f));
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
            case 11:
                u44 u44Var = (u44) this.b;
                v44 v44Var = u44Var.a;
                if (!v44Var.J.c0.J) {
                    ArrayList arrayList8 = new ArrayList();
                    v44Var.J.c0.d(true);
                    v44Var.F(new c04(u44Var, arrayList8, (byte) 5), arrayList8, true);
                    return;
                }
                return;
            case 12:
                n44 n44Var = (n44) this.b;
                n44Var.x.f = true;
                n44Var.a(true);
                return;
            case 13:
                nm.U3(((i34) this.b).h, true, true);
                return;
            case 14:
                fa4 fa4Var = (fa4) this.b;
                tz4 tz4Var = fa4Var.C;
                Context context = fa4Var.e;
                String str2 = lbf.a;
                int generateAudioSessionId = k20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                tz4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((krb) tz4Var.c).a.getLooper()) {
                    obj = tz4Var.e;
                } else {
                    if (myLooper == ((krb) tz4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wyh.q(z);
                    obj = tz4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    tz4Var.f = valueOf;
                    xf0 xf0Var = new xf0(tz4Var, valueOf, (byte) 0);
                    krb krbVar = (krb) tz4Var.c;
                    if (krbVar.a.getLooper().getThread().isAlive()) {
                        krbVar.f(xf0Var);
                    }
                    krb krbVar2 = fa4Var.l.h;
                    jrb b = krbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = krbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 15:
                fa4 fa4Var2 = ((z94) this.b).a;
                fa4Var2.t1(null);
                fa4Var2.g1(0, 0);
                return;
            case 16:
                qq8 qq8Var = (qq8) this.b;
                try {
                    synchronized (qq8Var) {
                    }
                    qq8Var.a.d(qq8Var.c, qq8Var.d);
                    qq8Var.a(true);
                    return;
                } catch (o94 e2) {
                    tgg.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    cze.i(e2);
                    return;
                }
            case 17:
                new r0b(((vp2) this.b).getContext()).show();
                return;
            case 18:
                wb4 wb4Var = (wb4) this.b;
                ((mef) wb4Var.a).f(new ub4(wb4Var, (byte) 5), true);
                return;
            case 19:
                jc4 jc4Var = (jc4) this.b;
                LongSparseArray longSparseArray = jc4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    jc4Var.d.addAll(arrayList9);
                    k3f k3fVar = new k3f(jc4Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        k3fVar.a(new ArrayList());
                    } else {
                        cn7 c0 = cn7.c0(jc4Var.a);
                        c0.a.b(new ex2(c0, arrayList9, k3fVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 20:
                ne4 ne4Var = (ne4) this.b;
                ne4Var.a(ne4Var.O);
                return;
            case 21:
                ((oe4) this.b).b();
                return;
            case 22:
                ((ue4) this.b).a();
                return;
            case 23:
                bf4 bf4Var = (bf4) this.b;
                HashMap hashMap2 = bf4Var.c;
                te4 te4Var = bf4Var.a;
                String str3 = te4Var.a;
                ArrayList arrayList10 = bf4Var.b;
                bf4Var.h = false;
                bf4Var.g = false;
                if (!bf4Var.f) {
                    bf4Var.c();
                    int i10 = t9f.w0;
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (str3.equals(ve4.i(i11))) {
                            i10 = i11;
                        }
                    }
                    int g = ve4.g(i10);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        ye4 ye4Var = (ye4) it.next();
                        int i12 = g - ye4Var.j;
                        Integer num = ye4Var.i;
                        if (num != null) {
                            i4 = num.intValue() / 1000;
                        } else {
                            i4 = 0;
                        }
                        if (i12 - i4 >= 3600) {
                            ye4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(ye4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        bf4Var.d();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj3 = arrayList10.get(i13);
                            i13++;
                            ye4 ye4Var2 = (ye4) obj3;
                            if (hashMap2.containsKey(Long.valueOf(ye4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(ye4Var2);
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(bf4Var.j, arrayList11.size());
                        }
                        for (int i14 = 0; i14 < min; i14++) {
                            ye4 ye4Var3 = (ye4) arrayList10.get(i14);
                            if (ye4Var3.g.equals("feed.likePost") || ye4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i14);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        bf4Var.f = true;
                        int i15 = bf4Var.k + 1;
                        bf4Var.k = i15;
                        tg tgVar = new tg(bf4Var, i15, arrayList13, (byte) 5);
                        int i16 = -1;
                        for (int i17 = 0; i17 < 4; i17++) {
                            if (str3.equals(ve4.i(i17))) {
                                i16 = i17;
                            }
                        }
                        if (i16 < 0) {
                            ve4.e.postRunnable(new se4(tgVar, (byte) 0), 0L);
                            i = i15;
                        } else {
                            ?? tLMethod3 = new TLMethod();
                            tLMethod3.events = new ArrayList<>();
                            int size3 = arrayList13.size();
                            int i18 = 0;
                            while (i18 < size3) {
                                Object obj4 = arrayList13.get(i18);
                                int i19 = i18 + 1;
                                ye4 ye4Var4 = (ye4) obj4;
                                long j3 = ye4Var4.a;
                                we4 we4Var = ye4Var4.f;
                                int i20 = ye4Var4.d;
                                int i21 = size3;
                                i = i15;
                                g8c j4 = ve4.j(i16, j3, ye4Var4.b, ye4Var4.k, ye4Var4.l);
                                if (j4 == null) {
                                    ve4.e.postRunnable(new se4(tgVar, (byte) 1), 0L);
                                } else if (!ye4Var4.g.equals("feed.likePost") && !ye4Var4.g.equals("feed.dislikePost")) {
                                    ?? tLObject2 = new TLObject();
                                    tLObject2.peer = j4;
                                    tLObject2.msg_id = i20;
                                    tLObject2.action = ye4Var4.g;
                                    tLObject2.surface = ye4Var4.e;
                                    tLObject2.flags = 96;
                                    if (we4Var != null) {
                                        String str4 = we4Var.c;
                                        if (str4 != null) {
                                            i2 = 4;
                                        } else {
                                            i2 = 0;
                                        }
                                        Long l = we4Var.a;
                                        if (l != null) {
                                            i3 = 3;
                                        } else {
                                            i3 = 0;
                                        }
                                        tLObject2.flags = 96 | i2 | i3;
                                        if (l != null) {
                                            j = l.longValue();
                                        } else {
                                            j = 0;
                                        }
                                        tLObject2.recommendation_id = j;
                                        tLObject2.recommendation_rank = we4Var.b;
                                        tLObject2.recommendation_role = str4;
                                    }
                                    String str5 = ye4Var4.h;
                                    if (str5 != null) {
                                        tLObject2.flags |= 8;
                                        tLObject2.kind = str5;
                                    }
                                    Integer num2 = ye4Var4.i;
                                    if (num2 != null) {
                                        tLObject2.flags |= 16;
                                        tLObject2.duration_ms = num2.intValue();
                                    }
                                    tLObject2.event_time = ye4Var4.j;
                                    tLObject2.random_id = ye4Var4.c;
                                    tLMethod3.events.add(tLObject2);
                                    size3 = i21;
                                    i18 = i19;
                                    i15 = i;
                                } else {
                                    ?? tLMethod4 = new TLMethod();
                                    ?? tLMethod5 = new TLMethod();
                                    tLMethod5.peer = j4;
                                    tLMethod4.peer = j4;
                                    tLMethod5.msg_id = i20;
                                    tLMethod4.msg_id = i20;
                                    obj2 = tLMethod5;
                                    if (ye4Var4.g.equals("feed.likePost")) {
                                        obj2 = tLMethod4;
                                    }
                                    int[] iArr = {0};
                                    pg pgVar = new pg(te4Var, iArr, i16, obj2, tgVar, arrayList13, (byte) 6);
                                    arrayList = arrayList13;
                                    nm.h3(pgVar);
                                    qe4Var = new qe4((byte) 1, i16, iArr);
                                    ve4.e.postRunnable(new ww6(bf4Var, i, qe4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i15;
                            obj2 = tLMethod3;
                            int[] iArr2 = {0};
                            pg pgVar2 = new pg(te4Var, iArr2, i16, obj2, tgVar, arrayList13, (byte) 6);
                            arrayList = arrayList13;
                            nm.h3(pgVar2);
                            qe4Var = new qe4((byte) 1, i16, iArr2);
                            ve4.e.postRunnable(new ww6(bf4Var, i, qe4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        arrayList = arrayList13;
                        qe4Var = null;
                        ve4.e.postRunnable(new ww6(bf4Var, i, qe4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 25:
                ch4 ch4Var = (ch4) this.b;
                ch4Var.c();
                try {
                    ch4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ch4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 26:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList14 = yle.F;
                int size4 = arrayList14.size();
                for (int i22 = 0; i22 < size4; i22++) {
                    TLRPC.TL_theme tL_theme2 = ((xle) arrayList14.get(i22)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            yle.x1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 27:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((li4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 28:
                ((fj4) this.b).r0(true);
                return;
            default:
                ((dj4) this.b).a.getBackground().setState(new int[0]);
                return;
        }
    }

    public xy3(pa4 pa4Var, qq8 qq8Var) {
        this.a = (byte) 16;
        this.b = qq8Var;
    }

    public xy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
