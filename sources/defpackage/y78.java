package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class y78 implements rvc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final f6c f;
    public final String g;
    public final Runnable h;

    public y78(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, f6c f6cVar, String str, u8b u8bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = f6cVar;
        this.g = str;
        this.h = u8bVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                u8b u8bVar = (u8b) runnable;
                nd5 nd5Var = (nd5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                kk kkVar = kk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(kkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                nd5Var.h = walletonchaingiftactionchangeprice;
                nd5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                f6c f6cVar = this.f;
                i78 i78Var = new i78(context, i4, tL_starGiftUnique, f6cVar);
                String M0 = on6.M0(2131750189, null);
                String n = j88.n(j2);
                String str = this.g;
                i78Var.b1(cm.V2(on6.a0(null, null, 2131749560, str, n)), M0);
                String M02 = on6.M0(2131749439, null);
                SpannableStringBuilder o = j88.o(j2);
                q1c q1cVar = i78Var.X1;
                q1cVar.g(M02, o, null, null);
                j88.c(i78Var, j2, j88.h(tL_starGiftUnique), f6cVar);
                q1cVar.g(on6.M0(2131749444, null), j88.l(nd5Var.b), null, null);
                i78Var.Y0(on6.M0(2131750189, null));
                i78Var.o2 = 2131749519;
                i78Var.Z0(nd5Var);
                i78Var.X0(new m00(u8bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new pnc(tL_starGiftUnique, str, j2, (byte) 6), new w78(context, i4, f6cVar, i78Var, bool, (byte) 3));
                i78Var.show();
                return;
            default:
                u8b u8bVar2 = (u8b) runnable;
                nd5 nd5Var2 = (nd5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                nd5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                nd5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                f6c f6cVar2 = this.f;
                i78 i78Var2 = new i78(context2, i5, tL_starGiftUnique2, f6cVar2);
                if (bool2.booleanValue()) {
                    i = 2131749433;
                } else {
                    i = 2131749420;
                }
                String M03 = on6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749432;
                } else {
                    i2 = 2131749434;
                }
                int i6 = i2;
                String n2 = j88.n(j3);
                String str2 = this.g;
                i78Var2.b1(cm.V2(on6.a0(null, null, i6, str2, n2)), M03);
                String M04 = on6.M0(2131749439, null);
                SpannableStringBuilder o2 = j88.o(j3);
                q1c q1cVar2 = i78Var2.X1;
                q1cVar2.g(M04, o2, null, null);
                j88.c(i78Var2, j3, j88.h(tL_starGiftUnique2), f6cVar2);
                q1cVar2.g(on6.M0(2131749444, null), j88.l(nd5Var2.b), null, null);
                j88.b(i78Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749428;
                } else {
                    i3 = 2131749431;
                }
                i78Var2.a1(on6.M0(i3, null));
                i78Var2.Y0(on6.M0(2131749435, null));
                i78Var2.o2 = 2131749519;
                i78Var2.Z0(nd5Var2);
                i78Var2.X0(new cf(u8bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new a08(tL_starGiftUnique2, bool2, str2, (byte) 1), new w78(context2, i5, f6cVar2, i78Var2, bool2, (byte) 2));
                i78Var2.show();
                return;
        }
    }

    public y78(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, f6c f6cVar, String str, u8b u8bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = f6cVar;
        this.g = str;
        this.h = u8bVar;
    }
}
