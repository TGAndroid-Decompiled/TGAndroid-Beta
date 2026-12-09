package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yz1 implements bk, vd {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public yz1(b02 b02Var, View view, Object obj, String str, Object obj2, hu6 hu6Var, boolean z) {
        this.c = b02Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = hu6Var;
        this.b = z;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((b02) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (hu6) this.h, z2);
    }

    @Override
    public final void m(de deVar, int i) {
        ai2 ai2Var = (ai2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ai2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (ai2Var.e1 == 1) {
            i2 = 0;
        }
        ai2Var.x0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public yz1(ai2 ai2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ai2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
