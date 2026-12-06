package defpackage;

import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yt0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public yt0(vdb vdbVar, TLRPC.TL_error tL_error, boolean z, long j, mkc mkcVar, nvb nvbVar) {
        this.a = (byte) 9;
        this.d = vdbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = mkcVar;
        this.h = nvbVar;
    }

    @Override
    public final void run() {
        um umVar;
        SpannableStringBuilder U2;
        h41 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                eu0 eu0Var = (eu0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                eu0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    eu0Var.p0(z, j2, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                fw3 fw3Var = (fw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((xz1) this.d).a;
                if (fw3Var != null) {
                    int selectionEnd = fw3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.H3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                umVar = new um(document, fw3Var.getPaint().getFontMetricsInt());
                            } else {
                                umVar = new um(j3, fw3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                umVar.fromEmojiKeyboard = true;
                            }
                            umVar.cacheType = jm.f();
                            spannableString.setSpan(umVar, 0, spannableString.length(), 33);
                            fw3Var.setText(fw3Var.getText().insert(selectionEnd, spannableString));
                            fw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                td5 td5Var = (td5) this.d;
                wd[] wdVarArr = (wd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    td5Var.m1(null, j4, 3);
                    return;
                } else {
                    xj.c0(td5Var.a, tL_error2, (e) td5Var.X1.N().getFragmentStack().get(td5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                sa6 sa6Var = (sa6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = sa6Var.b;
                sa6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    qh7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    qh7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        e2d e2dVar = new e2d(X1);
                        e2dVar.s = j5;
                        e2dVar.h0 = str2;
                        e2dVar.i0 = z4;
                        e2dVar.g0 = true;
                        sa6Var.u(e2dVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    sa6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                qh7 qh7Var = (qh7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                qm6 qm6Var = (qm6) this.f;
                long j6 = this.b;
                mh7 mh7Var = (mh7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    qm6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                mh7Var.a = tL_channels_sendAsPeers;
                qh7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                dd8 dd8Var = (dd8) this.d;
                final qh7 qh7Var2 = (qh7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                qh7Var2.O1().l0(j7, z6, false);
                e27 e27Var = new e27((byte) 9, false);
                e27Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        qh7 qh7Var3 = qh7Var2;
                        switch (b2) {
                            case 0:
                                qh7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                qh7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                e27Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        qh7 qh7Var3 = qh7Var2;
                        switch (b2) {
                            case 0:
                                qh7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                qh7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    U2 = ul.U2(fg6.a0(null, null, 2131744357, nx2.m(10, str3, null)));
                } else {
                    U2 = ul.U2(fg6.a0(null, null, 2131744358, nx2.m(10, str3, null)));
                }
                z31 V = new h41(dd8Var.D0, dd8Var.b0).V(Arrays.asList(tLObject3), U2, null, e27Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                cy8 cy8Var = (cy8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = cy8Var.b;
                lf2 lf2Var = new lf2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                lf2Var.Y0 = new by8(cy8Var, (xl3) this.h);
                profileActivity.presentFragment(lf2Var);
                return;
            case 7:
                m2b m2bVar = (m2b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                f05 f05Var = (f05) this.h;
                p4b p4bVar = m2bVar.x2;
                if (f05Var != null) {
                    j = new h41(f05Var.c, m2bVar.H0);
                } else {
                    j = m2bVar.j();
                }
                wz7.e(m2bVar.getContext(), m2bVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, m2bVar.H0, new kza(m2bVar, f05Var, (byte) 1), j, new lza(m2bVar, f05Var, (byte) 1), new mza(p4bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                x4b x4bVar = (x4b) this.d;
                mkc mkcVar = (mkc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!x4bVar.e) {
                    x4b.c("NO_BALANCE");
                    mkcVar.a(null);
                    return;
                }
                x4bVar.E(starGift, j10, tL_textWithEntities2, z9, mkcVar);
                return;
            case 9:
                vdb vdbVar = (vdb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                mkc mkcVar2 = (mkc) this.f;
                nvb nvbVar = (nvb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            qh7 s1 = qh7.s1(vdbVar.a);
                            s1.G0().a(j11, new jcc(vdbVar, mkcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        mkcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, Q.getContext());
                            alertDialog$Builder.a.S = fg6.M0(2131748570, null);
                            alertDialog$Builder.a.U = fg6.M0(2131748571, null);
                            f10.u(null, 2131747506, alertDialog$Builder, null);
                        }
                        mkcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new tr8(Q2, 14, true));
                        }
                        mkcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        h41 Y = h41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        mkcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                mkcVar2.a(Boolean.TRUE);
                return;
            case 10:
                l6c l6cVar = (l6c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                q40 q40Var = (q40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        qm6 qm6Var2 = new qm6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = vr4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            qm6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        ul.e3(new hu6(l6cVar, tL_messages_savedDialogs, j12, m, qm6Var2, hashSet, q40Var));
                        return;
                    }
                    qm6 qm6Var3 = new qm6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        qm6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    ul.e3(new un1(l6cVar, tLObject4, j12, tL_messages_forumTopics, qm6Var3, q40Var, (byte) 7));
                    return;
                }
                return;
            default:
                tcc tccVar = (tcc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                pcc pccVar = (pcc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (tccVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(pccVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = tccVar.getMessagesController().n4.V2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(pccVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = tccVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = pccVar.b;
                    }
                    tL_messages_translateText.to_lang = tcc.E(pccVar.e);
                    int sendRequest = tccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vt0(tccVar, pccVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (tccVar) {
                        pccVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = pccVar.e;
                while (i < pccVar.b.size()) {
                    String str7 = str6;
                    jbc.y0(((TLRPC.TL_textWithEntities) pccVar.c.get(i)).text, null, str7, new fcc(tccVar, (jkc) pccVar.d.get(i), z12, ((Integer) pccVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public yt0(xz1 xz1Var, fw3 fw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = fw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public yt0(td5 td5Var, wd[] wdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = td5Var;
        this.f = wdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public yt0(sa6 sa6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = sa6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public yt0(dd8 dd8Var, qh7 qh7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = dd8Var;
        this.e = qh7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public yt0(cy8 cy8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, xl3 xl3Var) {
        this.a = (byte) 6;
        this.d = cy8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = xl3Var;
    }

    public yt0(eu0 eu0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = eu0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public yt0(l6c l6cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, q40 q40Var) {
        this.a = (byte) 10;
        this.d = l6cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = q40Var;
    }

    public yt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public yt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
