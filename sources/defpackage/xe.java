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

    public xe(int i, long j, stb stbVar, qic qicVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = stbVar;
        this.h = qicVar;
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
                stb stbVar = (stb) obj2;
                qic qicVar = (qic) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = c3b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new v4b(activity, stbVar, j3, 13, uh3.r(i, longValue), new gg(qicVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                qicVar.a(hashMap);
                return;
            case 1:
                final s85 s85Var = (s85) obj5;
                final o85 o85Var = (o85) obj3;
                final gg2 gg2Var = (gg2) obj2;
                String str = (String) obj;
                m65 m65Var = (m65) obj4;
                s85Var.h = false;
                if (o85Var == null) {
                    gg2Var.a(null, str);
                    return;
                }
                String str2 = o85Var.e;
                if (s85Var.A(o85Var) && !s85Var.i(o85Var)) {
                    s85Var.g = o85Var;
                    if ("sendTransaction".equals(str2) && o85Var.f != null && zg7.s1(s85Var.a).Y3.contains(s85.k(j, i).concat(".transfer"))) {
                        o85Var.m = true;
                        s85Var.B(o85Var, m65Var, new qic() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                gg2 gg2Var2 = gg2Var;
                                o85 o85Var2 = o85Var;
                                s85 s85Var2 = s85Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        s85Var2.getClass();
                                        o85Var2.m = false;
                                        s85Var2.u(o85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                    default:
                                        s85Var2.u(o85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (o85Var.l < 0 && !"disconnect".equals(str2)) {
                        gg2Var.a(o85Var, null);
                        return;
                    } else {
                        m65Var.close();
                        s85Var.e(o85Var, false, new qic() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                gg2 gg2Var2 = gg2Var;
                                o85 o85Var2 = o85Var;
                                s85 s85Var2 = s85Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        s85Var2.getClass();
                                        o85Var2.m = false;
                                        s85Var2.u(o85Var2);
                                        gg2Var2.a(null, str3);
                                        return;
                                    default:
                                        s85Var2.u(o85Var2);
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
                es7.f(i).k(139, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                zg7 zg7Var = (zg7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                og7 og7Var = (og7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        zg7Var.getMessagesController().Z3(chat, true);
                        runnableArr[0] = zg7Var.r0(j, i, og7Var);
                        return;
                    } else if (og7Var != null) {
                        og7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                zg7 zg7Var2 = (zg7) obj5;
                TLObject tLObject = (TLObject) obj2;
                am6 am6Var = (am6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        zg7Var2.i4(webpagepreview.users, false);
                        zg7Var2.b4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((t87) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((t87) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                            am6Var.k(webPage.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((t87) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    cr5.S(((t87) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((t87) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        pj7 messagesStorage = zg7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        zg7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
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

    public xe(zg7 zg7Var, HashMap hashMap, String str, TLObject tLObject, am6 am6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = zg7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = am6Var;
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
