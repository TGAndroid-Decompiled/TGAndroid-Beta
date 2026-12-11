package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class xb5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final nu7 d;
    public final Object e;
    public final Object f;
    public final TLObject g;

    public xb5(xe5 xe5Var, long j, ce[] ceVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = xe5Var;
        this.b = j;
        this.e = ceVarArr;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                xe5 xe5Var = (xe5) nu7Var;
                ce[] ceVarArr = (ce[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject != null) {
                    li7.s1(xe5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new rf7(xe5Var, j, ceVarArr, user, (byte) 11));
                    return;
                }
                am.f3(new du0(xe5Var, ceVarArr, this.c, tL_error, j, invitetogroupcall));
                return;
            default:
                li7 li7Var = (li7) nu7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.g3(new id7(li7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        am.f3(i41Var);
                        return;
                    }
                    return;
                }
                am.f3(new ig7(li7Var, tL_error, eVar, tL_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public xb5(li7 li7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = li7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
