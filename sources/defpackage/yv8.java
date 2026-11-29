package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class yv8 implements rfc {
    public final byte a;
    public final uw8 b;

    public yv8(uw8 uw8Var, byte b) {
        this.a = b;
        this.b = uw8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uw8 uw8Var = this.b;
        switch (b) {
            case 0:
                uw8Var.f(true);
                wlc wlcVar = uw8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                wlcVar.e(i, uw8Var.e.f(i) + 1);
                e eVar = uw8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).n3(true);
                }
                uw8Var.o();
                return;
            default:
                uw8Var.e.b(new yv8(uw8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
