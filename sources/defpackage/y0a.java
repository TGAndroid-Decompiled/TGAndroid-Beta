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
public final class y0a implements z0a, vd, ny6, QuickAckDelegate, xmc, rl7, tf9, ew2, nd7, uf9, qq8, e49, vf9, xqb {
    public final byte a;
    public final Object b;
    public final Object c;

    public y0a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        u3c u3cVar = (u3c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = u3cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        u3cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(u3cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        rob robVar = (rob) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        k73 k73Var = (k73) obj;
        qob qobVar = new qob(k73Var.b, aif.l3(k73Var.a, k73Var.c));
        robVar.c.add(qobVar);
        long j = k73Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = robVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        robVar.g(qobVar);
    }

    @Override
    public final Object apply(Object obj) {
        nv8[] values;
        b1a b1aVar = (b1a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = b1aVar.d;
        ArrayList d = b1aVar.d(sQLiteDatabase, cc0Var, bb0Var.b);
        for (nv8 nv8Var : nv8.values()) {
            if (nv8Var != cc0Var.c) {
                int size = bb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(b1aVar.d(sQLiteDatabase, cc0Var.b(nv8Var), size));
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
                set.add(new a1a(query.getString(1), query.getString(2)));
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
                for (a1a a1aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(a1aVar.a, a1aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(dy7 dy7Var) {
        hac hacVar = ((eac) this.b).a;
        hacVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        hacVar.b0();
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        tbc tbcVar;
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
                cyb cybVar = (cyb) g0Var.e.get(i);
                if (cybVar.a < 100 || cybVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ii6.M0(2131747439, "OpenInEditor");
                String M02 = ii6.M0(2131745060, "ShareTheme");
                TLRPC.TL_theme tL_theme = cybVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ii6.M0(2131743701, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ii6.M0(2131751445, "DeleteTheme")};
                eu5 eu5Var = new eu5(f0Var, cybVar, g0Var, (byte) 1);
                de deVar = alertDialog$Builder.a;
                deVar.Q = charSequenceArr;
                deVar.R = new int[]{2131232126, 2131232373, 2131232213, 2131232118};
                deVar.N = eu5Var;
                themeActivity.showDialog(deVar);
                deVar.m(deVar.L0.size() - 1, eyb.v0(null, eyb.k7, false), eyb.v0(null, eyb.j7, false));
                return true;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((qac) ((uac) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (tbcVar = kt1Var.a.g2) == null || !tbcVar.l(tL_forumTopic, view, true)) {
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
                vjb vjbVar = (vjb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = vjbVar.M;
                uo6 uo6Var = vjbVar.b;
                pjb pjbVar = vjbVar.y;
                HashMap hashMap = vjbVar.d;
                ArrayList arrayList3 = vjbVar.c;
                bkb bkbVar = vjbVar.a0;
                my0 my0Var = bkbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    ljb ljbVar = (ljb) arrayList2.get(i);
                    int i6 = ljbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (ljbVar.n && bkbVar.v1) {
                            new hjb(context, bkbVar.a, bkbVar.A1, bkbVar.i1, new njb(vjbVar, (byte) 0), bkbVar.H0).show();
                            return;
                        }
                        byte b2 = ljbVar.i;
                        if (b2 == 1) {
                            if (bkbVar.D1 == 1 || bkbVar.C0().isEmpty()) {
                                bkbVar.C1 = 1;
                                bkbVar.h1.E(1);
                            }
                            bkbVar.D1 = 1;
                            vjbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (bkbVar.D1 == 3 || (bkbVar.n1.isEmpty() && bkbVar.o1.isEmpty())) {
                                bkbVar.C1 = 3;
                                bkbVar.h1.E(1);
                            }
                            bkbVar.D1 = 3;
                            vjbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (bkbVar.D1 == 2) {
                                bkbVar.C1 = 2;
                                bkbVar.h1.E(1);
                            }
                            bkbVar.D1 = 2;
                            vjbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (bkbVar.D1 == 4) {
                                bkbVar.C1 = 4;
                                bkbVar.h1.E(1);
                            }
                            bkbVar.D1 = 4;
                            vjbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                bkbVar.D1 = ljbVar.i;
                                pjbVar.d.a();
                            } else {
                                TLRPC.Chat chat = ljbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = bkb.T1;
                                    if (bkbVar.E0(chat) > 200) {
                                        try {
                                            vjbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bkbVar.H0, vjbVar.getContext());
                                        String M0 = ii6.M0(2131749115, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = ii6.M0(2131749114, null);
                                        o40.v(null, 2131747473, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                uo6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        vjbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = mj7.s1(bkbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = mj7.s1(bkbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            vjbVar.e(j, N0.participants);
                                        } else {
                                            de deVar2 = vjbVar.H;
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                                vjbVar.H = null;
                                            }
                                            vjbVar.I = j;
                                            de deVar3 = new de(3, bkbVar.H0, vjbVar.getContext());
                                            vjbVar.H = deVar3;
                                            deVar3.r(50L);
                                            am7 a0 = am7.a0(bkbVar.a);
                                            a0.a.b(new ca9(vjbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(vjbVar.J)) {
                                            pjbVar.setText("");
                                            vjbVar.J = null;
                                            vjbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = ljbVar.g;
                                    if (user != null) {
                                        if (vjbVar.a == 0) {
                                            bkbVar.D1 = 0;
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
                                            uo6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(vjbVar.J)) {
                                                pjbVar.setText("");
                                                vjbVar.J = null;
                                                vjbVar.h(false);
                                            }
                                            uo6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        vjbVar.j(true);
                                    }
                                }
                            }
                            vjbVar.g(true);
                            vjbVar.f(true);
                            pjbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof yub) {
                            yub yubVar = (yub) view;
                            yubVar.setChecked(!yubVar.d());
                            ljbVar.k = yubVar.d();
                            byte b3 = ljbVar.c;
                            if (b3 == 0) {
                                boolean d = yubVar.d();
                                bkbVar.s1 = d;
                                if (bkbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                ayb aybVar = bkbVar.H0;
                                if (d) {
                                    m41 m41Var = new m41(my0Var, aybVar);
                                    if (i7 != 0) {
                                        i5 = 2131744226;
                                    } else {
                                        i5 = 2131744227;
                                    }
                                    e41 G = m41Var.G(2131624057, 4, ii6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                m41 m41Var2 = new m41(my0Var, aybVar);
                                if (i7 != 0) {
                                    i4 = 2131744240;
                                } else {
                                    i4 = 2131744241;
                                }
                                e41 G2 = m41Var2.G(2131624116, 4, ii6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = yubVar.d();
                                bkbVar.t1 = d2;
                                boolean z = bkbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                ayb aybVar2 = bkbVar.H0;
                                if (d2) {
                                    m41 m41Var3 = new m41(my0Var, aybVar2);
                                    if (z) {
                                        i3 = 2131744264;
                                    } else {
                                        i3 = 2131744228;
                                    }
                                    e41 G3 = m41Var3.G(2131624104, 4, ii6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    m41 m41Var4 = new m41(my0Var, aybVar2);
                                    if (z) {
                                        i2 = 2131744265;
                                    } else {
                                        i2 = 2131744242;
                                    }
                                    e41 G4 = m41Var4.G(2131624021, 4, ii6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                vjbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                bkbVar.r1 = yubVar.d();
                                vjbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = ljbVar.q;
                        if (b4 == 0) {
                            gkb gkbVar = bkbVar.S1;
                            if (gkbVar != null) {
                                gkbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = bkbVar.i1;
                            if (inputPeer != null) {
                                e = si3.m(inputPeer);
                            } else {
                                e = glc.h(bkbVar.a).e();
                            }
                            int i9 = bkb.T1;
                            t06 I = t06.I(vjbVar, bkbVar.H0, view);
                            I.b(2131232056, ii6.M0(2131744345, null), new h0b(vjbVar, e, (byte) 5), false);
                            I.k();
                            t06.e(I, mj7.s1(bkbVar.a).O1().A(e, true), bkbVar.q1, false, null, new uo9(vjbVar, I, (byte) 17));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = vjbVar.getContext();
                            int i10 = bkb.T1;
                            de deVar4 = new de(3, bkbVar.H0, context2);
                            deVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = bkbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(bkbVar.a).sendRequest(getgroupcallstreamrtmpurl, new iw8(vjbVar, deVar4, getgroupcallstreamrtmpurl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            bkbVar.w1 = false;
                            vjbVar.h(true);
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
                xmc xmcVar = (xmc) obj;
                iic G5 = ((yjc) obj2).h3.G(i);
                if (G5 != null) {
                    xmcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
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
                if (!((my6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = ry3.c(((my6) arrayList.get(i)).a);
                    if (ry3.g(c) != null) {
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
        qra qraVar = ((rsa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((a09) qraVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (upa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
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
                b1a b1aVar = (b1a) kb0Var.c;
                b1aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    b1aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(b1a.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((b1a) kb0Var.i).e(((Integer) entry.getValue()).intValue(), wk6.INVALID_PAYLOD, (String) entry.getKey());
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
                rsa rsaVar = (rsa) obj2;
                e eVar = rsaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ov7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(rsaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                bac bacVar = ((n9c) obj2).b;
                bacVar.getNotificationCenter().n(bacVar, 4);
                bacVar.getNotificationCenter().k(4, new Object[0]);
                bacVar.finishFragment();
                bacVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        boolean z2;
        gr5 gr5Var;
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
                bba bbaVar = (bba) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    bbaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    fd8 fd8Var = new fd8(bbaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = fd8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 8:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = qy6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(glc.t0).sendRequest(tL_stickers_deleteStickerSet, new eh2((byte) 9));
                return;
            case 11:
                ((ThemeActivity) obj2).z0((apb) obj);
                return;
            case 15:
                f0 f0Var = (f0) obj2;
                dyb dybVar = (dyb) obj;
                f0Var.getClass();
                mj7 s1 = mj7.s1(dybVar.F);
                if (dybVar == eyb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(dybVar, null, z, true);
                HashMap hashMap = eyb.H;
                if (dybVar.b == null) {
                    z2 = false;
                } else {
                    if (eyb.I == dybVar) {
                        eyb.q(eyb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (dybVar == eyb.J) {
                        eyb.J = (dyb) hashMap.get("Dark Blue");
                    }
                    dybVar.s();
                    eyb.G.remove(dybVar);
                    hashMap.remove(dybVar.a);
                    zxb zxbVar = dybVar.j0;
                    if (zxbVar != null) {
                        zxbVar.a();
                    }
                    eyb.F.remove(dybVar);
                    new File(dybVar.b).delete();
                    eyb.w1(true, false);
                }
                if (z2) {
                    gr5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) gr5Var).V(true, true);
                }
                sv7.e().k(271, new Object[0]);
                return;
            case 20:
                ((vhc) obj2).t0((byte[]) obj);
                return;
            case 25:
                yuc yucVar = (yuc) obj2;
                ((boolean[]) obj)[0] = true;
                yucVar.p0 = 17;
                Intent intent = new Intent(yucVar.b, VoIPService.class);
                intent.putExtra("user_id", yucVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", yucVar.a);
                try {
                    yucVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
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
                t3d t3dVar = new t3d();
                t3dVar.r = !((Boolean) obj).booleanValue();
                ((z3d) obj2).presentFragment(t3dVar);
                return;
            case 28:
                ((iwc) obj2).run();
                ((vy0) obj).dismiss();
                return;
            default:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                w3d w3dVar = new w3d((z3d) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new pb1((Object) cVar, (Object) new m85(cVar, w3dVar, (byte) 0), true, false, (byte) 3));
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new vea((rga) this.b, message, message.id, (byte) 1));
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
    public final boolean mo5g(float f, float f2, int i, View view) {
        ymc ymcVar = (ymc) this.c;
        iic G = ((yjc) this.b).h3.G(i);
        if (G == null) {
            return false;
        }
        return ymcVar.i(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
