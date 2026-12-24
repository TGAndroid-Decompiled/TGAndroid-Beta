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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class zga implements Runnable {
    public final byte a = 6;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zga(wi2 wi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = wi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    @Override
    public final void run() {
        ?? r3;
        int i;
        boolean z;
        String str;
        int i2;
        boolean z2;
        TLRPC.Message message;
        final int i3;
        int i4;
        final fc7 fc7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        kp6 kp6Var;
        ArrayList<TLRPC.Update> arrayList3;
        ArrayList arrayList4;
        int i5;
        String N1;
        Integer valueOf;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        kp6 kp6Var2;
        byte b;
        ArrayList<TLRPC.Update> arrayList5;
        vy4[] vy4VarArr;
        ArrayList arrayList6;
        int i7;
        int i8;
        String a0;
        String str2;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i9 = 1;
        switch (this.a) {
            case 0:
                pia piaVar = (pia) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList7 = (ArrayList) this.h;
                ArrayList arrayList8 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    kp6 kp6Var3 = new kp6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList9 = updates.updates;
                    ArrayList arrayList10 = new ArrayList();
                    final boolean z6 = z5;
                    int i10 = 0;
                    kp6 kp6Var4 = null;
                    while (i10 < arrayList9.size()) {
                        TLRPC.Update update = arrayList9.get(i10);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            kp6Var3.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList9.remove(i10);
                            i10--;
                            z4 = z5;
                            kp6Var = kp6Var3;
                            arrayList3 = arrayList9;
                            piaVar = piaVar;
                            i6 = 1;
                            arrayList4 = arrayList10;
                        } else {
                            pia piaVar2 = piaVar;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray2.put(message4.id, message4);
                                z4 = z5;
                                Utilities.d.b(new gga(piaVar2, tL_updateNewMessage, (byte) 1));
                                arrayList9.remove(i10);
                                i10--;
                                piaVar = piaVar2;
                                kp6Var = kp6Var3;
                                arrayList3 = arrayList9;
                                arrayList4 = arrayList10;
                            } else {
                                z4 = z5;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = l74.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray2.put(b2.id, b2);
                                    arrayList10.add(tL_updateNewEphemeralMessage.message);
                                    arrayList9.remove(i10);
                                    i10--;
                                    piaVar = piaVar2;
                                    kp6Var = kp6Var3;
                                    arrayList3 = arrayList9;
                                    arrayList4 = arrayList10;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long U1 = pk7.U1(tL_updateNewChannelMessage);
                                    TLRPC.Chat M0 = piaVar2.getMessagesController().M0(Long.valueOf(U1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (kp6Var4 == null) {
                                            kp6Var4 = new kp6();
                                        }
                                        long E0 = fc7.E0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) kp6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            kp6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i11 = messageReplyHeader2.reply_to_top_id;
                                        if (i11 == 0) {
                                            i11 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i11);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i11, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            kp6Var2 = kp6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            kp6Var2 = kp6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        kp6Var2 = kp6Var3;
                                        b = 1;
                                    }
                                    kp6 kp6Var5 = kp6Var4;
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new hga(piaVar2, tL_updateNewChannelMessage, b));
                                    arrayList9.remove(i10);
                                    int i12 = i10 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList5 = arrayList9;
                                        kp6Var = kp6Var2;
                                        arrayList4 = arrayList10;
                                        piaVar = piaVar2;
                                        Utilities.d.b(new iga(piaVar2, tL_updateNewChannelMessage, U1, (byte) 1));
                                    } else {
                                        piaVar = piaVar2;
                                        arrayList5 = arrayList9;
                                        kp6Var = kp6Var2;
                                        arrayList4 = arrayList10;
                                    }
                                    kp6Var4 = kp6Var5;
                                    i10 = i12;
                                    i6 = 1;
                                    arrayList3 = arrayList5;
                                } else {
                                    piaVar = piaVar2;
                                    kp6Var = kp6Var3;
                                    arrayList3 = arrayList9;
                                    arrayList4 = arrayList10;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList3.remove(i10);
                                        i10--;
                                        i6 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        bc9 f = bc9.f(piaVar.currentAccount);
                                        if (arrayList7.isEmpty()) {
                                            i5 = 0;
                                            N1 = null;
                                        } else {
                                            i5 = 0;
                                            N1 = fc7.N1(((fc7) arrayList7.get(0)).k);
                                        }
                                        if (arrayList7.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(fc7.M1(((fc7) arrayList7.get(i5)).k));
                                        }
                                        f.j(update, N1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList3.remove(i10);
                                        i10--;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z6 = false;
                        }
                        i10 += i6;
                        kp6Var3 = kp6Var;
                        arrayList9 = arrayList3;
                        i9 = i6;
                        arrayList10 = arrayList4;
                        z5 = z4;
                    }
                    final boolean z7 = z5;
                    int i13 = i9;
                    kp6 kp6Var6 = kp6Var3;
                    ArrayList arrayList11 = arrayList10;
                    i = 2;
                    if (!arrayList11.isEmpty()) {
                        piaVar.getMessagesStorage().j1(arrayList11, i13);
                    }
                    char c = 3;
                    char c2 = 4;
                    if (kp6Var4 != null) {
                        piaVar.getMessagesStorage().e1(null, null, kp6Var4, i13);
                        xw7 notificationCenter = piaVar.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i13] = null;
                        objArr[2] = kp6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i13];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i14 = 0;
                    while (i14 < arrayList7.size()) {
                        fc7 fc7Var2 = (fc7) arrayList7.get(i14);
                        String str3 = (String) arrayList8.get(i14);
                        TLRPC.Message message8 = fc7Var2.k;
                        char c3 = c;
                        int i15 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final pia piaVar3 = piaVar;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) kp6Var6.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray2.get(num.intValue())) != null) {
                            fc7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = fc7Var2.k;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                fc7Var = fc7Var2;
                                ArrayList arrayList14 = arrayList8;
                                sparseArray = sparseArray2;
                                i3 = i15;
                                i4 = i14;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                piaVar3.y0((fc7) arrayList7.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i15;
                                i4 = i14;
                                fc7Var = fc7Var2;
                                message2 = message8;
                                arrayList = arrayList8;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                piaVar3.y0(fc7Var, message3, message3.id, Collections.singletonList(str3), false, -1, message3.params);
                            }
                            final int s1 = fc7Var.s1();
                            message2.id = message3.id;
                            int i16 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i16;
                            if (i16 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) piaVar3.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(piaVar3.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    piaVar3.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                if (num2.intValue() < message3.id) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                message3.unread = z3;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            piaVar3.getStatsController().i(a.f(), 1, 1);
                            arrayList12 = arrayList2;
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            xw7 notificationCenter2 = piaVar3.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i3);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(s1);
                            Boolean valueOf7 = Boolean.valueOf(z6);
                            kp6 kp6Var7 = kp6Var6;
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf2;
                            objArr2[1] = valueOf3;
                            objArr2[2] = message2;
                            objArr2[c3] = valueOf4;
                            objArr2[c4] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            notificationCenter2.k(21, objArr2);
                            xw7 notificationCenter3 = piaVar3.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i3);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(s1);
                            Boolean valueOf13 = Boolean.valueOf(z6);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf8;
                            objArr3[1] = valueOf9;
                            objArr3[2] = message2;
                            objArr3[c3] = valueOf10;
                            objArr3[c4] = valueOf11;
                            objArr3[5] = valueOf12;
                            objArr3[6] = valueOf13;
                            notificationCenter3.k(22, objArr3);
                            wr3 wr3Var = piaVar3.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            Runnable runnable = new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.tha.run():void");
                                }
                            };
                            piaVar = piaVar3;
                            wr3Var.b(runnable);
                            i14 = i4 + 1;
                            c = c3;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c2 = c4;
                            arrayList8 = arrayList;
                            kp6Var6 = kp6Var7;
                        } else {
                            piaVar = piaVar3;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new jga(piaVar, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new jga(piaVar, updates, (byte) 1));
                    r3 = z2;
                } else {
                    r3 = z5;
                    i = 2;
                    dk.c0(piaVar.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                }
                if (z) {
                    int i17 = 0;
                    while (i17 < arrayList7.size()) {
                        fc7 fc7Var3 = (fc7) arrayList7.get(i17);
                        TLRPC.Message message11 = fc7Var3.k;
                        piaVar.getMessagesStorage().Q0(r3, message11);
                        int i18 = i;
                        message11.send_state = i18;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            a9b.v(piaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = a9b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            a9b.v(piaVar.currentAccount, false).e0(Arrays.asList(fc7Var3));
                            piaVar.getMessagesStorage().c2(fc7.E0(message11), message11);
                        }
                        piaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        piaVar.c0(message11.id);
                        piaVar.h0(message11.id, r3);
                        i17++;
                        i = i18;
                    }
                    return;
                }
                return;
            case 1:
                pia piaVar4 = (pia) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                fc7 fc7Var4 = (fc7) this.n;
                boolean z8 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str4 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    piaVar4.getMessagesStorage().n1(arrayList16, false, true, false, 0, false, 0, 0L);
                    sbc sbcVar = piaVar4.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) sbcVar.e.f(sbc.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        sbcVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new xha(piaVar4, updates2, message12, z8, (byte) 0));
                    return;
                }
                dk.c0(piaVar4.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                piaVar4.h0(message12.id, z8);
                piaVar4.k0(fc7Var4);
                return;
            case 2:
                ((wi2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                return;
            case 3:
                wy4 wy4Var = (wy4) this.b;
                sy4 sy4Var = (sy4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                sy4 sy4Var2 = (sy4) this.h;
                vy4[] vy4VarArr2 = (vy4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = wy4Var.c;
                wy4Var.f = false;
                if (sy4Var != null && (z9 || iArr4.length > 0)) {
                    if (sy4Var2 != null) {
                        wy4Var.d = sy4Var;
                    }
                    for (int i19 = 0; i19 < vy4VarArr2.length; i19++) {
                        if (arrayList17.contains(vy4VarArr2[i19])) {
                            vy4 vy4Var = vy4VarArr2[i19];
                            Object obj = objArr4[i19];
                            vy4Var.a(sy4Var, iArr4);
                        }
                    }
                    for (vy4 vy4Var2 : (vy4[]) arrayList17.toArray(new vy4[0])) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < vy4VarArr2.length) {
                                if (vy4VarArr2[i20] != vy4Var2) {
                                    i20++;
                                }
                            } else {
                                i20 = -1;
                            }
                        }
                        if (i20 < 0 && arrayList17.contains(vy4Var2)) {
                            vy4Var2.a(sy4Var, iArr4);
                        }
                    }
                }
                wy4Var.e();
                return;
            case 4:
                p87 p87Var = (p87) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.f;
                int i21 = p87Var.k;
                ArrayList arrayList18 = p87Var.e;
                e eVar = p87Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            pk7.u1(i21).g3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i22 = 0;
                        while (true) {
                            if (i22 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i22);
                                } else {
                                    i22++;
                                }
                            }
                        }
                        i87 i87Var = p87Var.f;
                        p87 p87Var2 = i87Var.c;
                        int i23 = 0;
                        while (true) {
                            arrayList6 = p87Var2.c;
                            if (i23 < arrayList6.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList6.get(i23)).user_id == tL_chatInviteImporter.user_id) {
                                    i7 = i23;
                                } else {
                                    i23++;
                                }
                            } else {
                                i7 = -1;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList6.remove(i7);
                            i87Var.s((!i87Var.c.B ? 1 : 0) + i7);
                            if (arrayList6.isEmpty()) {
                                i87Var.s(1);
                            }
                        }
                        p87Var.f(p87Var.t, false, true);
                        if (z10) {
                            n31 n31Var = new n31(eVar.getParentActivity(), eVar.getResourceProvider());
                            mf0 mf0Var = n31Var.a;
                            mf0Var.setRoundRadius(bm.M(15.0f));
                            mf0Var.g(user, new ad0(0, user));
                            String k = moc.k(user, true);
                            if (p87Var.a) {
                                a0 = wi6.a0("HasBeenAddedToChannel", null, 2131749036, k);
                            } else {
                                a0 = wi6.a0("HasBeenAddedToGroup", null, 2131749035, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new vkc(bm.o()), indexOf, k.length() + indexOf, 18);
                            n31Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                b41.g(eVar, n31Var, 2750).j();
                            } else {
                                b41.f(p87Var.h, n31Var, 2750).j();
                            }
                        }
                        s6 w = eVar.getActionBar().w();
                        if (TextUtils.isEmpty(p87Var.t) && p87Var.l) {
                            t7 i24 = w.i(0);
                            if (arrayList18.isEmpty()) {
                                i8 = 8;
                            } else {
                                i8 = 0;
                            }
                            i24.setVisibility(i8);
                            return;
                        }
                        return;
                    }
                    dk.c0(i21, tL_error3, eVar, tLMethod_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                swa swaVar = (swa) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                gr9 gr9Var = (gr9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z11 = this.e;
                String str5 = (String) this.f;
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new aqa(swaVar, inputsimstatus.matched_subscription_id, (TLRPC.Updates) tLObject4, "none", (byte) 5));
                    gr9Var.a("ok");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                } else {
                    str2 = null;
                }
                swaVar.v("confirmSimBindNative error " + str2);
                Utilities.d.b(new dra(swaVar, tL_error4, "none", (byte) 6));
                if ("SIM_BIND_STORE_FAILED".equals(str2) && z11) {
                    swaVar.u(null);
                    Utilities.d.c(new zz8(swaVar, str5, inputsimstatus, gr9Var, (byte) 27), 2000L);
                    return;
                } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str2)) {
                    gr9Var.a("strong_primary");
                    return;
                } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str2) && !"SIM_BIND_UNAVAILABLE".equals(str2)) {
                    if (str2 == null) {
                        str2 = "error";
                    }
                    gr9Var.a(str2);
                    return;
                } else {
                    gr9Var.a("fallback");
                    return;
                }
            case 6:
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                zv1 zv1Var = (zv1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.n;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new xv6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new Object(), zv1Var);
                PhotoViewer s0 = PhotoViewer.s0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                s0.V(document2, document, false, null);
                fz2 e = fz2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((lkc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                return;
        }
    }

    public zga(wy4 wy4Var, sy4 sy4Var, boolean z, int[] iArr, sy4 sy4Var2, vy4[] vy4VarArr, sy4 sy4Var3, Object[] objArr) {
        this.b = wy4Var;
        this.c = sy4Var;
        this.e = z;
        this.d = iArr;
        this.h = sy4Var2;
        this.n = vy4VarArr;
        this.f = objArr;
    }

    public zga(p87 p87Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = p87Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public zga(pia piaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = piaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public zga(pia piaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fc7 fc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = piaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = fc7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public zga(swa swaVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, gr9 gr9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = swaVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = gr9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public zga(lkc lkcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = lkcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public zga(File file, ArrayList arrayList, e eVar, zv1 zv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = zv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
