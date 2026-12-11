package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class z0b implements ud {
    public final byte a;
    public final d3b b;
    public final TL_stars.TL_starGiftUnique c;

    public z0b(d3b d3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                u11 h = ceVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = d3bVar.q1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(d3bVar.a).sendRequest(updatestargiftprice, new fv8(d3bVar, h, tL_starGiftUnique, (byte) 18));
                return;
            default:
                Context context = d3bVar.getContext();
                v11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
