package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class yx8 implements phc {
    public final byte a;
    public final ty8 b;

    public yx8(ty8 ty8Var, byte b) {
        this.a = b;
        this.b = ty8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.f(true);
                tnc tncVar = ty8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                tncVar.e(i, ty8Var.e.f(i) + 1);
                e eVar = ty8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                ty8Var.o();
                return;
            default:
                ty8Var.e.b(new yx8(ty8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
