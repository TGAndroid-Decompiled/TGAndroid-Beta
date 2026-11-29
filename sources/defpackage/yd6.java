package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yd6 implements pfc, fe {
    public final byte a;
    public final se6 b;

    public yd6(se6 se6Var, byte b) {
        this.a = b;
        this.b = se6Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        se6 se6Var = this.b;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ebcVar.d;
        if (i != 1 && ebcVar.c != se6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(se6Var.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131752643, null);
                alertDialog$Builder.a.U = nd6.M0(2131752644, null);
                alertDialog$Builder.j(nd6.M0(2131746016, null), new yd6(se6Var, (byte) 3));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                se6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (se6Var.x != null && ebcVar.c != se6Var.f) {
            se6Var.x = null;
            se6Var.a.g3.O(true);
        } else {
            te6 te6Var = new te6(8);
            TLRPC.GeoPoint geoPoint = se6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = se6Var.y;
                TLRPC.GeoPoint geoPoint2 = se6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                te6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            te6Var.M0 = new z44(se6Var, te6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(se6Var.y)) {
                ie ieVar = new ie(3, null, se6Var.getParentActivity());
                ieVar.j0 = false;
                ieVar.q(200L);
                Utilities.g.c(new wd6(se6Var, te6Var, ieVar));
                return;
            }
            se6Var.presentFragment(te6Var);
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        se6 se6Var = this.b;
        switch (b) {
            case 1:
                se6Var.b0();
                return;
            case 2:
                se6Var.finishFragment();
                return;
            default:
                se6Var.b.b(true);
                TLRPC.UserFull Z1 = se6Var.getMessagesController().Z1(se6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Z1 != null) {
                    Z1.business_location = null;
                    Z1.flags2 &= -3;
                }
                se6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new fe6(se6Var, (byte) 1));
                return;
        }
    }
}
