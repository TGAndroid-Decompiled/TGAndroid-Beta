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
public final class wh7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wh7(mt7 mt7Var, it7 it7Var, int i) {
        this.a = (byte) 11;
        this.c = mt7Var;
        this.d = it7Var;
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
                lj7 lj7Var = (lj7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        bg4.b("account " + lj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    lj7Var.getUserConfig().d = true;
                    goa.f = str;
                    goa.e = i2;
                    lj7Var.getUserConfig().u(false);
                }
                bm.f3(new xg7(lj7Var, (byte) 19));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                xmc xmcVar = (xmc) obj;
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
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, xmcVar));
                        return;
                    } else {
                        bm.f3(new po0(chat, i3, arrayList, xmcVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                bm.f3(new mv6((e) ((qa1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                bm.f3(new ae7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                c6a c6aVar = (c6a) obj2;
                c6aVar.getClass();
                bm.f3(new mv6((cg9) c6aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                bm.f3(new yd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                gf4 gf4Var = (gf4) obj2;
                ff4 ff4Var = (ff4) obj;
                gf4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (gf4Var.q0 == null) {
                            gf4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            gf4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    gf4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        gf4Var.h(0, false);
                        return;
                    }
                    gf4Var.u0 = false;
                    gf4Var.c(ff4Var, false, false);
                    gf4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                bm.f3(new mv6((e) obj2, tLObject, this.b, (Object) ((xmc) obj), (byte) 24));
                return;
            case 8:
                bm.f3(new mv6((cg9) ((nl5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                py6 py6Var = (py6) obj2;
                xmc xmcVar2 = (xmc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    py6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), py6.s(arrayList3), new so0(xmcVar2, (byte) 7));
                    return;
                }
                py6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(xmcVar2, (byte) 8));
                return;
            case 10:
                bm.f3(new na6((lj7) obj2, tLObject, this.b, (mi7) obj, (byte) 11));
                return;
            case 11:
                bm.f3(new na6((mt7) obj2, tLObject, (it7) obj, this.b, (byte) 13));
                return;
            case 12:
                bm.f3(new na6(tLObject, this.b, (TL_feed.TL_feed_setInterestCategories) obj2, (iu7) obj, (byte) 15));
                return;
            case 13:
                bm.f3(new na6((xl9) obj2, this.b, tLObject, (String) obj, (byte) 27));
                return;
            case 14:
                bm.f3(new pla((boa) obj2, this.b, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public wh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public wh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
