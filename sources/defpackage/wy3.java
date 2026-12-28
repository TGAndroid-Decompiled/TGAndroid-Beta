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
public final class wy3 implements Runnable {
    public final byte a;
    public final Object b;

    public wy3(y94 y94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 15;
        this.b = y94Var;
    }

    @Override
    public final void run() {
        wy3 wy3Var;
        boolean z;
        Object obj;
        int min;
        int i;
        Object obj2;
        ArrayList arrayList;
        pe4 pe4Var;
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
                e21.u(((gz3) ((bw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                gz3 gz3Var = ((fz3) this.b).a;
                gz3Var.q1.setVisibility(4);
                gz3Var.p1.setVisibility(4);
                ImageView imageView = gz3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 3:
                rz3 rz3Var = (rz3) this.b;
                ArrayList arrayList3 = rz3Var.y;
                ArrayList arrayList4 = rz3Var.x;
                if (rz3Var.r != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = rz3Var.r;
                    tLObject.emoticon = rz3Var.w;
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
                        long j2 = rz3Var.N;
                        if (j2 != 0) {
                            tLMethod.top_msg_id = (int) j2;
                            tLMethod.flags |= 1;
                        }
                        tLMethod.action = tLObject;
                        tLMethod.peer = gj7.w1(rz3Var.b).n1(rz3Var.M);
                        ConnectionsManager.getInstance(rz3Var.b).sendRequest(tLMethod, null);
                        rz3Var.r = 0;
                        rz3Var.w = null;
                        rz3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        rz3Var.r = 0;
                        wy3Var = null;
                        rz3Var.w = null;
                        rz3Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        tg4.g(e, true);
                    }
                }
                wy3Var = null;
                rz3Var.H = wy3Var;
                return;
            case 4:
                n41.e();
                lt8 lt8Var = new lt8((e) new hw0((o58) this.b), 14, false);
                lt8Var.setOnDismissListener(new h5((byte) 6));
                lt8Var.show();
                return;
            case 5:
                ((c04) this.b).F();
                return;
            case 6:
                j04 j04Var = (j04) this.b;
                ArrayList arrayList5 = j04Var.w;
                ArrayList arrayList6 = j04Var.s;
                k04 k04Var = j04Var.R;
                v04 v04Var = k04Var.s;
                int i6 = v04.B1;
                sy6 e0 = sy6.e0(v04Var.a);
                String str = j04Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList k0 = e0.k0(7, false);
                    j04Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    j04Var.H.clear();
                    j04Var.n.clear();
                    j04Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(k0);
                    j04Var.y = k0.size() + j04Var.y;
                    j04Var.M = j04Var.L;
                    j04Var.f();
                    a04 a04Var = k04Var.b;
                    int i7 = a04.r3;
                    a04Var.I1(0, 0);
                    k04Var.f.c(false);
                    k04Var.e.n(false);
                    return;
                } else if (k04Var.a == 1 && nz3.d(j04Var.L)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.emoticon = j04Var.L;
                    tLMethod2.hash = 0L;
                    ConnectionsManager.getInstance(v04Var.a).sendRequest(tLMethod2, new i04(j04Var, str, (byte) 0));
                    return;
                } else {
                    String[] H0 = nm.H0();
                    String[] strArr = j04Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        sy6.e0(v04Var.a).P(H0, false);
                    }
                    j04Var.N = H0;
                    e0.Y(H0, j04Var.L, false, new ew2(j04Var, str, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 7:
                o04 o04Var = (o04) ((u) this.b).b;
                if (!o04Var.n) {
                    o04Var.r.setVisibility(8);
                    return;
                }
                return;
            case 8:
                s04 s04Var = (s04) ((r04) this.b).b;
                ArrayList arrayList7 = s04Var.o;
                if (!arrayList7.isEmpty()) {
                    s04Var.l.f(true, 0.0f);
                    int i8 = s04Var.k + 1;
                    s04Var.k = i8;
                    if (i8 > arrayList7.size() - 1) {
                        s04Var.k = 0;
                    }
                    ec9 ec9Var = s04Var.j;
                    ec9Var.e((id9) arrayList7.get(s04Var.k));
                    s04Var.j = s04Var.i;
                    s04Var.i = ec9Var;
                    s04Var.p.invalidate();
                    return;
                }
                return;
            case 9:
                ((a24) this.b).a(true, true);
                return;
            case 10:
                y34 y34Var = (y34) this.b;
                if (y34Var.e0.getEmojiView() != null) {
                    t54 emojiView = y34Var.e0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = f14.a;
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
                t44 t44Var = (t44) this.b;
                u44 u44Var = t44Var.a;
                if (!u44Var.J.c0.J) {
                    ArrayList arrayList8 = new ArrayList();
                    u44Var.J.c0.d(true);
                    u44Var.F(new b04(t44Var, arrayList8, (byte) 5), arrayList8, true);
                    return;
                }
                return;
            case 12:
                m44 m44Var = (m44) this.b;
                m44Var.x.f = true;
                m44Var.a(true);
                return;
            case 13:
                nm.U3(((h34) this.b).h, true, true);
                return;
            case 14:
                ea4 ea4Var = (ea4) this.b;
                sz4 sz4Var = ea4Var.C;
                Context context = ea4Var.e;
                String str2 = t7f.a;
                int generateAudioSessionId = k20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sz4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((cpb) sz4Var.c).a.getLooper()) {
                    obj = sz4Var.e;
                } else {
                    if (myLooper == ((cpb) sz4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    evh.q(z);
                    obj = sz4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sz4Var.f = valueOf;
                    xf0 xf0Var = new xf0(sz4Var, valueOf, (byte) 0);
                    cpb cpbVar = (cpb) sz4Var.c;
                    if (cpbVar.a.getLooper().getThread().isAlive()) {
                        cpbVar.f(xf0Var);
                    }
                    cpb cpbVar2 = ea4Var.l.h;
                    bpb b = cpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = cpbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 15:
                ea4 ea4Var2 = ((y94) this.b).a;
                ea4Var2.t1(null);
                ea4Var2.g1(0, 0);
                return;
            case 16:
                yo8 yo8Var = (yo8) this.b;
                try {
                    synchronized (yo8Var) {
                    }
                    yo8Var.a.d(yo8Var.c, yo8Var.d);
                    yo8Var.a(true);
                    return;
                } catch (n94 e2) {
                    cdg.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    wte.l(e2);
                    return;
                }
            case 17:
                new wya(((up2) this.b).getContext()).show();
                return;
            case 18:
                vb4 vb4Var = (vb4) this.b;
                ((qaf) vb4Var.a).f(new tb4(vb4Var, (byte) 5), true);
                return;
            case 19:
                ic4 ic4Var = (ic4) this.b;
                LongSparseArray longSparseArray = ic4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    ic4Var.d.addAll(arrayList9);
                    yze yzeVar = new yze(ic4Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        yzeVar.a(new ArrayList());
                    } else {
                        xl7 b0 = xl7.b0(ic4Var.a);
                        b0.a.b(new u03(b0, arrayList9, yzeVar, (byte) 22));
                    }
                }
                longSparseArray.clear();
                return;
            case 20:
                me4 me4Var = (me4) this.b;
                me4Var.a(me4Var.O);
                return;
            case 21:
                ((ne4) this.b).b();
                return;
            case 22:
                ((te4) this.b).a();
                return;
            case 23:
                af4 af4Var = (af4) this.b;
                HashMap hashMap2 = af4Var.c;
                se4 se4Var = af4Var.a;
                String str3 = se4Var.a;
                ArrayList arrayList10 = af4Var.b;
                af4Var.h = false;
                af4Var.g = false;
                if (!af4Var.f) {
                    af4Var.c();
                    int i10 = b6f.w0;
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (str3.equals(ue4.i(i11))) {
                            i10 = i11;
                        }
                    }
                    int g = ue4.g(i10);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        xe4 xe4Var = (xe4) it.next();
                        int i12 = g - xe4Var.j;
                        Integer num = xe4Var.i;
                        if (num != null) {
                            i4 = num.intValue() / 1000;
                        } else {
                            i4 = 0;
                        }
                        if (i12 - i4 >= 3600) {
                            xe4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(xe4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        af4Var.d();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj3 = arrayList10.get(i13);
                            i13++;
                            xe4 xe4Var2 = (xe4) obj3;
                            if (hashMap2.containsKey(Long.valueOf(xe4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(xe4Var2);
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(af4Var.j, arrayList11.size());
                        }
                        for (int i14 = 0; i14 < min; i14++) {
                            xe4 xe4Var3 = (xe4) arrayList10.get(i14);
                            if (xe4Var3.g.equals("feed.likePost") || xe4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i14);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        af4Var.f = true;
                        int i15 = af4Var.k + 1;
                        af4Var.k = i15;
                        tg tgVar = new tg(af4Var, i15, arrayList13, (byte) 5);
                        int i16 = -1;
                        for (int i17 = 0; i17 < 4; i17++) {
                            if (str3.equals(ue4.i(i17))) {
                                i16 = i17;
                            }
                        }
                        if (i16 < 0) {
                            ue4.e.postRunnable(new re4(tgVar, (byte) 0), 0L);
                            i = i15;
                        } else {
                            ?? tLMethod3 = new TLMethod();
                            tLMethod3.events = new ArrayList<>();
                            int size3 = arrayList13.size();
                            int i18 = 0;
                            while (i18 < size3) {
                                Object obj4 = arrayList13.get(i18);
                                int i19 = i18 + 1;
                                xe4 xe4Var4 = (xe4) obj4;
                                long j3 = xe4Var4.a;
                                ve4 ve4Var = xe4Var4.f;
                                int i20 = xe4Var4.d;
                                int i21 = size3;
                                i = i15;
                                p5c j4 = ue4.j(i16, j3, xe4Var4.b, xe4Var4.k, xe4Var4.l);
                                if (j4 == null) {
                                    ue4.e.postRunnable(new re4(tgVar, (byte) 1), 0L);
                                } else if (!xe4Var4.g.equals("feed.likePost") && !xe4Var4.g.equals("feed.dislikePost")) {
                                    ?? tLObject2 = new TLObject();
                                    tLObject2.peer = j4;
                                    tLObject2.msg_id = i20;
                                    tLObject2.action = xe4Var4.g;
                                    tLObject2.surface = xe4Var4.e;
                                    tLObject2.flags = 96;
                                    if (ve4Var != null) {
                                        String str4 = ve4Var.c;
                                        if (str4 != null) {
                                            i2 = 4;
                                        } else {
                                            i2 = 0;
                                        }
                                        Long l = ve4Var.a;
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
                                        tLObject2.recommendation_rank = ve4Var.b;
                                        tLObject2.recommendation_role = str4;
                                    }
                                    String str5 = xe4Var4.h;
                                    if (str5 != null) {
                                        tLObject2.flags |= 8;
                                        tLObject2.kind = str5;
                                    }
                                    Integer num2 = xe4Var4.i;
                                    if (num2 != null) {
                                        tLObject2.flags |= 16;
                                        tLObject2.duration_ms = num2.intValue();
                                    }
                                    tLObject2.event_time = xe4Var4.j;
                                    tLObject2.random_id = xe4Var4.c;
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
                                    if (xe4Var4.g.equals("feed.likePost")) {
                                        obj2 = tLMethod4;
                                    }
                                    int[] iArr = {0};
                                    pg pgVar = new pg(se4Var, iArr, i16, obj2, tgVar, arrayList13, (byte) 6);
                                    arrayList = arrayList13;
                                    nm.h3(pgVar);
                                    pe4Var = new pe4((byte) 1, i16, iArr);
                                    ue4.e.postRunnable(new qv6(af4Var, i, pe4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i15;
                            obj2 = tLMethod3;
                            int[] iArr2 = {0};
                            pg pgVar2 = new pg(se4Var, iArr2, i16, obj2, tgVar, arrayList13, (byte) 6);
                            arrayList = arrayList13;
                            nm.h3(pgVar2);
                            pe4Var = new pe4((byte) 1, i16, iArr2);
                            ue4.e.postRunnable(new qv6(af4Var, i, pe4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        arrayList = arrayList13;
                        pe4Var = null;
                        ue4.e.postRunnable(new qv6(af4Var, i, pe4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 25:
                bh4 bh4Var = (bh4) this.b;
                bh4Var.c();
                try {
                    bh4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    bh4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 26:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList14 = aje.F;
                int size4 = arrayList14.size();
                for (int i22 = 0; i22 < size4; i22++) {
                    TLRPC.TL_theme tL_theme2 = ((zie) arrayList14.get(i22)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            aje.x1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 27:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((ki4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 28:
                ((ej4) this.b).r0(true);
                return;
            default:
                ((cj4) this.b).a.getBackground().setState(new int[0]);
                return;
        }
    }

    public wy3(oa4 oa4Var, yo8 yo8Var) {
        this.a = (byte) 16;
        this.b = yo8Var;
    }

    public wy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
