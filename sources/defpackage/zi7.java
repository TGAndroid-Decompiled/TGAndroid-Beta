package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class zi7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public zi7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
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
                mk7 mk7Var = (mk7) obj2;
                String str = (String) obj;
                if (mob.d(psb.boolTrue, tLObject)) {
                    if (z21.a) {
                        ug4.b("account " + mk7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    mk7Var.getUserConfig().d = true;
                    apa.f = str;
                    apa.e = i2;
                    mk7Var.getUserConfig().u(false);
                }
                nm.h3(new ze7(mk7Var, (byte) 2));
                return;
            case 1:
                bxb bxbVar = (bxb) obj2;
                ubf ubfVar = (ubf) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        umc umcVar = (umc) vector.objects.get(i);
                        arrayList.add(umcVar);
                        String str2 = umcVar.store_product;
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
                    if (!isEmpty && mp0.j()) {
                        ck0.h().o(arrayList2, new no(arrayList, bxbVar, i3, ubfVar));
                        return;
                    } else {
                        nm.h3(new fp0(bxbVar, i3, arrayList, ubfVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                nm.h3(new ww6((e) ((ua1) obj2), tLObject, this.b, (Object) ((k2d) obj), (byte) 9));
                return;
            case 3:
                nm.h3(new xe7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                e7a e7aVar = (e7a) obj2;
                e7aVar.getClass();
                nm.h3(new ww6((bh9) e7aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                nm.h3(new qe4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                ag4 ag4Var = (ag4) obj2;
                zf4 zf4Var = (zf4) obj;
                ag4Var.y0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ag4Var.p0 == null) {
                            ag4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            f3c f3cVar = (f3c) vector2.objects.get(i);
                            ag4Var.p0.put(Long.valueOf(f3cVar.offset), f3cVar);
                            i++;
                        }
                    }
                    ag4Var.s(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        ag4Var.j(0, false);
                        return;
                    }
                    ag4Var.t0 = false;
                    ag4Var.e(zf4Var, false, false);
                    ag4Var.s(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                nm.h3(new ww6((e) obj2, tLObject, this.b, (Object) ((ubf) obj), (byte) 24));
                return;
            case 8:
                nm.h3(new ww6((bh9) ((ul5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                zz6 zz6Var = (zz6) obj2;
                ubf ubfVar2 = (ubf) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    zz6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), zz6.t(arrayList3), new gp0(ubfVar2, (byte) 7));
                    return;
                }
                zz6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new gp0(ubfVar2, (byte) 8));
                return;
            case 10:
                nm.h3(new ya6((mk7) obj2, tLObject, this.b, (oj7) obj, (byte) 10));
                return;
            case 11:
                nm.h3(new ya6(tLObject, this.b, (hxd) obj2, (vv7) obj, (byte) 13));
                return;
            case 12:
                nm.h3(new xma((voa) obj2, this.b, tLObject, (String) obj, (byte) 1));
                return;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public zi7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
