package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class zea implements Runnable {
    public final byte a = 4;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zea(wi2 wi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = wi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = iArr;
        this.h = arrayList;
        this.e = z;
        this.n = user;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        ?? r3;
        String str;
        int i2;
        boolean z2;
        TLRPC.Message message;
        char c;
        ro6 ro6Var;
        int i3;
        final xa7 xa7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        nga ngaVar;
        ro6 ro6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ro6 ro6Var3;
        ro6 ro6Var4;
        SparseArray sparseArray2;
        ro6 ro6Var5;
        byte b;
        my4[] my4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                nga ngaVar2 = (nga) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    ro6 ro6Var6 = new ro6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    ro6 ro6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            ro6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            ro6Var2 = ro6Var6;
                            arrayList4 = arrayList8;
                            ngaVar = ngaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            nga ngaVar3 = ngaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.b(new cea(ngaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                ro6 ro6Var8 = ro6Var6;
                                ngaVar = ngaVar3;
                                ro6Var2 = ro6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = l74.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    ro6 ro6Var9 = ro6Var6;
                                    ngaVar = ngaVar3;
                                    ro6Var2 = ro6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    ro6 ro6Var10 = ro6Var7;
                                    long S1 = ij7.S1(tL_updateNewChannelMessage);
                                    ij7 messagesController = ngaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (ro6Var10 == null) {
                                            ro6Var3 = new ro6();
                                        } else {
                                            ro6Var3 = ro6Var10;
                                        }
                                        long B0 = xa7.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) ro6Var3.f(B0);
                                        ro6Var4 = ro6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            ro6Var3.k(B0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray2.get(i10);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray2.put(i10, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            ro6Var5 = ro6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            ro6Var5 = ro6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        ro6Var4 = ro6Var6;
                                        b = 1;
                                        ro6Var5 = ro6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new dea(ngaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ngaVar = ngaVar3;
                                        ro6Var2 = ro6Var4;
                                        Utilities.d.b(new eea(ngaVar, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ngaVar = ngaVar3;
                                        arrayList4 = arrayList8;
                                        ro6Var2 = ro6Var4;
                                    }
                                    i9 = i11;
                                    ro6Var7 = ro6Var5;
                                } else {
                                    ro6 ro6Var11 = ro6Var6;
                                    ngaVar = ngaVar3;
                                    ro6Var2 = ro6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    ro6 ro6Var12 = ro6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        ro6Var7 = ro6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        aa9 f = aa9.f(ngaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = xa7.K1(((xa7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(xa7.J1(((xa7) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, K1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        ro6Var7 = ro6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        ro6Var7 = ro6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        ngaVar2 = ngaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        ro6Var6 = ro6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    ro6 ro6Var13 = ro6Var6;
                    ArrayList arrayList12 = arrayList9;
                    nga ngaVar4 = ngaVar2;
                    ro6 ro6Var14 = ro6Var7;
                    if (!arrayList12.isEmpty()) {
                        ngaVar4.getMessagesStorage().i1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (ro6Var14 != null) {
                        ngaVar4.getMessagesStorage().d1(null, null, ro6Var14, i12);
                        ov7 notificationCenter = ngaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = ro6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i13 = 0;
                    while (i13 < arrayList6.size()) {
                        xa7 xa7Var2 = (xa7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = xa7Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final nga ngaVar5 = ngaVar4;
                        Integer num = (Integer) ro6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            xa7.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = xa7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                xa7Var = xa7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                ro6Var = ro6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ngaVar5.y0((xa7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                ro6Var = ro6Var13;
                                i3 = i13;
                                xa7Var = xa7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ngaVar5.y0(xa7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = xa7Var.p1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) ngaVar5.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ngaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ngaVar5.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                if (num2.intValue() < message3.id) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                message3.unread = z3;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i14));
                            ngaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ov7 notificationCenter2 = ngaVar5.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i14);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(p1);
                            Boolean valueOf7 = Boolean.valueOf(z6);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf2;
                            objArr2[1] = valueOf3;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf4;
                            objArr2[c] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            notificationCenter2.k(21, objArr2);
                            ov7 notificationCenter3 = ngaVar5.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i14);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(p1);
                            Boolean valueOf13 = Boolean.valueOf(z6);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf8;
                            objArr3[1] = valueOf9;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf10;
                            objArr3[c] = valueOf11;
                            objArr3[5] = valueOf12;
                            objArr3[6] = valueOf13;
                            notificationCenter3.k(22, objArr3);
                            final TLRPC.Message message10 = message2;
                            arrayList13 = arrayList2;
                            ngaVar5.getMessagesStorage().a.b(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mfa.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            ngaVar4 = ngaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            ro6Var13 = ro6Var;
                            arrayList7 = arrayList;
                        } else {
                            ngaVar2 = ngaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.b(new fea(ngaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    ngaVar2 = ngaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.b(new fea(ngaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    dk.c0(ngaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        xa7 xa7Var3 = (xa7) arrayList6.get(i16);
                        TLRPC.Message message11 = xa7Var3.k;
                        ngaVar2.getMessagesStorage().P0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            a7b.v(ngaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = a7b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            a7b.v(ngaVar2.currentAccount, false).e0(Arrays.asList(xa7Var3));
                            ngaVar2.getMessagesStorage().b2(xa7.B0(message11), message11);
                        }
                        ngaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ngaVar2.c0(message11.id);
                        ngaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                nga ngaVar6 = (nga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                xa7 xa7Var4 = (xa7) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ngaVar6.getMessagesStorage().m1(arrayList17, false, true, false, 0, false, 0, 0L);
                    s8c s8cVar = ngaVar6.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) s8cVar.e.f(s8c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        s8cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new zda(ngaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                dk.c0(ngaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                ngaVar6.h0(message12.id, z9);
                ngaVar6.k0(xa7Var4);
                return;
            case 2:
                ((wi2) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                ny4 ny4Var = (ny4) this.b;
                jy4 jy4Var = (jy4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                jy4 jy4Var2 = (jy4) this.f;
                my4[] my4VarArr2 = (my4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = ny4Var.c;
                ny4Var.f = false;
                if (jy4Var != null && (z10 || iArr4.length > 0)) {
                    if (jy4Var2 != null) {
                        ny4Var.d = jy4Var;
                    }
                    for (int i18 = 0; i18 < my4VarArr2.length; i18++) {
                        if (arrayList18.contains(my4VarArr2[i18])) {
                            my4 my4Var = my4VarArr2[i18];
                            Object obj = objArr4[i18];
                            my4Var.a(jy4Var, iArr4);
                        }
                    }
                    for (my4 my4Var2 : (my4[]) arrayList18.toArray(new my4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < my4VarArr2.length) {
                                if (my4VarArr2[i19] != my4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(my4Var2)) {
                            my4Var2.a(jy4Var, iArr4);
                        }
                    }
                }
                ny4Var.e();
                return;
            case 4:
                g77 g77Var = (g77) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = g77Var.k;
                ArrayList arrayList19 = g77Var.e;
                e eVar = g77Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            ij7.s1(i20).e3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList19.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList19.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList19.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        z67 z67Var = g77Var.f;
                        g77 g77Var2 = z67Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = g77Var2.c;
                            if (i22 < arrayList5.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                    i6 = i22;
                                } else {
                                    i22++;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            z67Var.s((!z67Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                z67Var.s(1);
                            }
                        }
                        g77Var.f(g77Var.t, false, true);
                        if (z11) {
                            q31 q31Var = new q31(eVar.getParentActivity(), eVar.getResourceProvider());
                            mf0 mf0Var = q31Var.a;
                            mf0Var.setRoundRadius(bm.M(15.0f));
                            mf0Var.g(user, new ad0(0, user));
                            String k = klc.k(user, true);
                            if (g77Var.a) {
                                a0 = fi6.a0("HasBeenAddedToChannel", null, 2131749085, k);
                            } else {
                                a0 = fi6.a0("HasBeenAddedToGroup", null, 2131749084, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new whc(bm.o()), indexOf, k.length() + indexOf, 18);
                            q31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                e41.g(eVar, q31Var, 2750).j();
                            } else {
                                e41.f(g77Var.h, q31Var, 2750).j();
                            }
                        }
                        s6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(g77Var.t) && g77Var.l) {
                            t7 i23 = x.i(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            i23.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    dk.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                gw1 gw1Var = (gw1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new qu6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), gw1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                iz2 e = iz2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((mhc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public zea(ny4 ny4Var, jy4 jy4Var, boolean z, int[] iArr, jy4 jy4Var2, my4[] my4VarArr, jy4 jy4Var3, Object[] objArr) {
        this.b = ny4Var;
        this.c = jy4Var;
        this.e = z;
        this.d = iArr;
        this.f = jy4Var2;
        this.h = my4VarArr;
        this.n = objArr;
    }

    public zea(g77 g77Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = g77Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public zea(nga ngaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ngaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public zea(nga ngaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ngaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = xa7Var;
        this.e = z;
        this.f = tLObject2;
    }

    public zea(mhc mhcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = mhcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public zea(File file, ArrayList arrayList, e eVar, gw1 gw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = gw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
