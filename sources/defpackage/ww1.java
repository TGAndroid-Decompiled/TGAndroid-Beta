package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class ww1 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public ww1(ak7 ak7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = ak7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        int[] iArr;
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView.g0 = null;
                chatActivityEnterView.Q0(true);
                vy1 vy1Var = chatActivityEnterView.F0;
                if (vy1Var != null) {
                    vy1Var.setText("");
                }
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.w(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((ak7) obj2).R0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.d;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    kh7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    kh7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || pz7.o(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(xj.b).b != j)) {
                    int i3 = this.e + 1;
                    if (i3 < pz7.b.length) {
                        pl.f3(new vw1(i2, i3, j, str, z2), iArr[i3]);
                        return;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.D(i2).B().i(tL_starGiftUnique);
                    o4b.v(i2, false).b0(tL_starGiftUnique);
                    ArrayList arrayList = ek9.c0;
                    if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                        boolean o = pz7.o(tL_starGiftUnique);
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            WeakReference weakReference = (WeakReference) obj3;
                            vj9 vj9Var = (vj9) weakReference.get();
                            if (vj9Var == null) {
                                arrayList.remove(weakReference);
                            } else {
                                ArrayList arrayList3 = vj9Var.e;
                                if (vj9Var.a == i2) {
                                    if (vj9Var.b.contains(Long.valueOf(tL_starGiftUnique.gift_id))) {
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < arrayList3.size()) {
                                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i5);
                                                if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                                    i5++;
                                                } else if (pz7.o(tL_starGiftUnique2)) {
                                                    if (!o) {
                                                        vj9Var.q(tL_starGiftUnique2);
                                                    } else {
                                                        arrayList3.set(i5, tL_starGiftUnique);
                                                        fkc fkcVar = vj9Var.d;
                                                        if (fkcVar != null) {
                                                            fkcVar.a(Boolean.FALSE);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ww1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public ww1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
