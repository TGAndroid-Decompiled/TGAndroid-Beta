package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class wuf implements nbf {
    public final byte a;
    public final gvf b;

    public wuf(gvf gvfVar, byte b) {
        this.a = b;
        this.b = gvfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        gvf gvfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                gvfVar.y0((x4d) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    gvfVar.i0 = wallettransaction.fee;
                    gvfVar.L0();
                    return;
                }
                return;
            case 2:
                x4d x4dVar = (x4d) obj;
                gvfVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    gvfVar.finishFragment();
                    return;
                }
                gvfVar.e = x4dVar;
                if (x4dVar != null) {
                    gvfVar.h = x4dVar.address;
                }
                xa xaVar = gvfVar.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                gvfVar.K0();
                gvfVar.A0();
                puf pufVar = gvfVar.w;
                if (pufVar != null) {
                    pufVar.a(gvfVar.f, gvfVar.h);
                    return;
                }
                return;
            case 3:
                gvfVar.k0 = (String) obj;
                gvfVar.l0 = ((Boolean) obj2).booleanValue();
                gvfVar.T.setText(gvfVar.k0);
                TextView textView = gvfVar.T;
                if (!TextUtils.isEmpty(gvfVar.k0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                gvfVar.M0();
                return;
            default:
                gvfVar.k0 = (String) obj;
                gvfVar.l0 = ((Boolean) obj2).booleanValue();
                gvfVar.T.setText(gvfVar.k0);
                TextView textView2 = gvfVar.T;
                if (!TextUtils.isEmpty(gvfVar.k0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                gvfVar.M0();
                return;
        }
    }
}
