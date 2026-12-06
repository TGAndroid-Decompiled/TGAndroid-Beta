package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class w09 implements mkc {
    public final byte a;
    public final b19 b;
    public final TL_stars.SavedStarGift c;

    public w09(b19 b19Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = b19Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                b19Var.a.e.b(new w09(b19Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mna mnaVar = b19Var.a;
                n4b n4bVar = mnaVar.e;
                int i = tL_starGiftCollection.collection_id;
                n4bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                n4bVar.a(i, arrayList);
                mnaVar.f(true);
                sqc sqcVar = mnaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                sqcVar.e(i2, mnaVar.e.f(i2) + 1);
                e eVar = mnaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                mnaVar.r();
                h41.b0(eVar).R(savedStarGift.gift.getDocument(), ul.U2(fg6.a0(null, null, 2131750347, m2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
