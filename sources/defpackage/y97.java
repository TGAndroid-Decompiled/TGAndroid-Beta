package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class y97 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y97(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ga7 ga7Var = (ga7) frameLayout;
                Context context = (Context) obj3;
                la7 la7Var = (la7) obj2;
                la7 la7Var2 = (la7) obj;
                ma7 ma7Var = ga7Var.d0;
                o97 o97Var = ma7Var.d;
                if (!z) {
                    new h41(ma7Var, ma7Var.G).Q(2131624214, 36, ul.P2(fg6.M0(2131750536, null), -1, 0, new w97(ga7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = o97Var.k;
                o97Var.k = !z2;
                ma7Var.y = false;
                if (z2) {
                    o97Var.l = false;
                    if (la7Var != null) {
                        la7Var.a(false, true);
                    }
                }
                la7Var2.a(o97Var.k, true);
                ga7Var.i();
                ga7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                sy5 sy5Var = (sy5) obj;
                mna mnaVar = ((b19) frameLayout).a;
                if (!z) {
                    n4b n4bVar = mnaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    n4bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    n4bVar.a(i, arrayList);
                    h41.b0(mnaVar.a).R(savedStarGift.gift.getDocument(), ul.U2(fg6.a0(null, null, 2131750347, m2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    mnaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    h41.b0(mnaVar.a).R(savedStarGift.gift.getDocument(), ul.U2(fg6.a0(null, null, 2131749988, m2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                sy5Var.v();
                mnaVar.r();
                return;
        }
    }
}
