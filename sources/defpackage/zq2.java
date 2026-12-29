package defpackage;

import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class zq2 implements nbf {
    public final byte a;
    public final cr2 b;

    public zq2(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cr2Var.q.dismiss();
                cr2Var.q = null;
                cr2Var.r = 0;
                if (tL_error != null) {
                    cr2Var.c.g0(tL_error, false);
                    return;
                }
                br2 br2Var = cr2Var.h;
                if (br2Var != null) {
                    br2Var.close();
                    return;
                }
                return;
            case 1:
                v9d v9dVar = (v9d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cr2Var.m = false;
                if (v9dVar != null) {
                    cr2Var.j.addAll(v9dVar.requests);
                    String str = v9dVar.next_offset;
                    cr2Var.k = str;
                    cr2Var.l = v9dVar.total_count;
                    if (str == null) {
                        z = true;
                    }
                    cr2Var.n = z;
                    cr2Var.a();
                    br2 br2Var2 = cr2Var.h;
                    if (br2Var2 != null) {
                        br2Var2.O();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    cr2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
