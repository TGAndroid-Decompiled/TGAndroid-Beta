package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vv2 implements Runnable {
    public final byte a = 0;
    public final byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public vv2(bw2 bw2Var, TLRPC.FileLocation fileLocation, p3c p3cVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        this.c = bw2Var;
        this.d = fileLocation;
        this.f = p3cVar;
        this.h = tLObject;
        this.e = fileLocation2;
        this.b = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((bw2) obj5).o0((TLRPC.FileLocation) obj4, (p3c) obj2, (TLObject) obj, (TLRPC.FileLocation) obj3, this.b);
                return;
            default:
                sy6 sy6Var = (sy6) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                Context context = (Context) obj2;
                e eVar = (e) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        sy6Var.l2(context, 0, eVar, null, true, (TLObject) arrayList.get(i), ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set, null, this.b, false);
                    }
                    return;
                }
                return;
        }
    }

    public vv2(sy6 sy6Var, boolean[] zArr, ArrayList arrayList, Context context, e eVar, int i) {
        this.c = sy6Var;
        this.d = zArr;
        this.e = arrayList;
        this.f = context;
        this.h = eVar;
        this.b = i;
    }
}
