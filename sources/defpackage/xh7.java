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
public final class xh7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xh7(nt7 nt7Var, jt7 jt7Var, int i) {
        this.a = (byte) 11;
        this.c = nt7Var;
        this.d = jt7Var;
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
                mj7 mj7Var = (mj7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        cg4.b("account " + mj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    mj7Var.getUserConfig().d = true;
                    hoa.f = str;
                    hoa.e = i2;
                    mj7Var.getUserConfig().u(false);
                }
                bm.f3(new yg7(mj7Var, (byte) 19));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                zmc zmcVar = (zmc) obj;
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
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, zmcVar));
                        return;
                    } else {
                        bm.f3(new po0(chat, i3, arrayList, zmcVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                bm.f3(new nv6((e) ((qa1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                bm.f3(new be7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                d6a d6aVar = (d6a) obj2;
                d6aVar.getClass();
                bm.f3(new nv6((dg9) d6aVar, this.b, tLObject, (String) obj, (byte) 21));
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
                bm.f3(new nv6((e) obj2, tLObject, this.b, (Object) ((zmc) obj), (byte) 24));
                return;
            case 8:
                bm.f3(new nv6((dg9) ((ol5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                qy6 qy6Var = (qy6) obj2;
                zmc zmcVar2 = (zmc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    qy6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), qy6.s(arrayList3), new so0(zmcVar2, (byte) 7));
                    return;
                }
                qy6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(zmcVar2, (byte) 8));
                return;
            case 10:
                bm.f3(new oa6((mj7) obj2, tLObject, this.b, (ni7) obj, (byte) 11));
                return;
            case 11:
                bm.f3(new oa6((nt7) obj2, tLObject, (jt7) obj, this.b, (byte) 13));
                return;
            case 12:
                bm.f3(new oa6(tLObject, this.b, (TL_feed.TL_feed_setInterestCategories) obj2, (ju7) obj, (byte) 15));
                return;
            case 13:
                bm.f3(new oa6((yl9) obj2, this.b, tLObject, (String) obj, (byte) 27));
                return;
            case 14:
                bm.f3(new qla((coa) obj2, this.b, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public xh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public xh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
