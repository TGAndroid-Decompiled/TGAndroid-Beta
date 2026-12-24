package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class zab implements fyc {
    public final byte a;
    public final meb b;

    public zab(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                meb mebVar = this.b;
                gx0 gx0Var = new gx0(mebVar, (Runnable) obj3, arrayList, (dyc) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !mebVar.V2.contains(starGift.slug) && (mebVar.W2.contains(starGift.slug) || mebVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(mebVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (arrayList2.isEmpty()) {
                    gx0Var.a(Boolean.TRUE);
                    return;
                } else {
                    mebVar.g2(arrayList2, 0, new n18(new boolean[]{false}, gx0Var, new int[]{arrayList2.size()}, (byte) 10));
                    return;
                }
        }
    }
}
