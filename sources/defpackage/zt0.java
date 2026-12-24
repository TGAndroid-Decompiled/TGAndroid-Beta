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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_translateText;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zt0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zt0(yhb yhbVar, TLRPC.TL_error tL_error, boolean z, long j, cqc cqcVar, k0c k0cVar) {
        this.a = (byte) 9;
        this.d = yhbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = cqcVar;
        this.h = k0cVar;
    }

    @Override
    public final void run() {
        bn bnVar;
        SpannableStringBuilder W2;
        j41 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                fu0 fu0Var = (fu0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                fu0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.f0(password);
                    fu0Var.q0(z, j2, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                zw3 zw3Var = (zw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((qz1) this.d).a;
                if (zw3Var != null) {
                    int selectionEnd = zw3Var.getSelectionEnd();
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
                                bnVar = new bn(document, zw3Var.getPaint().getFontMetricsInt());
                            } else {
                                bnVar = new bn(j3, zw3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            zw3Var.setText(zw3Var.getText().insert(selectionEnd, spannableString));
                            zw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                jg5 jg5Var = (jg5) this.d;
                de[] deVarArr = (de[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) this.h;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    jg5Var.n1(null, j4, 3);
                    return;
                } else {
                    dk.c0(jg5Var.a, tL_error2, (e) jg5Var.X1.O().getFragmentStack().get(jg5Var.X1.O().getFragmentStack().size() - 1), tLMethod_phone_inviteToGroupCall, new Object[0]);
                    return;
                }
            case 3:
                jd6 jd6Var = (jd6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = jd6Var.b;
                jd6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    pk7.u1(i2).m4(tL_contacts_resolvedPeer.users, false);
                    pk7.u1(i2).f4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (Z1 != null) {
                        e8d e8dVar = new e8d(Z1);
                        e8dVar.s = j5;
                        e8dVar.h0 = str2;
                        e8dVar.i0 = z4;
                        e8dVar.g0 = true;
                        jd6Var.v(e8dVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    jd6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                pk7 pk7Var = (pk7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                kp6 kp6Var = (kp6) this.f;
                long j6 = this.b;
                lk7 lk7Var = (lk7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    kp6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                lk7Var.a = tL_channels_sendAsPeers;
                pk7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                vg8 vg8Var = (vg8) this.d;
                final pk7 pk7Var2 = (pk7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                pk7Var2.Q1().l0(j7, z6, false);
                vj2 vj2Var = new vj2((byte) 11, false);
                vj2Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        pk7 pk7Var3 = pk7Var2;
                        switch (b2) {
                            case 0:
                                pk7Var3.Q1().l0(j8, !z7, false);
                                return;
                            default:
                                pk7Var3.Q1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                vj2Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        pk7 pk7Var3 = pk7Var2;
                        switch (b2) {
                            case 0:
                                pk7Var3.Q1().l0(j8, !z7, false);
                                return;
                            default:
                                pk7Var3.Q1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    W2 = bm.W2(wi6.a0(null, null, 2131744239, yx2.m(10, str3, null)));
                } else {
                    W2 = bm.W2(wi6.a0(null, null, 2131744240, yx2.m(10, str3, null)));
                }
                b41 V = new j41(vg8Var.E0, vg8Var.c0).V(Arrays.asList(tLObject3), W2, null, vj2Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                t19 t19Var = (t19) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = t19Var.b;
                xf2 xf2Var = new xf2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                xf2Var.Y0 = new s19(t19Var, (om3) this.h);
                profileActivity.presentFragment(xf2Var);
                return;
            case 7:
                o6b o6bVar = (o6b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                k25 k25Var = (k25) this.h;
                s8b s8bVar = o6bVar.A2;
                if (k25Var != null) {
                    j = new j41(k25Var.c, o6bVar.H0);
                } else {
                    j = o6bVar.j();
                }
                l38.e(o6bVar.getContext(), o6bVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, o6bVar.H0, new l3b(o6bVar, k25Var, (byte) 1), j, new m3b(o6bVar, k25Var, (byte) 1), new n3b(s8bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                a9b a9bVar = (a9b) this.d;
                cqc cqcVar = (cqc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!a9bVar.e) {
                    a9b.c("NO_BALANCE");
                    cqcVar.a(null);
                    return;
                }
                a9bVar.E(starGift, j10, tL_textWithEntities2, z9, cqcVar);
                return;
            case 9:
                yhb yhbVar = (yhb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                cqc cqcVar2 = (cqc) this.f;
                k0c k0cVar = (k0c) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            pk7 u1 = pk7.u1(yhbVar.a);
                            u1.G0().a(j11, new qhc(yhbVar, cqcVar2, u1, j11, (byte) 9));
                            return;
                        }
                        cqcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, R.getContext());
                            alertDialog$Builder.a.S = wi6.M0(2131748495, null);
                            alertDialog$Builder.a.U = wi6.M0(2131748496, null);
                            o40.v(null, 2131747424, alertDialog$Builder, null);
                        }
                        cqcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new lv8(R2, 14, true));
                        }
                        cqcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        j41 Y = j41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        cqcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                cqcVar2.a(Boolean.TRUE);
                return;
            case 10:
                sbc sbcVar = (sbc) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                w40 w40Var = (w40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        kp6 kp6Var2 = new kp6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = ps4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            kp6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        bm.g3(new ax6(sbcVar, tL_messages_savedDialogs, j12, l, kp6Var2, hashSet, w40Var));
                        return;
                    }
                    kp6 kp6Var3 = new kp6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        kp6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    bm.g3(new rn1(sbcVar, tLObject4, j12, tL_messages_forumTopics, kp6Var3, w40Var, (byte) 7));
                    return;
                }
                return;
            default:
                bic bicVar = (bic) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                whc whcVar = (whc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (bicVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(whcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = bicVar.getMessagesController().n4.Z2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
                    int i4 = tLMethod_messages_translateText.flags;
                    if (z12) {
                        tLMethod_messages_translateText.flags = i4 | 2;
                        tLMethod_messages_translateText.text.addAll(whcVar.c);
                    } else {
                        tLMethod_messages_translateText.flags = i4 | 1;
                        tLMethod_messages_translateText.peer = bicVar.getMessagesController().l1(j13);
                        tLMethod_messages_translateText.id = whcVar.b;
                    }
                    tLMethod_messages_translateText.to_lang = bic.E(whcVar.e);
                    int sendRequest = bicVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new wt0(bicVar, whcVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (bicVar) {
                        whcVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = whcVar.e;
                while (i < whcVar.b.size()) {
                    String str7 = str6;
                    qgc.z0(((TLRPC.TL_textWithEntities) whcVar.c.get(i)).text, null, str7, new mhc(bicVar, (zpc) whcVar.d.get(i), z12, ((Integer) whcVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public zt0(qz1 qz1Var, zw3 zw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = qz1Var;
        this.e = zw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public zt0(jg5 jg5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.a = (byte) 2;
        this.d = jg5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = tLMethod_phone_inviteToGroupCall;
    }

    public zt0(jd6 jd6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = jd6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public zt0(vg8 vg8Var, pk7 pk7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = vg8Var;
        this.e = pk7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public zt0(t19 t19Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, om3 om3Var) {
        this.a = (byte) 6;
        this.d = t19Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = om3Var;
    }

    public zt0(fu0 fu0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = fu0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public zt0(sbc sbcVar, TLObject tLObject, boolean z, long j, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 10;
        this.d = sbcVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = w40Var;
    }

    public zt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public zt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
