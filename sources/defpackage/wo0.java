package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class wo0 implements mkc {
    public final byte a;
    public final dp0 b;

    public wo0(dp0 dp0Var, byte b) {
        this.a = b;
        this.b = dp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dp0 dp0Var = this.b;
        switch (b) {
            case 0:
                Void r6 = (Void) obj;
                dp0Var.dismiss();
                ul.f3(new uo0(dp0Var, (byte) 2), 220L);
                return;
            case 1:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 2:
                dp0Var.e2 = dp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                dp0Var.a1(true, true);
                dp0Var.Z0(true);
                return;
            case 3:
                Void r62 = (Void) obj;
                dp0Var.dismiss();
                ul.f3(new uo0(dp0Var, (byte) 1), 220L);
                return;
            case 4:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
            case 5:
                ArrayList arrayList = dp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                dp0Var.a1(true, true);
                return;
            default:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                return;
        }
    }
}
