package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_getAllStories;
import org.telegram.ui.ProfileActivity;
public final class w57 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public w57(kl9 kl9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = kl9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        cqc cqcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                g47 g47Var = (g47) obj;
                i57 i57Var = ((z57) ((b64) obj3).d).j;
                i57Var.t();
                br8 br8Var = i57Var.t;
                f8f.b(br8Var, (h47) obj2);
                int h = br8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (br8Var.m0(2)) {
                            br8Var.a();
                        }
                    } else if (h == 4 && br8Var.m0(4)) {
                        br8Var.E();
                    }
                }
                if (z2 && br8Var.m0(1)) {
                    br8Var.j();
                }
                lq8 lq8Var = new lq8();
                lq8Var.a.e(31, 2);
                lq8Var.a(1, z2);
                lq8Var.b();
                i57Var.n(g47Var);
                return;
            case 1:
                vw5 vw5Var = (vw5) obj;
                ((v78) obj3).l((rb8) obj2, z3, z2);
                if (vw5Var != null) {
                    vw5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj3).S2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                v78 v78Var = ((kl9) obj3).E.c;
                jya jyaVar = v78Var.g;
                fn4 h2 = v78Var.h(new RectF(0.0f, 0.0f, jyaVar.a, jyaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final jca jcaVar = (jca) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = uz6.e0(jcaVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = sy3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                cqc cqcVar2 = new cqc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final jca jcaVar2 = jca.this;
                        final String str2 = str;
                        final boolean z6 = z4;
                        final ArrayList arrayList5 = arrayList;
                        final HashMap hashMap3 = hashMap;
                        final ArrayList arrayList6 = arrayList2;
                        final LinkedHashSet linkedHashSet3 = linkedHashSet;
                        final LinkedHashSet linkedHashSet4 = linkedHashSet2;
                        final ArrayList arrayList7 = arrayList4;
                        final ArrayList arrayList8 = arrayList3;
                        final boolean z7 = z5;
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                jca jcaVar3 = jca.this;
                                maa maaVar = jcaVar3.K1;
                                if (maaVar != null) {
                                    bm.r(maaVar);
                                    jcaVar3.K1 = null;
                                }
                                String str3 = jcaVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                jcaVar3.A1 = true;
                                jcaVar3.y(true, z6);
                                aba abaVar = jcaVar3.g0;
                                if (abaVar != null) {
                                    abaVar.d(true);
                                }
                                ArrayList arrayList9 = jcaVar3.C1;
                                if (arrayList9 == null) {
                                    jcaVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = jcaVar3.F1;
                                if (arrayList10 == null) {
                                    jcaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = jcaVar3.E1;
                                if (arrayList11 == null) {
                                    jcaVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = jcaVar3.D1;
                                if (arrayList12 == null) {
                                    jcaVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                jcaVar3.j0.B0(0);
                                int i2 = jcaVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        jcaVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            jcaVar3.C1.add(vf9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        jcaVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = jcaVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    jcaVar3.C1.add(vf9.b((String) it2.next()));
                                }
                                jcaVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    jcaVar3.E1.addAll((ArrayList) obj6);
                                }
                                jcaVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = jcaVar.a0;
                if (i == 13) {
                    Utilities.u(0, new cqc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    jca jcaVar2 = jcaVar;
                                    uz6.e0(jcaVar2.W).Y(jca.c2, str, false, new n2a(linkedHashSet2, (Runnable) obj4, (byte) 3), false, false, false, false, 0);
                                    return;
                                default:
                                    jca jcaVar3 = jcaVar;
                                    String str2 = str;
                                    uz6 e0 = uz6.e0(jcaVar3.W);
                                    taa taaVar = new taa(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        taaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new hd5(str2, e0.u0(5), e0.t0[1], taaVar));
                                    return;
                            }
                        }
                    }, cqcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        cqcVar = new cqc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = pk7.u1(jcaVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(vf9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        jca jcaVar2 = jcaVar;
                                        uz6.e0(jcaVar2.W).Y(jca.c2, str, false, new mu(jcaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        cqcVar = new cqc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = pk7.u1(jcaVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(vf9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        jca jcaVar2 = jcaVar;
                                        uz6.e0(jcaVar2.W).Y(jca.c2, str, false, new mu(jcaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, cqcVar, cqcVar2);
                    return;
                } else {
                    Utilities.u(0, new o62(d, str, linkedHashSet, (byte) 4), new cqc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    jca jcaVar2 = jcaVar;
                                    uz6.e0(jcaVar2.W).Y(jca.c2, str, false, new n2a(linkedHashSet, (Runnable) obj4, (byte) 3), false, false, false, false, 0);
                                    return;
                                default:
                                    jca jcaVar3 = jcaVar;
                                    String str2 = str;
                                    uz6 e0 = uz6.e0(jcaVar3.W);
                                    taa taaVar = new taa(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        taaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new hd5(str2, e0.u0(5), e0.t0[1], taaVar));
                                    return;
                            }
                        }
                    }, new pv0(jcaVar, strArr, str, linkedHashSet, (byte) 20), new pz8(jcaVar, d, linkedHashSet, str, hashMap, arrayList), new pv0((Object) jcaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new dv7(jcaVar, str, arrayList4, false, (byte) 7), cqcVar2);
                    return;
                }
            case 5:
                yhb yhbVar = (yhb) obj3;
                TLMethod_stories_getAllStories tLMethod_stories_getAllStories = (TLMethod_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = yhbVar.a;
                SharedPreferences sharedPreferences = yhbVar.l;
                if (z3) {
                    yhbVar.r = false;
                } else {
                    yhbVar.q = false;
                }
                zf4.b("StoriesController loaded stories from server state=" + tLMethod_stories_getAllStories.state + " more=" + tLMethod_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    en7.a0(i2).q1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        yhbVar.u = i3;
                        yhbVar.p = tL_stories_allStories.has_more;
                        yhbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", yhbVar.o).putBoolean("last_stories_has_more", yhbVar.p).putInt("total_stores", yhbVar.u).apply();
                    } else {
                        yhbVar.v = i3;
                        yhbVar.z = tL_stories_allStories.has_more;
                        yhbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", yhbVar.y).putBoolean("last_stories_has_more_hidden", yhbVar.z).putInt("total_stores_hidden", yhbVar.v).apply();
                    }
                    yhbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        yhbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        yhbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", yhbVar.o).apply();
                        z = yhbVar.p;
                    } else {
                        yhbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        yhbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", yhbVar.y).apply();
                        z = yhbVar.z;
                    }
                    if (z) {
                        xw7.f(i2).k(333, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                jib jibVar = (jib) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                vc vcVar = (vc) obj;
                int i4 = jibVar.a;
                en7 en7Var = jibVar.b;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = qi3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = jibVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(longValue));
                                if (Z1 == null) {
                                    Z1 = en7.a0(i4).i0(longValue);
                                }
                                if (Z1 == null || (Z1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = en7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (l21.a) {
                            zf4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        en7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    jibVar.g(qi3.n(peerStories2.peer), peerStories2);
                }
                bm.g3(vcVar);
                return;
        }
    }

    public w57(yhb yhbVar, boolean z, TLMethod_stories_getAllStories tLMethod_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = yhbVar;
        this.b = z;
        this.e = tLMethod_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public w57(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public w57(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
