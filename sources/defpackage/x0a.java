package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
public final class x0a implements y0a, vd, my6, QuickAckDelegate, vmc, ql7, sf9, ew2, md7, tf9, pq8, d49, uf9, tqb {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        s3c s3cVar = (s3c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = s3cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        s3cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(s3cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        oob oobVar = (oob) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        k73 k73Var = (k73) obj;
        nob nobVar = new nob(k73Var.b, yhf.l3(k73Var.a, k73Var.c));
        oobVar.c.add(nobVar);
        long j = k73Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = oobVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        oobVar.g(nobVar);
    }

    @Override
    public final Object apply(Object obj) {
        mv8[] values;
        a1a a1aVar = (a1a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = a1aVar.d;
        ArrayList d = a1aVar.d(sQLiteDatabase, cc0Var, bb0Var.b);
        for (mv8 mv8Var : mv8.values()) {
            if (mv8Var != cc0Var.c) {
                int size = bb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(a1aVar.d(sQLiteDatabase, cc0Var.b(mv8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((pb0) d.get(i)).a);
            if (i < d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new z0a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            pb0 pb0Var = (pb0) listIterator.next();
            long j2 = pb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                za0 c = pb0Var.c.c();
                for (z0a z0aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(z0aVar.a, z0aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(cy7 cy7Var) {
        fac facVar = ((cac) this.b).a;
        facVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        facVar.b0();
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        rbc rbcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                ayb aybVar = (ayb) g0Var.e.get(i);
                if (aybVar.a < 100 || aybVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = hi6.M0(2131747439, "OpenInEditor");
                String M02 = hi6.M0(2131745060, "ShareTheme");
                TLRPC.TL_theme tL_theme = aybVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = hi6.M0(2131743701, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, hi6.M0(2131751445, "DeleteTheme")};
                du5 du5Var = new du5(f0Var, aybVar, g0Var, (byte) 1);
                de deVar = alertDialog$Builder.a;
                deVar.Q = charSequenceArr;
                deVar.R = new int[]{2131232126, 2131232373, 2131232213, 2131232118};
                deVar.N = du5Var;
                themeActivity.showDialog(deVar);
                deVar.m(deVar.L0.size() - 1, cyb.v0(null, cyb.k7, false), cyb.v0(null, cyb.j7, false));
                return true;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((oac) ((sac) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (rbcVar = kt1Var.a.g2) == null || !rbcVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                sjb sjbVar = (sjb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = sjbVar.M;
                to6 to6Var = sjbVar.b;
                mjb mjbVar = sjbVar.y;
                HashMap hashMap = sjbVar.d;
                ArrayList arrayList3 = sjbVar.c;
                yjb yjbVar = sjbVar.a0;
                my0 my0Var = yjbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    ijb ijbVar = (ijb) arrayList2.get(i);
                    int i6 = ijbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (ijbVar.n && yjbVar.v1) {
                            new ejb(context, yjbVar.a, yjbVar.A1, yjbVar.i1, new kjb(sjbVar, (byte) 0), yjbVar.H0).show();
                            return;
                        }
                        byte b2 = ijbVar.i;
                        if (b2 == 1) {
                            if (yjbVar.D1 == 1 || yjbVar.C0().isEmpty()) {
                                yjbVar.C1 = 1;
                                yjbVar.h1.E(1);
                            }
                            yjbVar.D1 = 1;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (yjbVar.D1 == 3 || (yjbVar.n1.isEmpty() && yjbVar.o1.isEmpty())) {
                                yjbVar.C1 = 3;
                                yjbVar.h1.E(1);
                            }
                            yjbVar.D1 = 3;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (yjbVar.D1 == 2) {
                                yjbVar.C1 = 2;
                                yjbVar.h1.E(1);
                            }
                            yjbVar.D1 = 2;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (yjbVar.D1 == 4) {
                                yjbVar.C1 = 4;
                                yjbVar.h1.E(1);
                            }
                            yjbVar.D1 = 4;
                            sjbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                yjbVar.D1 = ijbVar.i;
                                mjbVar.d.a();
                            } else {
                                TLRPC.Chat chat = ijbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = yjb.T1;
                                    if (yjbVar.E0(chat) > 200) {
                                        try {
                                            sjbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yjbVar.H0, sjbVar.getContext());
                                        String M0 = hi6.M0(2131749115, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = hi6.M0(2131749114, null);
                                        o40.v(null, 2131747473, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                to6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        sjbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = lj7.s1(yjbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = lj7.s1(yjbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            sjbVar.e(j, N0.participants);
                                        } else {
                                            de deVar2 = sjbVar.H;
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                                sjbVar.H = null;
                                            }
                                            sjbVar.I = j;
                                            de deVar3 = new de(3, yjbVar.H0, sjbVar.getContext());
                                            sjbVar.H = deVar3;
                                            deVar3.r(50L);
                                            zl7 a0 = zl7.a0(yjbVar.a);
                                            a0.a.b(new ba9(sjbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(sjbVar.J)) {
                                            mjbVar.setText("");
                                            sjbVar.J = null;
                                            sjbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = ijbVar.g;
                                    if (user != null) {
                                        if (sjbVar.a == 0) {
                                            yjbVar.D1 = 0;
                                        }
                                        long j2 = user.id;
                                        HashSet hashSet = new HashSet(arrayList3);
                                        if (arrayList3.contains(Long.valueOf(j2))) {
                                            Iterator it = hashMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                    it.remove();
                                                    hashSet.addAll((Collection) entry.getValue());
                                                }
                                            }
                                            hashSet.remove(Long.valueOf(j2));
                                            to6Var.k(j2, Boolean.FALSE);
                                        } else {
                                            Iterator it2 = hashMap.entrySet().iterator();
                                            while (it2.hasNext()) {
                                                Map.Entry entry2 = (Map.Entry) it2.next();
                                                if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                    it2.remove();
                                                    hashSet.addAll((Collection) entry2.getValue());
                                                }
                                            }
                                            hashSet.add(Long.valueOf(j2));
                                            if (!TextUtils.isEmpty(sjbVar.J)) {
                                                mjbVar.setText("");
                                                sjbVar.J = null;
                                                sjbVar.h(false);
                                            }
                                            to6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        sjbVar.j(true);
                                    }
                                }
                            }
                            sjbVar.g(true);
                            sjbVar.f(true);
                            mjbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof wub) {
                            wub wubVar = (wub) view;
                            wubVar.setChecked(!wubVar.d());
                            ijbVar.k = wubVar.d();
                            byte b3 = ijbVar.c;
                            if (b3 == 0) {
                                boolean d = wubVar.d();
                                yjbVar.s1 = d;
                                if (yjbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                yxb yxbVar = yjbVar.H0;
                                if (d) {
                                    m41 m41Var = new m41(my0Var, yxbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744226;
                                    } else {
                                        i5 = 2131744227;
                                    }
                                    e41 G = m41Var.G(2131624057, 4, hi6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                m41 m41Var2 = new m41(my0Var, yxbVar);
                                if (i7 != 0) {
                                    i4 = 2131744240;
                                } else {
                                    i4 = 2131744241;
                                }
                                e41 G2 = m41Var2.G(2131624116, 4, hi6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = wubVar.d();
                                yjbVar.t1 = d2;
                                boolean z = yjbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                yxb yxbVar2 = yjbVar.H0;
                                if (d2) {
                                    m41 m41Var3 = new m41(my0Var, yxbVar2);
                                    if (z) {
                                        i3 = 2131744264;
                                    } else {
                                        i3 = 2131744228;
                                    }
                                    e41 G3 = m41Var3.G(2131624104, 4, hi6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    m41 m41Var4 = new m41(my0Var, yxbVar2);
                                    if (z) {
                                        i2 = 2131744265;
                                    } else {
                                        i2 = 2131744242;
                                    }
                                    e41 G4 = m41Var4.G(2131624021, 4, hi6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                sjbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                yjbVar.r1 = wubVar.d();
                                sjbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = ijbVar.q;
                        if (b4 == 0) {
                            dkb dkbVar = yjbVar.S1;
                            if (dkbVar != null) {
                                dkbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = yjbVar.i1;
                            if (inputPeer != null) {
                                e = si3.m(inputPeer);
                            } else {
                                e = dlc.h(yjbVar.a).e();
                            }
                            int i9 = yjb.T1;
                            s06 I = s06.I(sjbVar, yjbVar.H0, view);
                            I.b(2131232056, hi6.M0(2131744345, null), new g0b(sjbVar, e, (byte) 5), false);
                            I.k();
                            s06.e(I, lj7.s1(yjbVar.a).O1().A(e, true), yjbVar.q1, false, null, new to9(sjbVar, I, (byte) 17));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = sjbVar.getContext();
                            int i10 = yjb.T1;
                            de deVar4 = new de(3, yjbVar.H0, context2);
                            deVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = yjbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(yjbVar.a).sendRequest(getgroupcallstreamrtmpurl, new hw8(sjbVar, deVar4, getgroupcallstreamrtmpurl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            yjbVar.w1 = false;
                            sjbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                return;
            default:
                vmc vmcVar = (vmc) obj;
                gic G5 = ((wjc) obj2).h3.G(i);
                if (G5 != null) {
                    vmcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((ly6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = qy3.c(((ly6) arrayList.get(i)).a);
                    if (qy3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pra praVar = ((qsa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((zz8) praVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (tpa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        kb0 kb0Var = (kb0) this.b;
        switch (b) {
            case 23:
                Iterable iterable = (Iterable) obj;
                a1a a1aVar = (a1a) kb0Var.c;
                a1aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    a1aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(a1a.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((a1a) kb0Var.i).e(((Integer) entry.getValue()).intValue(), vk6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                qsa qsaVar = (qsa) obj2;
                e eVar = qsaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((nv7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(qsaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                z9c z9cVar = ((l9c) obj2).b;
                z9cVar.getNotificationCenter().n(z9cVar, 4);
                z9cVar.getNotificationCenter().k(4, new Object[0]);
                z9cVar.finishFragment();
                z9cVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        boolean z2;
        fr5 fr5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                vl3 vl3Var = (vl3) obj2;
                vl3Var.getClass();
                deVar.dismiss();
                vl3Var.M0.getDownloadController().j((ArrayList) obj);
                vl3Var.R(false);
                return;
            case 4:
                aba abaVar = (aba) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    abaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ed8 ed8Var = new ed8(abaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = ed8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 8:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = py6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_stickers_deleteStickerSet, new eh2((byte) 9));
                return;
            case 11:
                ((ThemeActivity) obj2).z0((gsb) obj);
                return;
            case 15:
                f0 f0Var = (f0) obj2;
                byb bybVar = (byb) obj;
                f0Var.getClass();
                lj7 s1 = lj7.s1(bybVar.F);
                if (bybVar == cyb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(bybVar, null, z, true);
                HashMap hashMap = cyb.H;
                if (bybVar.b == null) {
                    z2 = false;
                } else {
                    if (cyb.I == bybVar) {
                        cyb.q(cyb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (bybVar == cyb.J) {
                        cyb.J = (byb) hashMap.get("Dark Blue");
                    }
                    bybVar.s();
                    cyb.G.remove(bybVar);
                    hashMap.remove(bybVar.a);
                    xxb xxbVar = bybVar.j0;
                    if (xxbVar != null) {
                        xxbVar.a();
                    }
                    cyb.F.remove(bybVar);
                    new File(bybVar.b).delete();
                    cyb.w1(true, false);
                }
                if (z2) {
                    fr5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) fr5Var).V(true, true);
                }
                rv7.e().k(271, new Object[0]);
                return;
            case 20:
                ((thc) obj2).t0((byte[]) obj);
                return;
            case 25:
                wuc wucVar = (wuc) obj2;
                ((boolean[]) obj)[0] = true;
                wucVar.p0 = 17;
                Intent intent = new Intent(wucVar.b, VoIPService.class);
                intent.putExtra("user_id", wucVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", wucVar.a);
                try {
                    wucVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
            case 26:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 27:
                deVar.dismiss();
                r3d r3dVar = new r3d();
                r3dVar.r = !((Boolean) obj).booleanValue();
                ((x3d) obj2).presentFragment(r3dVar);
                return;
            case 28:
                ((xxc) obj2).run();
                ((vy0) obj).dismiss();
                return;
            default:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                u3d u3dVar = new u3d((x3d) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new pb1((Object) cVar, (Object) new l85(cVar, u3dVar, (byte) 0), true, false, (byte) 3));
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new uea((qga) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h(float f) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        wmc wmcVar = (wmc) this.c;
        gic G = ((wjc) this.b).h3.G(i);
        if (G == null) {
            return false;
        }
        return wmcVar.i(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
