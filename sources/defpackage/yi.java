package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yi implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public yi(int i, long j, sy0 sy0Var, iub iubVar, wue wueVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = iubVar;
        this.d = sy0Var;
        this.h = wueVar;
    }

    @Override
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        String a0;
        int i2;
        tyb tybVar = null;
        r6 = null;
        iqb iqbVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                k61 k61Var = (k61) this.f;
                sy0 sy0Var = (sy0) this.d;
                long j = this.c;
                jxb jxbVar = (jxb) this.h;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(i3).o4(g8dVar.users, false);
                    gg7.w1(i3).h4(g8dVar.chats, false);
                    ArrayList z0 = gg7.z0(g8dVar, i4d.class);
                    int size = z0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = z0.get(i4);
                        i4++;
                        tybVar = ((i4d) obj).call;
                    }
                    Utilities.d.b(new og(i3, g8dVar, (byte) 0));
                    if (tybVar != null && LaunchActivity.N1 != null) {
                        sy0Var.dismiss();
                        hba.B(i3).q0(fba.a(j, tybVar.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof wu1) {
                                wu1 wu1Var = (wu1) T;
                                if (wu1Var.a() == j && wu1Var.k4 == 0) {
                                    return;
                                }
                            }
                            T.presentFragment(wu1.ra(j));
                            return;
                        }
                        return;
                    }
                    k61Var.setLoading(false);
                    return;
                } else if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    gg7.w1(i3).o4(csdVar.users, false);
                    gg7.w1(i3).h4(csdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        k61Var.setLoading(false);
                        return;
                    }
                    ?? tLObject2 = new TLObject();
                    tyb tybVar2 = csdVar.call;
                    tLObject2.id = tybVar2.id;
                    tLObject2.access_hash = tybVar2.access_hash;
                    sy0Var.dismiss();
                    pei.g(LaunchActivity.N1, i3, tLObject2, false, csdVar.call, null);
                    hba.B(i3).q0(fba.a(j, csdVar.call.invite_link));
                    return;
                } else if (jxbVar != null) {
                    qp8.v(sy0Var.H, null, jxbVar, false);
                    return;
                } else {
                    return;
                }
            case 1:
                int i5 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                iub iubVar = (iub) this.f;
                qu0.g(i5).f(context, j2, iubVar.bot_id, new zg1(i5, j2, (sy0) this.d, iubVar, (wue) this.h, context));
                return;
            case 2:
                final g97 g97Var = (g97) this.f;
                jxb jxbVar2 = (jxb) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                long j3 = this.c;
                final int i6 = this.b;
                iqb iqbVar2 = (iqb) this.d;
                Integer num3 = 0;
                if (jxbVar2 == null && (tLObject3 instanceof Vector)) {
                    Vector vector2 = (Vector) tLObject3;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList3 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = vector2.objects.get(i7);
                        if (obj2 instanceof zqc) {
                            zqc zqcVar = (zqc) obj2;
                            int i8 = zqcVar.date;
                            num = num3;
                            long j4 = zqcVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                gg7.w1(i6).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i8)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        gg7.w1(i6).b2(l);
                                        num2 = num;
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList.add(l);
                                        vector = vector2;
                                        i = i7;
                                        i7 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        vector = vector2;
                                        i = i7;
                                        gg7.w1(i6).O0(Long.valueOf(-l.longValue()));
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        i7 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        vector = vector2;
                        i = i7;
                        i7 = i + 1;
                        vector2 = vector;
                        num3 = num2;
                    }
                    if (arrayList.isEmpty()) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            Pair pair = (Pair) arrayList3.get(i9);
                            g97Var.a.add((Long) pair.first);
                            g97Var.b.add((Integer) pair.second);
                            g97Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        g97Var.b();
                        return;
                    } else if (gd2.T(iqbVar2)) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = gg7.w1(i6).r4.f1.f();
                        tLMethod.offset = 0;
                        tLMethod.filter = new dqb((byte) 3);
                        tLMethod.channel = gg7.w1(i6).j1(iqbVar2.id);
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject4, jxb jxbVar3) {
                                switch (r5) {
                                    case 0:
                                        final g97 g97Var2 = g97Var;
                                        final int i10 = i6;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i11 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i12 = i10;
                                                TLObject tLObject5 = tLObject4;
                                                g97 g97Var3 = g97Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            qld qldVar = (qld) tLObject5;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar = qldVar.users.get(i13);
                                                                gg7.w1(i12).n4(s8dVar, false, false);
                                                                hashMap3.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i11 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i11);
                                                                g97Var3.a.add((Long) pair2.first);
                                                                g97Var3.b.add((Integer) pair2.second);
                                                                g97Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i11++;
                                                            }
                                                        }
                                                        g97Var3.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            ihd ihdVar = (ihd) tLObject5;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i14);
                                                                gg7.w1(i12).n4(s8dVar2, false, false);
                                                                hashMap3.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i11 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i11);
                                                                g97Var3.a.add((Long) pair3.first);
                                                                g97Var3.b.add((Integer) pair3.second);
                                                                g97Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i11++;
                                                            }
                                                        }
                                                        g97Var3.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final g97 g97Var3 = g97Var;
                                        final int i11 = i6;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i12 = i11;
                                                TLObject tLObject5 = tLObject4;
                                                g97 g97Var32 = g97Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            qld qldVar = (qld) tLObject5;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar = qldVar.users.get(i13);
                                                                gg7.w1(i12).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            ihd ihdVar = (ihd) tLObject5;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i14);
                                                                gg7.w1(i12).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.chat_id = iqbVar2.id;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod2, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject4, jxb jxbVar3) {
                                switch (r5) {
                                    case 0:
                                        final g97 g97Var2 = g97Var;
                                        final int i10 = i6;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i12 = i10;
                                                TLObject tLObject5 = tLObject4;
                                                g97 g97Var32 = g97Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            qld qldVar = (qld) tLObject5;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar = qldVar.users.get(i13);
                                                                gg7.w1(i12).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            ihd ihdVar = (ihd) tLObject5;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i14);
                                                                gg7.w1(i12).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final g97 g97Var3 = g97Var;
                                        final int i11 = i6;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i12 = i11;
                                                TLObject tLObject5 = tLObject4;
                                                g97 g97Var32 = g97Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            qld qldVar = (qld) tLObject5;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar = qldVar.users.get(i13);
                                                                gg7.w1(i12).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            ihd ihdVar = (ihd) tLObject5;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i14);
                                                                gg7.w1(i12).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                g97Var.b();
                return;
            case 3:
                nxc nxcVar = (nxc) this.f;
                long j5 = this.c;
                String str = (String) this.d;
                int i10 = this.b;
                yua yuaVar = (yua) this.h;
                ((Runnable) this.e).run();
                if (j5 != 0) {
                    a0 = rf6.a0(null, null, 2131749521, str, nth.r(i10, j5));
                } else {
                    a0 = rf6.a0(null, null, 2131749522, str);
                }
                mz7.x(nxcVar, a0, yuaVar);
                return;
            case 4:
                nxc nxcVar2 = (nxc) this.f;
                String str2 = (String) this.h;
                int i11 = this.b;
                long j6 = this.c;
                ((rua) this.e).run();
                if (((Boolean) this.d).booleanValue()) {
                    i2 = 2131749379;
                } else {
                    i2 = 2131749380;
                }
                mz7.x(nxcVar2, rf6.a0(null, null, i2, str2), null);
                String str3 = nxcVar2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    pm.i3(new xv1(i11, 0, j6, str3, true), mz7.b[0]);
                    return;
                }
                return;
            case 5:
                ((ux8) this.f).c((TLObject) this.e, (wi7) this.d, this.c, this.b, (ArrayList) this.h);
                return;
            case 6:
                ((uv9) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                return;
            default:
                z77 z77Var = (z77) this.e;
                fac facVar = (fac) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i12 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = k9f.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(k9f.v(z77Var)));
                }
                facVar.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                facVar.voiceTranscriptionWords = iArr;
                facVar.voiceTranscriptionLocal = true;
                facVar.voiceTranscriptionFinal = true;
                facVar.voiceTranscriptionOpen = true;
                facVar.voiceTranscriptionId = 0L;
                k9f.u(z77Var);
                wi7 c0 = wi7.c0(i12);
                c0.a.b(new t00(c0, z77Var.j1(), j7, facVar, str4, (byte) 8));
                ws7 f = ws7.f(i12);
                Boolean bool = Boolean.TRUE;
                f.k(118, z77Var, null, null, bool, bool);
                int[] iArr2 = facVar.voiceTranscriptionWords;
                fac facVar2 = z77Var.k;
                if (!TextUtils.isEmpty(str4) && facVar2 != null && !facVar2.transcribed && TextUtils.isEmpty(facVar2.message) && !z77Var.r1 && z77.f5(z77Var.k)) {
                    int i13 = z77Var.K1;
                    gg7 w1 = gg7.w1(i13);
                    bnc bncVar = facVar2.peer_id;
                    if (bncVar != null) {
                        long j8 = bncVar.channel_id;
                        if (j8 != 0) {
                            iqbVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (z77Var.u(iqbVar)) {
                        y8e y8eVar = new y8e();
                        y8eVar.peer = w1.n1(z77.E0(z77Var.k));
                        y8eVar.id = z77Var.j1();
                        y8eVar.message = str4;
                        y8eVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            y8eVar.transcription_timestamps = new ArrayList<>();
                            for (int i14 = 0; i14 + 3 < iArr2.length; i14 += 4) {
                                ?? tLObject4 = new TLObject();
                                tLObject4.offset = iArr2[i14];
                                tLObject4.time_ms = iArr2[i14 + 2];
                                y8eVar.transcription_timestamps.add(tLObject4);
                            }
                        }
                        if (n21.a) {
                            qe4.b("saving local transcription of msg_id=" + y8eVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i13).sendRequest(y8eVar, new boa(w1, y8eVar, (byte) 22));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yi(g97 g97Var, jxb jxbVar, TLObject tLObject, long j, int i, iqb iqbVar) {
        this.a = (byte) 2;
        this.f = g97Var;
        this.h = jxbVar;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = iqbVar;
    }

    public yi(ux8 ux8Var, TLObject tLObject, wi7 wi7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = ux8Var;
        this.e = tLObject;
        this.d = wi7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public yi(uv9 uv9Var, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = uv9Var;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public yi(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public yi(Runnable runnable, nxc nxcVar, long j, String str, int i, yua yuaVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = nxcVar;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = yuaVar;
    }

    public yi(TLObject tLObject, int i, k61 k61Var, sy0 sy0Var, long j, jxb jxbVar) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = k61Var;
        this.d = sy0Var;
        this.c = j;
        this.h = jxbVar;
    }
}
