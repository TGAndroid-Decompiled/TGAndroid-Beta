package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class wd6 implements Runnable {
    public final byte a = 0;
    public final se6 b;
    public final te6 c;
    public final ie d;

    public wd6(se6 se6Var, ie ieVar, te6 te6Var) {
        this.b = se6Var;
        this.d = ieVar;
        this.c = te6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie ieVar = this.d;
        te6 te6Var = this.c;
        se6 se6Var = this.b;
        switch (b) {
            case 0:
                ieVar.dismiss();
                se6Var.presentFragment(te6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(se6Var.getParentActivity(), nd6.D0().y).getFromLocationName(se6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = se6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        te6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                hm.c3(new wd6(se6Var, ieVar, te6Var));
                return;
        }
    }

    public wd6(se6 se6Var, te6 te6Var, ie ieVar) {
        this.b = se6Var;
        this.c = te6Var;
        this.d = ieVar;
    }
}
