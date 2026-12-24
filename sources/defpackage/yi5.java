package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.e;
public final class yi5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final f38 d;
    public final Object e;
    public final Object f;
    public final TLMethod g;

    public yi5(yl5 yl5Var, long j, ef[] efVarArr, TLRPC.User user, boolean z, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.d = yl5Var;
        this.b = j;
        this.e = efVarArr;
        this.f = user;
        this.c = z;
        this.g = tLMethod_phone_inviteToGroupCall;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                yl5 yl5Var = (yl5) f38Var;
                ef[] efVarArr = (ef[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) tLMethod;
                long j = this.b;
                if (tLObject != null) {
                    pq7.v1(yl5Var.m1.a).d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new qn7(yl5Var, j, efVarArr, user, (byte) 11));
                    return;
                }
                cn.g3(new rv0(yl5Var, efVarArr, this.c, tL_error, j, tLMethod_phone_inviteToGroupCall));
                return;
            default:
                pq7 pq7Var = (pq7) f38Var;
                h31 h31Var = (h31) obj2;
                e eVar = (e) obj;
                TLMethod_channels_editBanned tLMethod_channels_editBanned = (TLMethod_channels_editBanned) tLMethod;
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.h3(new nl7(pq7Var, this.b, (byte) 17), 1000L);
                    if (h31Var != null) {
                        cn.g3(h31Var);
                        return;
                    }
                    return;
                }
                cn.g3(new oo7(pq7Var, tL_error, eVar, tLMethod_channels_editBanned, this.c, (byte) 0));
                return;
        }
    }

    public yi5(pq7 pq7Var, long j, h31 h31Var, e eVar, TLMethod_channels_editBanned tLMethod_channels_editBanned, boolean z) {
        this.d = pq7Var;
        this.b = j;
        this.e = h31Var;
        this.f = eVar;
        this.g = tLMethod_channels_editBanned;
        this.c = z;
    }
}
