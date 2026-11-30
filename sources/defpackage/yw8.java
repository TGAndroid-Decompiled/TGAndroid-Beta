package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class yw8 implements ngc {
    public final byte a;
    public final tx8 b;

    public yw8(tx8 tx8Var, byte b) {
        this.a = b;
        this.b = tx8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tx8 tx8Var = this.b;
        switch (b) {
            case 0:
                tx8Var.f(true);
                tmc tmcVar = tx8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                tmcVar.e(i, tx8Var.e.f(i) + 1);
                e eVar = tx8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                tx8Var.o();
                return;
            default:
                tx8Var.e.b(new yw8(tx8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
