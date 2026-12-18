package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class wx1 implements Runnable {
    public final byte a = 2;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public wx1(sr7 sr7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = sr7Var;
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
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.T0(true);
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null) {
                    yz1Var.setText("");
                }
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.o(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((sr7) obj2).T0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i = this.d;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ep7.s1(i).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(i).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || j88.p(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(kk.b).b != j)) {
                    int i2 = this.e + 1;
                    int[] iArr = j88.b;
                    if (i2 < iArr.length) {
                        cm.g3(new vx1(i, i2, j, str, z2), iArr[i2]);
                        return;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.D(i).B().i(tL_starGiftUnique);
                    afb.v(i, false).b0(tL_starGiftUnique);
                    it9.w0(i, tL_starGiftUnique);
                    return;
                }
                return;
        }
    }

    public wx1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public wx1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
