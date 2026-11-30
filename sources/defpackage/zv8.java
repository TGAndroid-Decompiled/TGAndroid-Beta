package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zv8 implements gfc {
    public final byte a;
    public final gw8 b;
    public final TL_stars.SavedStarGift c;

    public zv8(gw8 gw8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = gw8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        gw8 gw8Var = this.b;
        switch (b) {
            case 0:
                gw8Var.a.e.b(new zv8(gw8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                pia piaVar = gw8Var.a;
                mza mzaVar = piaVar.e;
                int i = tL_starGiftCollection.collection_id;
                mzaVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                mzaVar.a(i, arrayList);
                piaVar.f(true);
                llc llcVar = piaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                llcVar.e(i2, piaVar.e.f(i2) + 1);
                e eVar = piaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                piaVar.o();
                e31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131750346, kxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
