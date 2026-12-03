package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xe implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xe(int i, long j, rtb rtbVar, pic picVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = rtbVar;
        this.h = picVar;
        this.n = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = null;
        long j = this.b;
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                rtb rtbVar = (rtb) obj2;
                pic picVar = (pic) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = b3b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new u4b(activity, rtbVar, j3, 13, uh3.r(i, longValue), new gg(picVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                picVar.a(hashMap);
                return;
            case 1:
                final r85 r85Var = (r85) obj5;
                final n85 n85Var = (n85) obj3;
                final gg2 gg2Var = (gg2) obj2;
                String str = (String) obj;
                l65 l65Var = (l65) obj4;
                r85Var.h = false;
                if (n85Var == null) {
                    gg2Var.a(null, str);
                    return;
                }
                String str2 = n85Var.e;
                if (r85Var.A(n85Var) && !r85Var.i(n85Var)) {
                    r85Var.g = n85Var;
                    if ("sendTransaction".equals(str2) && n85Var.f != null && yg7.s1(r85Var.a).Y3.contains(r85.k(j, i).concat(".transfer"))) {
                        n85Var.m = true;
                        r85Var.B(n85Var, l65Var, new pic() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                gg2 gg2Var2 = gg2Var;
                                n85 n85Var2 = n85Var;
                                r85 r85Var2 = r85Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        r85Var2.getClass();
                                        n85Var2.m = false;
                                        r85Var2.u(n85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                    default:
                                        r85Var2.u(n85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (n85Var.l < 0 && !"disconnect".equals(str2)) {
                        gg2Var.a(n85Var, null);
                        return;
                    } else {
                        l65Var.close();
                        r85Var.e(n85Var, false, new pic() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                gg2 gg2Var2 = gg2Var;
                                n85 n85Var2 = n85Var;
                                r85 r85Var2 = r85Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        r85Var2.getClass();
                                        n85Var2.m = false;
                                        r85Var2.u(n85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                    default:
                                        r85Var2.u(n85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                gg2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                ds7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                yg7 yg7Var = (yg7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                ng7 ng7Var = (ng7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        yg7Var.getMessagesController().Z3(chat, true);
                        runnableArr[0] = yg7Var.r0(j, i, ng7Var);
                        return;
                    } else if (ng7Var != null) {
                        ng7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                yg7 yg7Var2 = (yg7) obj5;
                TLObject tLObject = (TLObject) obj2;
                zl6 zl6Var = (zl6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        yg7Var2.i4(webpagepreview.users, false);
                        yg7Var2.b4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((s87) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((s87) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            zl6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((s87) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    br5.S(((s87) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((s87) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        oj7 messagesStorage = yg7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        yg7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xe(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public xe(yg7 yg7Var, HashMap hashMap, String str, TLObject tLObject, zl6 zl6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = yg7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = zl6Var;
        this.b = j;
        this.c = i;
    }

    public xe(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable;
        this.b = j;
        this.c = i;
        this.n = obj4;
    }
}
