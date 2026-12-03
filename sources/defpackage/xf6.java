package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class xf6 implements Runnable {
    public final byte a = 0;
    public final tg6 b;
    public final ug6 c;
    public final pd d;

    public xf6(tg6 tg6Var, pd pdVar, ug6 ug6Var) {
        this.b = tg6Var;
        this.d = pdVar;
        this.c = ug6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.d;
        ug6 ug6Var = this.c;
        tg6 tg6Var = this.b;
        switch (b) {
            case 0:
                pdVar.dismiss();
                tg6Var.presentFragment(ug6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(tg6Var.getParentActivity(), of6.D0().y).getFromLocationName(tg6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = tg6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        ug6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                ol.d3(new xf6(tg6Var, pdVar, ug6Var));
                return;
        }
    }

    public xf6(tg6 tg6Var, ug6 ug6Var, pd pdVar) {
        this.b = tg6Var;
        this.c = ug6Var;
        this.d = pdVar;
    }
}
