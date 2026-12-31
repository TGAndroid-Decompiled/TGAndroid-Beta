package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class zy4 extends yy4 {
    public final az4 r;

    public zy4(az4 az4Var, wue wueVar) {
        super(wueVar);
        this.r = az4Var;
    }

    @Override
    public final void E() {
        String M0;
        az4 az4Var = this.r;
        String str = az4Var.U1;
        if ((str == null || str.isEmpty()) && az4Var.R1.to_id == -1) {
            M0 = rf6.M0(2131753289, null);
        } else {
            M0 = rf6.M0(2131753288, null);
        }
        new j41(az4Var.c, az4Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        az4 az4Var = this.r;
        bqd bqdVar = az4Var.R1;
        e eVar = az4Var.q1;
        az4Var.dismiss();
        if (tLObject instanceof iqb) {
            eVar.presentFragment(wu1.ra(-((iqb) tLObject).id));
        } else if (tLObject instanceof s8d) {
            eVar.presentFragment(wu1.ra(((s8d) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -nth.n(bqdVar.from_id));
            bundle.putInt("message_id", bqdVar.giveaway_msg_id);
            eVar.presentFragment(new wu1(bundle));
        }
    }
}
