package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class vw1 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public vw1(en7 en7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = en7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int i = ChatActivityEnterView.V7;
                chatActivityEnterView.g0 = null;
                chatActivityEnterView.R0(true);
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null) {
                    ty1Var.setText("");
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.u(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((en7) obj2).T0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.d;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pk7.u1(i2).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(i2).f4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || l38.p(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(jk.b).b != j)) {
                    int i3 = this.e + 1;
                    int[] iArr = l38.b;
                    if (i3 < iArr.length) {
                        bm.h3(new uw1(i2, i3, j, str, z2), iArr[i3]);
                        return;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.F(i2).D().j(tL_starGiftUnique);
                    a9b.v(i2, false).b0(tL_starGiftUnique);
                    ho9.q0(i2, tL_starGiftUnique);
                    return;
                }
                return;
        }
    }

    public vw1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public vw1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
