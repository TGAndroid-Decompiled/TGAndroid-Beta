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
public final class zh7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public zh7(pt7 pt7Var, lt7 lt7Var, int i) {
        this.a = (byte) 11;
        this.c = pt7Var;
        this.d = lt7Var;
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
                oj7 oj7Var = (oj7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        cg4.b("account " + oj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    oj7Var.getUserConfig().d = true;
                    joa.f = str;
                    joa.e = i2;
                    oj7Var.getUserConfig().u(false);
                }
                bm.f3(new ah7(oj7Var, (byte) 19));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                cnc cncVar = (cnc) obj;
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
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, cncVar));
                        return;
                    } else {
                        bm.f3(new po0(chat, i3, arrayList, cncVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                bm.f3(new pv6((e) ((qa1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                bm.f3(new de7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                f6a f6aVar = (f6a) obj2;
                f6aVar.getClass();
                bm.f3(new pv6((fg9) f6aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                bm.f3(new zd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                hf4 hf4Var = (hf4) obj2;
                gf4 gf4Var = (gf4) obj;
                hf4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (hf4Var.q0 == null) {
                            hf4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            hf4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    hf4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        hf4Var.h(0, false);
                        return;
                    }
                    hf4Var.u0 = false;
                    hf4Var.c(gf4Var, false, false);
                    hf4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                bm.f3(new pv6((e) obj2, tLObject, this.b, (Object) ((cnc) obj), (byte) 24));
                return;
            case 8:
                bm.f3(new pv6((fg9) ((ql5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                sy6 sy6Var = (sy6) obj2;
                cnc cncVar2 = (cnc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sy6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sy6.s(arrayList3), new so0(cncVar2, (byte) 7));
                    return;
                }
                sy6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(cncVar2, (byte) 8));
                return;
            case 10:
                bm.f3(new qa6((oj7) obj2, tLObject, this.b, (pi7) obj, (byte) 11));
                return;
            case 11:
                bm.f3(new qa6((pt7) obj2, tLObject, (lt7) obj, this.b, (byte) 13));
                return;
            case 12:
                bm.f3(new qa6(tLObject, this.b, (TL_feed.TL_feed_setInterestCategories) obj2, (lu7) obj, (byte) 15));
                return;
            case 13:
                bm.f3(new qa6((am9) obj2, this.b, tLObject, (String) obj, (byte) 27));
                return;
            case 14:
                bm.f3(new sla((eoa) obj2, this.b, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public zh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public zh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
