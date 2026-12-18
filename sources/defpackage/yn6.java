package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class yn6 implements Runnable {
    public final byte a = 0;
    public final uo6 b;
    public final vo6 c;
    public final ee d;

    public yn6(uo6 uo6Var, ee eeVar, vo6 vo6Var) {
        this.b = uo6Var;
        this.d = eeVar;
        this.c = vo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.d;
        vo6 vo6Var = this.c;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                eeVar.dismiss();
                uo6Var.presentFragment(vo6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(uo6Var.getParentActivity(), on6.D0().y).getFromLocationName(uo6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = uo6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        vo6Var.L0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                cm.f3(new yn6(uo6Var, eeVar, vo6Var));
                return;
        }
    }

    public yn6(uo6 uo6Var, vo6 vo6Var, ee eeVar) {
        this.b = uo6Var;
        this.c = vo6Var;
        this.d = eeVar;
    }
}
