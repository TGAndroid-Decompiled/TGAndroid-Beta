package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class zb7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zb7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        pp3 pp3Var = (pp3) this.d;
        ze4 ze4Var = (ze4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        rt7 f = rt7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(pp3Var, iArr[i]);
        }
        ze4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        kf kfVar = (kf) this.f;
        String str = ((ed4) this.c).a;
        gf gfVar = new gf(kfVar, (byte) 25);
        int k = gd4.k(str, this.b, (TLMethod) this.e, gfVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            gd4.e.postRunnable(new dd4(kfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        q15 q15Var = (q15) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = q15Var.S1;
        w05 w05Var = new w05(q15Var, (fkc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = q15Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = q15Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new b15(q15Var, context, this.b, starGift, j, w05Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        qd qdVar = (qd) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle l = zt2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = kh7.s1(i).n4.Q3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                l.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = kh7.s1(i).n4.P3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                l.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            l.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    PhotoViewer.r0().B(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                bjb.w();
                nd5 nd5Var = nd5.o5;
                if (nd5Var != null) {
                    nd5Var.dismiss();
                }
                wx9 wx9Var = wx9.Q0;
                if (wx9Var != null) {
                    wx9Var.dismiss();
                }
                if (pl.Q1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                rl3 rl3Var = new rl3(l);
                rl3Var.E2 = launchActivity;
                if (!pl.Q1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof qn6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof qn6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(rl3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.X;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.X = arrayList;
                }
                arrayList.add(0, launchActivity.Y);
                launchActivity.Y = null;
                launchActivity.j0(true);
            }
            try {
                qdVar.dismiss();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        oh5 oh5Var = (oh5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                oh5Var.run();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    kh7.s1(i).k4(updates.users, false);
                    kh7.s1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || kh7.s1(i).C(bundle, (e) a10.g(1, arrayList), null, null)) {
                        bw1 bw1Var = new bw1(bundle);
                        rt7.f(i).k(rt7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(bw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ag6.M0(2131689472, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                qdVar.U = ag6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                qdVar.U = ag6.M0(2131748822, null);
            } else {
                qdVar.U = ag6.M0(2131748821, null);
            }
            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void g() {
        c41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        oh5 oh5Var = (oh5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) a10.g(1, ((LaunchActivity) this.c).e0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                kh7.s1(i).d4(arrayList2, false);
                kh7.s1(i).k4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = c41.b0(eVar);
                } else {
                    ?? mz0Var = new mz0(eVar, false);
                    mz0Var.P1 = -1;
                    mz0Var.T1 = "";
                    mz0Var.U1 = new ArrayList();
                    mz0Var.W1 = "";
                    mz0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    mz0Var.Z1 = arrayList3;
                    mz0Var.q2 = -1;
                    mz0Var.t2 = -5;
                    mz0Var.O1 = str;
                    mz0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        mz0Var.T1 = tL_textWithEntities.text;
                        mz0Var.U1 = tL_textWithEntities.entities;
                        mz0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        mz0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        mz0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        mz0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        mz0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                qg7 qg7Var = (qg7) arrayList4.get(i2);
                                if (qg7Var.a == mz0Var.P1) {
                                    mz0Var.T1 = qg7Var.b;
                                    mz0Var.U1 = qg7Var.c;
                                    mz0Var.V1 = qg7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    mz0Var.V0();
                    eVar.showDialog(mz0Var);
                    oh5Var.run();
                    return;
                }
            } else {
                b0 = c41.b0(eVar);
            }
            oh5Var.run();
            return;
        } catch (Exception e) {
            ef4.g(e, true);
            return;
        }
        wub.y(null, 2131747887, b0, null);
    }

    private final void h() {
        ((na6) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        ml6 ml6Var = (ml6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        ef4.b("LoginBilling querying \"" + str + "\" product");
        bj0.h().o(arrayList, new mg(ml6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((n47) this.c).b.i.O(((Integer) pair.first).intValue(), (d47) pair.second, (ue6) this.e, (rx6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((kt7) this.e);
        ((rt7) this.c).n((jt7) this.f, this.b);
    }

    private final void m() {
        c2a c2aVar = (c2a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == c2aVar.F) {
            c2aVar.d = arrayList;
            c2aVar.e = arrayList2;
            c2aVar.I = arrayList3;
            c2aVar.f.f(arrayList, null);
            c2aVar.E = false;
            c2aVar.f();
            c2aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        fkc fkcVar = (fkc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                fkcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = nic.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            rt7.f(i).k(rt7.r5, f);
            kh7.s1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            fkcVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        qua quaVar = (qua) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        e97 e97Var = (e97) this.e;
        ld2 ld2Var = (ld2) this.f;
        int[] iArr = quaVar.e;
        RLottieNative[] rLottieNativeArr = quaVar.g1;
        if (quaVar.X0) {
            pl.e3(new oua(quaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i3 >= length) {
                break;
            }
            if (rLottieNativeArr[i3] == null) {
                if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 1) {
                    i2 = 8;
                } else if (i3 == 2) {
                    i2 = 14;
                } else if (i3 == 3) {
                    i2 = 20;
                } else {
                    i2 = 2;
                }
                if (i2 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                    ze4.H(nic.t0);
                    String x2 = pl.x2(ze4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(x2)) {
                        pl.e3(new pua(document, i, e97Var, ld2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(x2, iArr, null, null);
                        quaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            pl.e3(new oua(quaVar, (byte) 3));
        } else {
            pl.e3(new a69(quaVar, i, ld2Var, (byte) 12));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((b61) this.c).setLoading(false);
        ly0 ly0Var = ((ly0[]) this.d)[0];
        if (ly0Var != null) {
            ly0Var.dismiss();
        }
        o4b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            c41.b0(S).V(Collections.singletonList(tLObject), ag6.M0(2131744577, null), pl.U2(ag6.a0(null, null, 2131744576, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.run():void");
    }

    public zb7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public zb7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public zb7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public zb7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
