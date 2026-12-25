package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xl7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xl7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        boolean z2;
        TLRPC.User user;
        cq7 cq7Var;
        b61 Y;
        SpannableStringBuilder W2;
        SpannableStringBuilder W22;
        boolean z3;
        ly0 ly0Var;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z4 = true;
        boolean z5 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                cq7 cq7Var2 = (cq7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                jv6 jv6Var = (jv6) obj2;
                jv6 jv6Var2 = (jv6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    jv6 jv6Var3 = new jv6();
                    for (int i = 0; i < updates_difference.new_encrypted_messages.size(); i++) {
                        ArrayList g = cq7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    sz5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = cq7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            qh7.E0(message);
                            if (!im3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) jv6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = cq7Var2.V;
                                    } else {
                                        concurrentHashMap = cq7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(cq7Var2.getMessagesStorage().U(message.dialog_id, message.out));
                                        concurrentHashMap.put(Long.valueOf(message.dialog_id), num);
                                    }
                                    if (num.intValue() < message.id) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    message.unread = z2;
                                    z = false;
                                } else {
                                    z = z5;
                                    message.unread = z;
                                    message.media_unread = z;
                                }
                            } else {
                                z = z5;
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = z;
                                message.media_unread = z;
                                message.out = true;
                            }
                            boolean contains = cq7Var2.q0.contains(Long.valueOf(j));
                            qh7 qh7Var = new qh7(cq7Var2.currentAccount, message, jv6Var, jv6Var2, contains, contains);
                            TLRPC.Message message2 = qh7Var.k;
                            if ((!message2.out || message2.from_scheduled) && qh7Var.R4()) {
                                arrayList.add(qh7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) jv6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                jv6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(qh7Var);
                        }
                        i2++;
                        z5 = false;
                    }
                    cq7Var2.getMessagesStorage().a.b(new jb7(cq7Var2, arrayList, updates_difference, jv6Var3));
                    cq7Var2.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    cq7Var = cq7Var2;
                    cq7Var.d4(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                } else {
                    cq7Var = cq7Var2;
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    cq7Var.d2 = false;
                    cq7Var.getMessagesStorage().P1(updates_difference.state.seq);
                    cq7Var.getMessagesStorage().M1(updates_difference.state.date);
                    cq7Var.getMessagesStorage().N1(updates_difference.state.pts);
                    cq7Var.getMessagesStorage().O1(updates_difference.state.qts);
                    rk4.b("received difference: isUpdating = false");
                    cq7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        cq7Var.f4(i3, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    cq7Var.getMessagesStorage().M1(updates_difference.intermediate_state.date);
                    cq7Var.getMessagesStorage().N1(updates_difference.intermediate_state.pts);
                    cq7Var.getMessagesStorage().O1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    cq7Var.d2 = false;
                    cq7Var.getMessagesStorage().P1(updates_difference.seq);
                    cq7Var.getMessagesStorage().M1(updates_difference.date);
                    cq7Var.getConnectionsManager().setIsUpdating(false);
                    rk4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        cq7Var.f4(i4, 1);
                    }
                }
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                qs7 messagesStorage2 = cq7Var.getMessagesStorage();
                messagesStorage2.I();
                int i5 = messagesStorage2.w;
                qs7 messagesStorage3 = cq7Var.getMessagesStorage();
                messagesStorage3.I();
                int i6 = messagesStorage3.r;
                qs7 messagesStorage4 = cq7Var.getMessagesStorage();
                messagesStorage4.I();
                int i7 = messagesStorage4.n;
                qs7 messagesStorage5 = cq7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.E1(i5, i6, i7, messagesStorage5.s);
                if (e41.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    qs7 messagesStorage6 = cq7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    qs7 messagesStorage7 = cq7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    qs7 messagesStorage8 = cq7Var.getMessagesStorage();
                    messagesStorage8.I();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(updates_difference.new_messages.size());
                    sb.append(" users = ");
                    sb.append(updates_difference.users.size());
                    sb.append(" chats = ");
                    sb.append(updates_difference.chats.size());
                    sb.append(" other updates = ");
                    sb.append(updates_difference.other_updates.size());
                    rk4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                cq7 cq7Var3 = (cq7) obj4;
                el.c0(cq7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_channels_createChannel) obj, new Object[0]);
                cq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                cq7 cq7Var4 = (cq7) obj4;
                el.c0(cq7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_createChat) obj, new Object[0]);
                cq7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                el.c0(((cq7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                boa boaVar = (boa) obj;
                if (us0.b(((epa) obj4).currentAccount).a((TLMethod_messages_forwardMessages) obj3, (ArrayList) obj2, boaVar)) {
                    boaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (z6c) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) uo6.M0(2131748145, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (yuc.h(yuc.w0).p()) {
                    nr2 nr2Var = new nr2(2131230877, 0);
                    nr2Var.K = 0.7f;
                    nr2Var.r = cn.M(-1.33f);
                    nr2Var.s = cn.M(0.0f);
                    nr2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    nr2 nr2Var2 = new nr2(2131231990, 0);
                    nr2Var2.K = 0.7f;
                    nr2Var2.r = cn.M(-1.33f);
                    nr2Var2.s = cn.M(0.0f);
                    nr2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(nr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                dl dlVar = (dl) obj4;
                va vaVar = (va) obj3;
                ef[] efVarArr = (ef[]) obj2;
                View view = (View) obj;
                String trim = dlVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    vaVar.a(lowerCase);
                    ef efVar = efVarArr[0];
                    if (efVar != null) {
                        efVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                cn.D3(dlVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                z71[] z71VarArr = (z71[]) obj3;
                ce9 ce9Var = (ce9) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    z47 z47Var = new z47(zArr, z71VarArr, ce9Var, (byte) 8);
                    SharedPreferences g1 = cq7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        z47Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = uo6.M0(2131746172, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = uo6.M0(2131746171, null);
                    alertDialog$Builder.j(uo6.M0(2131746309, null), new n(g1, z47Var, (byte) 11));
                    k09.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                cxc cxcVar = (cxc) obj3;
                TLObject tLObject = (TLObject) obj2;
                cxc cxcVar2 = (cxc) obj;
                if (tL_error != null) {
                    cxcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    cxcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                jr0 jr0Var = (jr0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                zq0 zq0Var = (zq0) obj;
                ArrayList arrayList3 = jr0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    jr0Var.p0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    cq7.w1(jr0Var.W).p4(tL_premium_boostsList.users, false);
                    jr0Var.o0 = tL_premium_boostsList.next_offset;
                    arrayList3.addAll(tL_premium_boostsList.boosts);
                    int size = arrayList3.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj5 = arrayList3.get(i10);
                        i10++;
                        int i11 = ((TL_stories.Boost) obj5).multiplier;
                        if (i11 <= 0) {
                            i11 = 1;
                        }
                        i9 += i11;
                    }
                    jr0Var.f0 = Math.max(0, tL_premium_boostsList.count - i9);
                    jr0Var.e0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || jr0Var.f0 <= 0) ? false : false;
                    jr0Var.r0 = tL_premium_boostsList.count;
                    if (zq0Var != null) {
                        zq0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                jr0 jr0Var2 = (jr0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                zq0 zq0Var2 = (zq0) obj;
                ArrayList arrayList4 = jr0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    jr0Var2.q0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    cq7.w1(jr0Var2.W).p4(tL_premium_boostsList2.users, false);
                    jr0Var2.n0 = tL_premium_boostsList2.next_offset;
                    arrayList4.addAll(tL_premium_boostsList2.boosts);
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj6 = arrayList4.get(i13);
                        i13++;
                        int i14 = ((TL_stories.Boost) obj6).multiplier;
                        if (i14 <= 0) {
                            i14 = 1;
                        }
                        i12 += i14;
                    }
                    jr0Var2.d0 = Math.max(0, tL_premium_boostsList2.count - i12);
                    jr0Var2.c0 = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || jr0Var2.d0 <= 0) ? false : false;
                    jr0Var2.s0 = tL_premium_boostsList2.count;
                    if (zq0Var2 != null) {
                        zq0Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    Y = b61.b0(T);
                } else {
                    Y = b61.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        W22 = cn.W2(uo6.a0(null, null, 2131753014, lvc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        W22 = cn.W2(uo6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, W22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            W2 = cn.W2(uo6.a0(null, null, 2131753010, lvc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            W2 = cn.W2(uo6.a0(null, null, 2131753009, str2));
                        }
                        Y.t(W2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(cn.W2(uo6.a0(null, null, 2131753008, str2)), null).j();
                return;
            case 13:
                uv0 uv0Var = (uv0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                pu0 pu0Var = uv0Var.n;
                vv0 vv0Var = uv0Var.r;
                if (!vv0Var.S) {
                    uv0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        cq7.w1(vv0.s0(vv0Var)).p4(starsStatus.users, false);
                        cq7.w1(vv0.i0(vv0Var)).i4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            uv0Var.h = true;
                        } else {
                            uv0Var.b.addAll(starsStatus.history);
                            uv0Var.d = starsStatus.next_offset;
                            uv0Var.f = !z3;
                        }
                    } else {
                        uv0Var.h = true;
                        if (tL_error3 != null) {
                            b61.e0(tL_error3);
                        }
                    }
                    uv0Var.c.j3.O(false);
                    uv0Var.removeCallbacks(pu0Var);
                    uv0Var.post(pu0Var);
                    return;
                }
                return;
            case 14:
                h01 h01Var = (h01) obj2;
                lw0 lw0Var = (lw0) obj;
                ((d81) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    h01Var.dismiss();
                    lw0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                gy0 gy0Var = (gy0) obj4;
                iy0 iy0Var = (iy0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (gy0Var.c && ((ly0Var = gy0Var.U) == null || !ly0Var.m(iy0Var))) {
                    rk4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                gy0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                p71 p71Var = (p71) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                gz1 gz1Var = (gz1) obj;
                ArrayList arrayList6 = p71Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        v28.f(p71Var.a).k(128, new Object[0]);
                        if (gz1Var != null) {
                            gz1Var.run();
                        }
                        p71Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                s91 s91Var = (s91) obj4;
                ((xfa) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    s91Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                s91 s91Var2 = (s91) obj4;
                long[] jArr = (long[]) obj2;
                r91 r91Var = (r91) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    s91Var2.d.showDialog(r91Var);
                    return;
                }
                return;
            case 19:
                ((mb1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((yh1) obj4).q0((ef) obj3, (TLRPC.TL_error) obj2, (TLMethod_account_updateUsername) obj);
                return;
            case 23:
                ((pj1) obj4).P0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                cn.g(connectedbotstarref.url);
                new b61(((h01) obj3).H, (z6c) obj2).I(2131623994, uo6.M0(2131754318, null), cn.W2(uo6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), lvc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                vj1 vj1Var = (vj1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                sj1 sj1Var = (sj1) obj;
                ArrayList arrayList7 = vj1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    vj1Var.Q = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    cq7.w1(vj1Var.b).p4(tL_premium_boostsList3.users, false);
                    vj1Var.N = tL_premium_boostsList3.next_offset;
                    arrayList7.addAll(tL_premium_boostsList3.boosts);
                    int size3 = arrayList7.size();
                    int i15 = 0;
                    int i16 = 0;
                    while (i16 < size3) {
                        Object obj7 = arrayList7.get(i16);
                        i16++;
                        int i17 = ((TL_stories.Boost) obj7).multiplier;
                        if (i17 <= 0) {
                            i17 = 1;
                        }
                        i15 += i17;
                    }
                    vj1Var.s = Math.max(0, tL_premium_boostsList3.count - i15);
                    vj1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || vj1Var.s <= 0) ? false : false;
                    vj1Var.S = tL_premium_boostsList3.count;
                    if (sj1Var != null) {
                        sj1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                vj1 vj1Var2 = (vj1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                sj1 sj1Var2 = (sj1) obj;
                ArrayList arrayList8 = vj1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    vj1Var2.P = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    cq7.w1(vj1Var2.b).p4(tL_premium_boostsList4.users, false);
                    vj1Var2.O = tL_premium_boostsList4.next_offset;
                    arrayList8.addAll(tL_premium_boostsList4.boosts);
                    int size4 = arrayList8.size();
                    int i18 = 0;
                    int i19 = 0;
                    while (i19 < size4) {
                        Object obj8 = arrayList8.get(i19);
                        i19++;
                        int i20 = ((TL_stories.Boost) obj8).multiplier;
                        if (i20 <= 0) {
                            i20 = 1;
                        }
                        i18 += i20;
                    }
                    vj1Var2.x = Math.max(0, tL_premium_boostsList4.count - i18);
                    vj1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || vj1Var2.x <= 0) ? false : false;
                    vj1Var2.R = tL_premium_boostsList4.count;
                    if (sj1Var2 != null) {
                        sj1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                wx1 wx1Var = (wx1) obj4;
                e eVar = (e) obj3;
                qh7 qh7Var2 = (qh7) obj2;
                dx5 dx5Var = (dx5) obj;
                if (eVar instanceof r28) {
                    wx1Var.getNotificationCenter().n((r28) eVar, 4);
                }
                wx1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", qh7Var2.k.action.channel_id);
                ((ActionBarLayout) dx5Var).b(dx5Var.getFragmentStack().size() - 1, new wx1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                wx1 wx1Var2 = (wx1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                cx0 cx0Var = (cx0) obj;
                ((at1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    wx1Var2.getMessagesController().p4(tL_contacts_resolvedPeer.users, false);
                    wx1Var2.getMessagesController().i4(tL_contacts_resolvedPeer.chats, false);
                    long n = im3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = wx1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                cx0Var.a(user2);
                return;
            default:
                wx1 wx1Var3 = (wx1) obj4;
                qs7 qs7Var = (qs7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i21 = messages_messages.messages.get(0).id;
                    qh7 qh7Var3 = (qh7) wx1Var3.K6[0].get(i21);
                    qs7Var.a.b(new tq7(qs7Var, i21, wx1Var3.p6, (byte) 4));
                    if (qh7Var3 != null) {
                        TLRPC.Message message3 = qh7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    wx1Var3.l(i21, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    wx1Var3.H6 = messages_messages.count;
                } else {
                    wx1Var3.H6 = 0;
                }
                qs7Var.a.b(new ir7(qs7Var, wx1Var3.c(), wx1Var3.p6, wx1Var3.H6, (byte) 1));
                int i22 = wx1Var3.H6;
                if (i22 == 0) {
                    wx1Var3.I6 = true;
                    wx1Var3.yc(false);
                    return;
                }
                wx1Var3.C1.c(2, i22, true);
                wx1Var3.ea();
                return;
        }
    }
}
