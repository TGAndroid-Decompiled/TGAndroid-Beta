package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class xb5 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final zu7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public xb5(xe5 xe5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = xe5Var;
        this.b = j;
        this.e = deVarArr;
        this.f = user;
        this.c = z;
        this.g = invitetogroupcall;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLObject tLObject2 = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xe5 xe5Var = (xe5) zu7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    xi7.s1(xe5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new eg7(xe5Var, j, deVarArr, user, (byte) 11));
                    return;
                }
                bm.f3(new du0(xe5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                xi7 xi7Var = (xi7) zu7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ud7(xi7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        return;
                    }
                    return;
                }
                bm.f3(new vg7(xi7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public xb5(xi7 xi7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = xi7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
