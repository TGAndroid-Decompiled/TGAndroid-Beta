package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ypb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ypb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = voIPService;
        this.d = tLObject;
        this.b = i;
        this.e = str;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                bqb bqbVar = (bqb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                bm6 bm6Var = (bm6) obj2;
                bm6 bm6Var2 = (bm6) obj;
                ArrayList arrayList2 = bqbVar.o;
                bm6 bm6Var3 = bqbVar.i;
                bm6 bm6Var4 = bqbVar.h;
                ArrayList arrayList3 = bqbVar.g;
                if (i == bqbVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    bm6Var4.b();
                    for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                        bm6Var4.k(bm6Var.j(i2), (TLRPC.User) bm6Var.n(i2));
                    }
                    bm6Var3.b();
                    for (int i3 = 0; i3 < bm6Var2.m(); i3++) {
                        bm6Var3.k(bm6Var2.j(i3), (TLRPC.Chat) bm6Var2.n(i3));
                    }
                    bqbVar.e = true;
                    bqbVar.f = false;
                    if (bqbVar.d == 0 && !arrayList3.isEmpty()) {
                        bqbVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        zpb zpbVar = (zpb) arrayList4.get(i4);
                        bqbVar.c(zpbVar.a, zpbVar.b);
                    }
                    return;
                }
                return;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                pc0 pc0Var = (pc0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                pc0Var.q(user);
                ((bf0) obj).g(user, pc0Var);
                return;
        }
    }

    public ypb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
