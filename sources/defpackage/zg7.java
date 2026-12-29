package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zg7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zg7(mk7 mk7Var, k2d k2dVar, long j, ubf ubfVar, int i) {
        this.d = mk7Var;
        this.e = k2dVar;
        this.b = j;
        this.f = ubfVar;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj3;
                k2d k2dVar = (k2d) obj2;
                ubf ubfVar = (ubf) obj;
                ConcurrentHashMap concurrentHashMap = mk7Var.o1;
                if (tL_error == null) {
                    pld pldVar = (pld) tLObject;
                    l2d l2dVar = pldVar.full_user;
                    int size = pldVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            k2d k2dVar2 = pldVar.users.get(i);
                            if (k2dVar2 != null) {
                                long j = k2dVar2.id;
                                if (j == k2dVar.id && k2dVar2.bot && !k2dVar2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || k2dVar2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(k2dVar2.id), Integer.valueOf(k2dVar2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    mk7Var.o4(pldVar.users, false);
                    mk7Var.h4(pldVar.chats, false);
                    l2d l2dVar2 = pldVar.full_user;
                    l2dVar2.user = mk7Var.b2(Long.valueOf(l2dVar2.id));
                    mk7Var.getMessagesStorage().r2(l2dVar, false);
                    mk7Var.S1().p0(this.b, l2dVar.stories);
                    tg2 e = tg2.e(mk7Var.currentAccount);
                    l2d l2dVar3 = pldVar.full_user;
                    e.p(l2dVar3.id, l2dVar3.wallpaper);
                    if (ubfVar != null) {
                        ubfVar.a(l2dVar);
                    }
                    nm.h3(new ww6(mk7Var, l2dVar, k2dVar, this.c, (byte) 1));
                    return;
                }
                nm.h3(new gf7(mk7Var, k2dVar, (byte) 0));
                return;
            default:
                x29 x29Var = (x29) obj3;
                x29Var.getClass();
                nm.h3(new tf(x29Var, tLObject, (cn7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public zg7(x29 x29Var, cn7 cn7Var, long j, int i, ArrayList arrayList) {
        this.d = x29Var;
        this.e = cn7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
