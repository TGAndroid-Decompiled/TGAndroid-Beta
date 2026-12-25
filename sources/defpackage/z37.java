package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
public final class z37 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public z37(h17 h17Var, boolean z, TLRPC.PhotoSize photoSize, qh7 qh7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = h17Var;
        this.b = z;
        this.e = photoSize;
        this.f = qh7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z37.run():void");
    }

    public z37(i57 i57Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = i57Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public z37(be7 be7Var, boolean z, rd7 rd7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = be7Var;
        this.b = z;
        this.e = rd7Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public z37(cq7 cq7Var, op7 op7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = cq7Var;
        this.e = op7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public z37(ndb ndbVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = ndbVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = tLMethod_payments_saveStarGift;
    }
}
