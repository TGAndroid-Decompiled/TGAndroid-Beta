package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class zg6 extends d6 {
    public final lh6 a;

    public zg6(lh6 lh6Var) {
        this.a = lh6Var;
    }

    @Override
    public final void b(int i) {
        lh6 lh6Var = this.a;
        if (i == -1) {
            lh6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else if (i == 5) {
            lh6Var.C0(false);
        } else if (i == 6) {
            lh6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && lh6Var.F != null) {
            lh6Var.D0();
            w45 w45Var = lh6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            w45Var.j(i2);
        }
    }
}
