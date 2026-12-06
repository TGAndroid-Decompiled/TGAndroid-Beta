package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class zg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zg(yw6 yw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = yw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        String M0;
        int i2;
        String M02;
        int i3;
        ArrayList arrayList;
        int f;
        int i4;
        int i5;
        nvb nvbVar;
        hua huaVar;
        int i6;
        boolean z;
        boolean z2;
        SQLitePreparedStatement executeFast;
        int i7;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i8;
        SQLitePreparedStatement sQLitePreparedStatement3;
        boolean z3;
        int i9 = 2;
        View view = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        String str = null;
        r10 = null;
        String str2 = null;
        int i10 = 1;
        int i11 = 0;
        switch (this.a) {
            case 0:
                boolean z4 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && se2.T(chat)) {
                    View f2 = alertDialog$Builder.a.f(-1);
                    if (f2 instanceof TextView) {
                        TextView textView = (TextView) f2;
                        if (zArr[0]) {
                            if (se2.V(chat)) {
                                i = 2131752389;
                            } else {
                                i = 2131751488;
                            }
                            textView.setText(fg6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(fg6.M0(2131748739, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(fg6.M0(2131748735, null));
                            return;
                        } else {
                            textView.setText(fg6.M0(2131748748, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                h41 h41Var = (h41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                nvb nvbVar2 = (nvb) this.e;
                if (z5) {
                    M0 = fg6.M0(2131753467, "BoostingGiveawayCreated");
                } else {
                    M0 = fg6.M0(2131753578, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (se2.V(chat2)) {
                        i3 = 2131753541;
                    } else {
                        i3 = 2131753540;
                    }
                    M02 = fg6.M0(i3, null);
                } else {
                    if (se2.V(chat2)) {
                        i2 = 2131753543;
                    } else {
                        i2 = 2131753542;
                    }
                    M02 = fg6.M0(i2, null);
                }
                z31 I = h41Var.I(2131624214, M0, ul.P2(M02, svb.vj, 0, new vn0(chat2), nvbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                f81 f81Var = (f81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = f81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((mkc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        f81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                rvb rvbVar = (rvb) this.e;
                boolean z7 = this.b;
                qvb i13 = rvbVar.i(false);
                int i14 = ((qvb) this.d).a;
                UndoView undoView = ((gw1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                svb.K1(rvbVar, false, i14, view);
                if (z7) {
                    svb.j0(rvbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((gw1) this.c).U8((String) this.d, (k97) this.e, this.b);
                return;
            case 6:
                qv1 qv1Var = (qv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                k97 k97Var = (k97) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                gw1 gw1Var = qv1Var.a;
                ez6.s(null, null, 2131743989, new Object[]{gw1Var.getMessagesController().A1(ai3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ck n = ck.n(message.suggested_post.price);
                if (n.a == dk.b) {
                    f = gw1Var.getMessagesController().n4.g.f();
                } else {
                    f = gw1Var.getMessagesController().n4.d.f();
                }
                if (z8) {
                    n = ck.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        ez6.s(null, null, 2131743986, new Object[]{n.g(), ec.J0(f)}, spannableStringBuilder);
                    } else {
                        ez6.s(null, null, 2131743985, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    ez6.s(null, null, 2131743987, new Object[]{n.g(), vb7.A0(message.suggested_post.schedule_date), ec.J0(f)}, spannableStringBuilder);
                } else {
                    ez6.s(null, null, 2131743984, new Object[]{n.g(), vb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) gw1Var).currentAccount;
                ez6.s(null, null, 2131743988, new Object[]{Long.valueOf(qh7.s1(i4).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                z31[] z31VarArr = new z31[1];
                o1 o1Var = new o1(z31VarArr, (byte) 13);
                wd[] wdVarArr = new wd[1];
                String M03 = fg6.M0(2131743969, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747929;
                } else {
                    i5 = 2131743968;
                }
                wd s0 = xj.s0(gw1Var, M03, spannableStringBuilder, fg6.M0(i5, null), false, new cf7(qv1Var, message, wdVarArr, k97Var, o1Var, (byte) 19));
                wdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == dk.a) {
                    r21 a = s21.a(gw1Var.getParentActivity());
                    nvbVar = ((e) gw1Var).resourceProvider;
                    z31 G = new h41(a, nvbVar).G(2131624069, 10, fg6.M0(2131743983, null));
                    G.j = 60000;
                    G.k(true);
                    z31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ew1 ew1Var = (ew1) this.c;
                ew1Var.s((m14) this.d, (TLRPC.WallPaper) this.e, this.b);
                ew1Var.p(ew1Var.h);
                uu1 uu1Var = ew1Var.G.m1;
                if (uu1Var != null && (huaVar = uu1Var.M) != null) {
                    huaVar.invalidate();
                    return;
                }
                return;
            case 8:
                g52 g52Var = (g52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                g52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ul.e3(new kz1(g52Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = fg6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str2 = S0;
                }
                if (str2 != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                int i15 = i6 + 1;
                String[] strArr = new String[i15];
                strArr[0] = lowerCase;
                if (str2 != null) {
                    strArr[1] = str2;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z9) {
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        a52 a52Var = (a52) arrayList3.get(i16);
                        File file = a52Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = a52Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(a52Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                ul.e3(new kz1(g52Var, arrayList4, (byte) 15));
                return;
            case 9:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ob2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ob2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (ob2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ob2Var.getParentActivity());
                            alertDialog$Builder2.a.U = fg6.M0(2131745697, null);
                            alertDialog$Builder2.a.S = fg6.M0(2131745695, null);
                            alertDialog$Builder2.g(fg6.M0(2131747506, null), null);
                            ob2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                w96 w96Var = ob2Var.H;
                if (w96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ob2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    w96Var.setLink(str);
                    ob2Var.H.c(ob2Var.m0, ob2Var.a0);
                    return;
                }
                return;
            case 10:
                dc2 dc2Var = (dc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                qh7 messagesController = dc2Var.y.d.getMessagesController();
                long j = chat3.id;
                we7 we7Var = new we7(dc2Var, z11, chat3, (byte) 14);
                cc2 cc2Var = new cc2(dc2Var, (y06) this.e, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ua5(messagesController, we7Var, cc2Var, (byte) 22), 64);
                return;
            case 11:
                dc2 dc2Var2 = (dc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                dc2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new bc2(dc2Var2, (byte) 0), new cc2(dc2Var2, (x06) this.e, (byte) 0));
                return;
            case 12:
                qe2 qe2Var = (qe2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                qe2Var.u = false;
                if (z13) {
                    qe2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    qh7.s1(qe2Var.C.a).k4(groupparticipants.users, false);
                    qh7.s1(qe2Var.C.a).d4(groupparticipants.chats, false);
                    qe2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                vg2 vg2Var = (vg2) this.c;
                boolean z14 = this.b;
                vg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(vg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                nx2 nx2Var = (nx2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i18 = 0;
                while (i18 < size2) {
                    Object obj3 = arrayList5.get(i18);
                    i18++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) nx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        nx2Var.f0.remove(tL_contact);
                        nx2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    nx2Var.d(false);
                }
                yt7 notificationCenter = nx2Var.getNotificationCenter();
                int i19 = qh7.w5;
                notificationCenter.k(2, 1);
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    yt7.e().k(298, 1, fg6.a0("DeletedFromYourContacts", null, 2131751424, str5));
                    return;
                }
                return;
            case 15:
                wn3 wn3Var = (wn3) this.c;
                boolean z17 = this.b;
                w95 w95Var = (w95) this.d;
                tn3 tn3Var = (tn3) this.e;
                if (!z17) {
                    wn3Var.c = tn3Var;
                    w95Var.setRightText(wn3Var.H(tn3Var));
                    w95Var.setRightTextMargin(6);
                    wn3Var.J.clear();
                    wn3Var.d = true;
                    wn3Var.f();
                    wn3Var.P();
                    return;
                }
                return;
            case 16:
                py3 py3Var = (py3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                ry3 ry3Var = py3Var.s;
                if (py3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        iz3 iz3Var = ry3Var.r;
                        ArrayList arrayList6 = ry3Var.n;
                        int i20 = iz3.y1;
                        gk7.a0(iz3Var.a).x1(str6, messages_botresults);
                        py3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        py3Var.f();
                    }
                    ry3Var.d.c(false);
                    py3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                x84 x84Var = (x84) this.d;
                cn8 cn8Var = (cn8) this.e;
                jy6 c = jy6.c((Context) this.c);
                if (c == null) {
                    vnd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    ic3 ic3Var = x84Var.s;
                    ic3Var.getClass();
                    ic3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (cn8Var) {
                    bn8 bn8Var = cn8Var.b;
                    bn8Var.getClass();
                    bn8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                nvb nvbVar3 = (nvb) this.e;
                ul.g((String) this.c);
                hy0 hy0Var = ((qy0) this.d).c;
                if (z20) {
                    new h41(hy0Var, nvbVar3).i(fg6.M0(2131746970, null)).j();
                    return;
                } else {
                    new h41(hy0Var, nvbVar3).k(false).j();
                    return;
                }
            case 19:
                qy0 qy0Var = (qy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                wd wdVar = (wd) this.e;
                if (qy0Var != null && !qy0Var.I) {
                    qy0Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        ul.e3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (wdVar != null && wdVar.isShowing()) {
                    wdVar.n(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        ul.e3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                td5 td5Var = (td5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        td5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                lh5 lh5Var = (lh5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    lh5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (lh5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lh5Var.getParentActivity());
                            alertDialog$Builder3.a.U = fg6.M0(2131745697, null);
                            alertDialog$Builder3.a.S = fg6.M0(2131745695, null);
                            alertDialog$Builder3.g(fg6.M0(2131747506, null), null);
                            lh5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                lh5Var.e = false;
                lh5Var.a.f();
                return;
            case 22:
                v06 v06Var = (v06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = v06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            v06Var.setOnDismissListener(new r06(v06Var, z24, (byte) 1));
                        } else {
                            xj.c0(v06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    v06Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                bh7 bh7Var = (bh7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = bh7Var.b;
                tL_document.id = bh7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = bh7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                df4.H(k5Var.a);
                File L = df4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        ul.e3(new qq6(mediaController, L, (byte) 1));
                        return;
                    }
                    return;
                }
                ul.e3(new qq6(k5Var, tL_document, (byte) 2));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = j21.a;
                    if4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    yw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, tw6.a(mediaController2, file2.getAbsolutePath(), z26));
                }
                tL_document2.date = ConnectionsManager.getInstance(mediaController2.i1).getCurrentTime();
                tL_document2.size = (int) file2.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file2.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                tL_documentAttributeAudio.duration = mediaController2.l1 / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                yt7.f(mediaController2.i1).k(161, new Object[0]);
                yt7.f(mediaController2.i1).k(164, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                yw6 yw6Var = (yw6) this.c;
                boolean z28 = this.b;
                yw6Var.getMessagesController().k4((ArrayList) this.d, z28);
                yw6Var.getMessagesController().d4((ArrayList) this.e, z28);
                return;
            case 26:
                yw6 yw6Var2 = (yw6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                qm6 qm6Var = (qm6) this.e;
                try {
                    yw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = yw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            if4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = yw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = yw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            k97.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                k97 k97Var2 = (k97) arrayList2.get(i22);
                                while (i11 < i9) {
                                    if (i11 == 0) {
                                        sQLitePreparedStatement2 = executeFast;
                                    } else {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement4;
                                    }
                                    if (sQLitePreparedStatement2 == null) {
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                    } else {
                                        sQLitePreparedStatement2.requery();
                                        sQLitePreparedStatement2.bindByteBuffer(i10, nativeByteBuffer);
                                        sQLitePreparedStatement2.bindInteger(i9, message2.id);
                                        sQLitePreparedStatement2.bindInteger(3, k97Var2.f1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, k97.B0(k97Var2.k));
                                        sQLitePreparedStatement2.step();
                                    }
                                    i11++;
                                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                                    i9 = i8;
                                    i10 = 1;
                                }
                                i22++;
                                i10 = 1;
                                i11 = 0;
                            }
                            i7 = i9;
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                            nativeByteBuffer.reuse();
                        } else {
                            i7 = i9;
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                        }
                        i21++;
                        sQLitePreparedStatement4 = sQLitePreparedStatement;
                        i9 = i7;
                        i10 = 1;
                        i11 = 0;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    yw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 27:
                yw6 yw6Var3 = (yw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        yw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        yw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                yw6 yw6Var4 = (yw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    yw6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    yw6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                qh7 qh7Var = (qh7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = qh7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    qh7Var.k4(contacts_blocked.users, false);
                    qh7Var.d4(contacts_blocked.chats, false);
                    qh7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    qh7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qh7Var.B0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(k97.C1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    qh7Var.y0 = false;
                    qh7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
        }
    }

    public zg(dc2 dc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = dc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public zg(h41 h41Var, boolean z, TLRPC.Chat chat, nvb nvbVar) {
        this.a = (byte) 1;
        this.d = h41Var;
        this.b = z;
        this.c = chat;
        this.e = nvbVar;
    }

    public zg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public zg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public zg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public zg(String str, int i, qy0 qy0Var, nvb nvbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = qy0Var;
        this.e = nvbVar;
    }

    public zg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
