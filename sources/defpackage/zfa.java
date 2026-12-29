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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class zfa implements Runnable {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zfa(ii2 ii2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, k2d k2dVar) {
        this.b = ii2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = k2dVar;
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
        sp6 sp6Var;
        int i3;
        final dc7 dc7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        oha ohaVar;
        sp6 sp6Var2;
        ArrayList arrayList3;
        ArrayList<rvc> arrayList4;
        int i4;
        String O1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        sp6 sp6Var3;
        sp6 sp6Var4;
        SparseArray sparseArray2;
        sp6 sp6Var5;
        byte b;
        rz4[] rz4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        String str2;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                oha ohaVar2 = (oha) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    sp6 sp6Var6 = new sp6();
                    y1d y1dVar = (y1d) tLObject;
                    ArrayList<rvc> arrayList8 = y1dVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    sp6 sp6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        rvc rvcVar = arrayList8.get(i9);
                        if (rvcVar instanceof nyc) {
                            nyc nycVar = (nyc) rvcVar;
                            sp6Var6.k(nycVar.random_id, Integer.valueOf(nycVar.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            sp6Var2 = sp6Var6;
                            arrayList4 = arrayList8;
                            ohaVar = ohaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            oha ohaVar3 = ohaVar2;
                            if (rvcVar instanceof zyc) {
                                zyc zycVar = (zyc) rvcVar;
                                TLRPC.Message message4 = zycVar.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.b(new gfa(ohaVar3, zycVar, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                sp6 sp6Var8 = sp6Var6;
                                ohaVar = ohaVar3;
                                sp6Var2 = sp6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (rvcVar instanceof yyc) {
                                    yyc yycVar = (yyc) rvcVar;
                                    TLRPC.TL_message b2 = v74.b(yycVar.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(yycVar.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    sp6 sp6Var9 = sp6Var6;
                                    ohaVar = ohaVar3;
                                    sp6Var2 = sp6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (rvcVar instanceof wyc) {
                                    wyc wycVar = (wyc) rvcVar;
                                    ArrayList arrayList10 = arrayList9;
                                    sp6 sp6Var10 = sp6Var7;
                                    long W1 = mk7.W1(wycVar);
                                    mk7 messagesController = ohaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    bxb O0 = messagesController.O0(Long.valueOf(W1));
                                    if ((O0 == null || O0.megagroup) && (messageReplyHeader = wycVar.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (sp6Var10 == null) {
                                            sp6Var3 = new sp6();
                                        } else {
                                            sp6Var3 = sp6Var10;
                                        }
                                        long E0 = dc7.E0(wycVar.message);
                                        SparseArray sparseArray4 = (SparseArray) sp6Var3.f(E0);
                                        sp6Var4 = sp6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            sp6Var3.k(E0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = wycVar.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        nic nicVar = (nic) sparseArray2.get(i10);
                                        if (nicVar == null) {
                                            nicVar = new nic();
                                            sparseArray2.put(i10, nicVar);
                                        }
                                        ukc ukcVar = wycVar.message.from_id;
                                        if (ukcVar != null) {
                                            sp6Var5 = sp6Var3;
                                            nicVar.recent_repliers.add(0, ukcVar);
                                        } else {
                                            sp6Var5 = sp6Var3;
                                        }
                                        b = 1;
                                        nicVar.replies++;
                                    } else {
                                        sp6Var4 = sp6Var6;
                                        b = 1;
                                        sp6Var5 = sp6Var10;
                                    }
                                    TLRPC.Message message5 = wycVar.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new hfa(ohaVar3, wycVar, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (wycVar.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ohaVar = ohaVar3;
                                        sp6Var2 = sp6Var4;
                                        Utilities.d.b(new ifa(ohaVar, wycVar, W1, (byte) 1));
                                    } else {
                                        ohaVar = ohaVar3;
                                        arrayList4 = arrayList8;
                                        sp6Var2 = sp6Var4;
                                    }
                                    i9 = i11;
                                    sp6Var7 = sp6Var5;
                                } else {
                                    sp6 sp6Var11 = sp6Var6;
                                    ohaVar = ohaVar3;
                                    sp6Var2 = sp6Var11;
                                    ArrayList<rvc> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    sp6 sp6Var12 = sp6Var7;
                                    if (rvcVar instanceof bzc) {
                                        TLRPC.Message message6 = ((bzc) rvcVar).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        sp6Var7 = sp6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (rvcVar instanceof wzc) {
                                        jb9 f = jb9.f(ohaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            O1 = null;
                                        } else {
                                            i4 = 0;
                                            O1 = dc7.O1(((dc7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(dc7.N1(((dc7) arrayList6.get(i4)).k));
                                        }
                                        f.j(rvcVar, O1, valueOf.intValue());
                                        TLRPC.Message message7 = ((wzc) rvcVar).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        sp6Var7 = sp6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        sp6Var7 = sp6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        ohaVar2 = ohaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        sp6Var6 = sp6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    sp6 sp6Var13 = sp6Var6;
                    ArrayList arrayList12 = arrayList9;
                    oha ohaVar4 = ohaVar2;
                    sp6 sp6Var14 = sp6Var7;
                    if (!arrayList12.isEmpty()) {
                        ohaVar4.getMessagesStorage().l1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (sp6Var14 != null) {
                        ohaVar4.getMessagesStorage().g1(null, null, sp6Var14, i12);
                        ex7 notificationCenter = ohaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = sp6Var14;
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
                        dc7 dc7Var2 = (dc7) arrayList6.get(i13);
                        String str3 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = dc7Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final oha ohaVar5 = ohaVar4;
                        Integer num = (Integer) sp6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            dc7.E0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = dc7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                dc7Var = dc7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                sp6Var = sp6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ohaVar5.y0((dc7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                sp6Var = sp6Var13;
                                i3 = i13;
                                dc7Var = dc7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ohaVar5.y0(dc7Var, message3, message3.id, Collections.singletonList(str3), false, -1, message3.params);
                            }
                            final int t1 = dc7Var.t1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) ohaVar5.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ohaVar5.getMessagesStorage().W(message3.dialog_id, message3.out));
                                    ohaVar5.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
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
                            ohaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ex7 notificationCenter2 = ohaVar5.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i14);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(t1);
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
                            ex7 notificationCenter3 = ohaVar5.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i14);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(t1);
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
                            ohaVar5.getMessagesStorage().a.b(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.rga.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            ohaVar4 = ohaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            sp6Var13 = sp6Var;
                            arrayList7 = arrayList;
                        } else {
                            ohaVar2 = ohaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.b(new jfa(ohaVar2, y1dVar, (byte) 1));
                            r3 = z2;
                        }
                    }
                    ohaVar2 = ohaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.b(new jfa(ohaVar2, y1dVar, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    qk.c0(ohaVar2.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        dc7 dc7Var3 = (dc7) arrayList6.get(i16);
                        TLRPC.Message message11 = dc7Var3.k;
                        ohaVar2.getMessagesStorage().S0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            h7b.v(ohaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = h7b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            h7b.v(ohaVar2.currentAccount, false).e0(Arrays.asList(dc7Var3));
                            ohaVar2.getMessagesStorage().e2(dc7.E0(message11), message11);
                        }
                        ohaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ohaVar2.c0(message11.id);
                        ohaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                oha ohaVar6 = (oha) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                dc7 dc7Var4 = (dc7) this.n;
                boolean z9 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str4 = message12.attachPath;
                    y1d y1dVar2 = (y1d) tLObject2;
                    ArrayList<rvc> arrayList16 = y1dVar2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ohaVar6.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, 0, 0L);
                    wwe wweVar = ohaVar6.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) wweVar.e.f(wwe.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        wweVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new yga(ohaVar6, y1dVar2, message12, z9, (byte) 0));
                    return;
                }
                qk.c0(ohaVar6.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                ohaVar6.h0(message12.id, z9);
                ohaVar6.k0(dc7Var4);
                return;
            case 2:
                ((ii2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (k2d) this.f);
                return;
            case 3:
                sz4 sz4Var = (sz4) this.b;
                oz4 oz4Var = (oz4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                oz4 oz4Var2 = (oz4) this.h;
                rz4[] rz4VarArr2 = (rz4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList18 = sz4Var.c;
                sz4Var.f = false;
                if (oz4Var != null && (z10 || iArr4.length > 0)) {
                    if (oz4Var2 != null) {
                        sz4Var.d = oz4Var;
                    }
                    for (int i18 = 0; i18 < rz4VarArr2.length; i18++) {
                        if (arrayList18.contains(rz4VarArr2[i18])) {
                            rz4 rz4Var = rz4VarArr2[i18];
                            Object obj = objArr4[i18];
                            rz4Var.a(oz4Var, iArr4);
                        }
                    }
                    for (rz4 rz4Var2 : (rz4[]) arrayList18.toArray(new rz4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < rz4VarArr2.length) {
                                if (rz4VarArr2[i19] != rz4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(rz4Var2)) {
                            rz4Var2.a(oz4Var, iArr4);
                        }
                    }
                }
                sz4Var.e();
                return;
            case 4:
                q87 q87Var = (q87) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                myb mybVar = (myb) this.h;
                boolean z11 = this.e;
                k2d k2dVar = (k2d) this.n;
                q3e q3eVar = (q3e) this.f;
                int i20 = q87Var.k;
                ArrayList arrayList19 = q87Var.e;
                e eVar = q87Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        d2d d2dVar = (d2d) tLObject3;
                        if (!d2dVar.chats.isEmpty()) {
                            mk7.w1(i20).h3(0, d2dVar.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList19.size()) {
                                if (((myb) arrayList19.get(i21)).user_id == mybVar.user_id) {
                                    arrayList19.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        vc vcVar = q87Var.f;
                        q87 q87Var2 = (q87) vcVar.d;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = q87Var2.c;
                            if (i22 < arrayList5.size()) {
                                if (((myb) arrayList5.get(i22)).user_id == mybVar.user_id) {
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
                            vcVar.s((!((q87) vcVar.d).B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                vcVar.s(1);
                            }
                        }
                        q87Var.f(q87Var.t, false, true);
                        if (z11) {
                            a41 a41Var = new a41(eVar.getParentActivity(), eVar.getResourceProvider());
                            cg0 cg0Var = a41Var.a;
                            cg0Var.setRoundRadius(nm.M(15.0f));
                            cg0Var.g(k2dVar, new sd0(0, k2dVar));
                            String k = faf.k(k2dVar, true);
                            if (q87Var.a) {
                                a0 = fj6.a0("HasBeenAddedToChannel", null, 2131749006, k);
                            } else {
                                a0 = fj6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new s6f(nm.o()), indexOf, k.length() + indexOf, 18);
                            a41Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                o41.g(eVar, a41Var, 2750).j();
                            } else {
                                o41.f(q87Var.h, a41Var, 2750).j();
                            }
                        }
                        r6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(q87Var.t) && q87Var.l) {
                            r7 i23 = y.i(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            i23.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    qk.c0(i20, tL_error3, eVar, q3eVar, new Object[0]);
                    return;
                }
                return;
            case 5:
                yua yuaVar = (yua) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                jac jacVar = (jac) this.h;
                fq9 fq9Var = (fq9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z12 = this.e;
                String str5 = (String) this.f;
                if (tLObject4 instanceof y1d) {
                    Utilities.d.b(new xma(yuaVar, jacVar.matched_subscription_id, (y1d) tLObject4, "none", (byte) 6));
                    fq9Var.a("ok");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                } else {
                    str2 = null;
                }
                yuaVar.v("confirmSimBindNative error " + str2);
                Utilities.d.b(new uka(yuaVar, tL_error4, "none", (byte) 9));
                if ("SIM_BIND_STORE_FAILED".equals(str2) && z12) {
                    yuaVar.u(null);
                    Utilities.d.c(new pz8(yuaVar, str5, jacVar, fq9Var, (byte) 28), 2000L);
                    return;
                } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str2)) {
                    fq9Var.a("strong_primary");
                    return;
                } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str2) && !"SIM_BIND_UNAVAILABLE".equals(str2)) {
                    if (str2 == null) {
                        str2 = "error";
                    }
                    fq9Var.a(str2);
                    return;
                } else {
                    fq9Var.a("fallback");
                    return;
                }
            case 6:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                yv1 yv1Var = (yv1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.n;
                boolean z13 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList20.add(new bw6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList20, 0, 11, false, new Object(), yv1Var);
                PhotoViewer s0 = PhotoViewer.s0();
                if (z13) {
                    document = document2;
                } else {
                    document = null;
                }
                s0.U(document2, document, false, null);
                oy2 e = oy2.e();
                if (z13) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((i6f) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (k6d) this.f);
                return;
        }
    }

    public zfa(sz4 sz4Var, oz4 oz4Var, boolean z, int[] iArr, oz4 oz4Var2, rz4[] rz4VarArr, oz4 oz4Var3, Object[] objArr) {
        this.b = sz4Var;
        this.c = oz4Var;
        this.e = z;
        this.d = iArr;
        this.h = oz4Var2;
        this.n = rz4VarArr;
        this.f = objArr;
    }

    public zfa(q87 q87Var, TLRPC.TL_error tL_error, TLObject tLObject, myb mybVar, boolean z, k2d k2dVar, q3e q3eVar) {
        this.b = q87Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = mybVar;
        this.e = z;
        this.n = k2dVar;
        this.f = q3eVar;
    }

    public zfa(oha ohaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public zfa(oha ohaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = dc7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public zfa(yua yuaVar, TLObject tLObject, jac jacVar, fq9 fq9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = yuaVar;
        this.d = tLObject;
        this.h = jacVar;
        this.n = fq9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public zfa(i6f i6fVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, k6d k6dVar) {
        this.b = i6fVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = k6dVar;
    }

    public zfa(File file, ArrayList arrayList, e eVar, yv1 yv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
