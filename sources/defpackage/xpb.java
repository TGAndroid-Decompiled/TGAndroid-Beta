package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xpb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xpb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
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
                aqb aqbVar = (aqb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                zl6 zl6Var = (zl6) obj2;
                zl6 zl6Var2 = (zl6) obj;
                ArrayList arrayList2 = aqbVar.o;
                zl6 zl6Var3 = aqbVar.i;
                zl6 zl6Var4 = aqbVar.h;
                ArrayList arrayList3 = aqbVar.g;
                if (i == aqbVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    zl6Var4.b();
                    for (int i2 = 0; i2 < zl6Var.m(); i2++) {
                        zl6Var4.k(zl6Var.j(i2), (TLRPC.User) zl6Var.n(i2));
                    }
                    zl6Var3.b();
                    for (int i3 = 0; i3 < zl6Var2.m(); i3++) {
                        zl6Var3.k(zl6Var2.j(i3), (TLRPC.Chat) zl6Var2.n(i3));
                    }
                    aqbVar.e = true;
                    aqbVar.f = false;
                    if (aqbVar.d == 0 && !arrayList3.isEmpty()) {
                        aqbVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        ypb ypbVar = (ypb) arrayList4.get(i4);
                        aqbVar.c(ypbVar.a, ypbVar.b);
                    }
                    return;
                }
                return;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                oc0 oc0Var = (oc0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                oc0Var.q(user);
                ((af0) obj).g(user, oc0Var);
                return;
        }
    }

    public xpb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
