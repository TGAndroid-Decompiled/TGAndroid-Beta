package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class x29 implements qmc {
    public final byte a;
    public final c39 b;
    public final TL_stars.SavedStarGift c;

    public x29(c39 c39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = c39Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.a.e.b(new x29(c39Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                ipa ipaVar = c39Var.a;
                q6b q6bVar = ipaVar.e;
                int i = tL_starGiftCollection.collection_id;
                q6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                q6bVar.a(i, arrayList);
                ipaVar.f(true);
                usc uscVar = ipaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                uscVar.f(i2, ipaVar.e.f(i2) + 1);
                e eVar = ipaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                ipaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(fi6.a0(null, null, 2131750344, p4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
