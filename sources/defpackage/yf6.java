package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class yf6 implements Runnable {
    public final byte a = 0;
    public final ug6 b;
    public final vg6 c;
    public final pd d;

    public yf6(ug6 ug6Var, pd pdVar, vg6 vg6Var) {
        this.b = ug6Var;
        this.d = pdVar;
        this.c = vg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.d;
        vg6 vg6Var = this.c;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                pdVar.dismiss();
                ug6Var.presentFragment(vg6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(ug6Var.getParentActivity(), pf6.D0().y).getFromLocationName(ug6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = ug6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        vg6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                ol.d3(new yf6(ug6Var, pdVar, vg6Var));
                return;
        }
    }

    public yf6(ug6 ug6Var, vg6 vg6Var, pd pdVar) {
        this.b = ug6Var;
        this.c = vg6Var;
        this.d = pdVar;
    }
}
