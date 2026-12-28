package defpackage;

import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class yq2 implements w7f {
    public final byte a;
    public final br2 b;

    public yq2(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                br2Var.q.dismiss();
                br2Var.q = null;
                br2Var.r = 0;
                if (tL_error != null) {
                    br2Var.c.g0(tL_error, false);
                    return;
                }
                ar2 ar2Var = br2Var.h;
                if (ar2Var != null) {
                    ar2Var.close();
                    return;
                }
                return;
            case 1:
                b7d b7dVar = (b7d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                br2Var.m = false;
                if (b7dVar != null) {
                    br2Var.j.addAll(b7dVar.requests);
                    String str = b7dVar.next_offset;
                    br2Var.k = str;
                    br2Var.l = b7dVar.total_count;
                    if (str == null) {
                        z = true;
                    }
                    br2Var.n = z;
                    br2Var.a();
                    ar2 ar2Var2 = br2Var.h;
                    if (ar2Var2 != null) {
                        ar2Var2.O();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    br2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
