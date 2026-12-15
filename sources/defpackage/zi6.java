package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class zi6 extends d6 {
    public final lj6 a;

    public zi6(lj6 lj6Var) {
        this.a = lj6Var;
    }

    @Override
    public final void b(int i) {
        lj6 lj6Var = this.a;
        if (i == -1) {
            lj6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if (i == 5) {
            lj6Var.D0(false);
        } else if (i == 6) {
            lj6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && lj6Var.F != null) {
            lj6Var.E0();
            q65 q65Var = lj6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            q65Var.j(i2);
        }
    }
}
