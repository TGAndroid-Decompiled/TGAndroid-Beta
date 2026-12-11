package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class wg7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wg7(ms7 ms7Var, is7 is7Var, int i) {
        this.a = (byte) 11;
        this.c = ms7Var;
        this.d = is7Var;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                li7 li7Var = (li7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        lf4.b("account " + li7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    li7Var.getUserConfig().d = true;
                    uma.f = str;
                    uma.e = i2;
                    li7Var.getUserConfig().u(false);
                }
                am.f3(new xf7(li7Var, (byte) 19));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                xkc xkcVar = (xkc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            ?? obj3 = new Object();
                            obj3.b = "inapp";
                            obj3.a = str2;
                            arrayList2.add(obj3.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && xo0.j()) {
                        mj0.h().o(arrayList2, new zn(arrayList, chat, i3, xkcVar));
                        return;
                    } else {
                        am.f3(new po0(chat, i3, arrayList, xkcVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                am.f3(new ou6((e) ((na1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                am.f3(new ad7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                v4a v4aVar = (v4a) obj2;
                v4aVar.getClass();
                am.f3(new ou6((xe9) v4aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                am.f3(new id4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                qe4 qe4Var = (qe4) obj2;
                pe4 pe4Var = (pe4) obj;
                qe4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (qe4Var.q0 == null) {
                            qe4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            qe4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    qe4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        qe4Var.h(0, false);
                        return;
                    }
                    qe4Var.u0 = false;
                    qe4Var.c(pe4Var, false, false);
                    qe4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                am.f3(new ou6((e) obj2, tLObject, this.b, (Object) ((xkc) obj), (byte) 24));
                return;
            case 8:
                am.f3(new ou6((xe9) ((qk5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                rx6 rx6Var = (rx6) obj2;
                xkc xkcVar2 = (xkc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    rx6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), rx6.s(arrayList3), new so0(xkcVar2, (byte) 7));
                    return;
                }
                rx6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(xkcVar2, (byte) 8));
                return;
            case 10:
                am.f3(new p96((li7) obj2, tLObject, this.b, (mh7) obj, (byte) 11));
                return;
            case 11:
                am.f3(new p96((ms7) obj2, tLObject, (is7) obj, this.b, (byte) 13));
                return;
            case 12:
                am.f3(new p96(tLObject, this.b, (TL_feed.TL_feed_setInterestCategories) obj2, (it7) obj, (byte) 15));
                return;
            case 13:
                am.f3(new p96((sk9) obj2, this.b, tLObject, (String) obj, (byte) 27));
                return;
            case 14:
                am.f3(new cka((oma) obj2, this.b, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public wg7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public wg7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
