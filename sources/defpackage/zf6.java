package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class zf6 implements Runnable {
    public final byte a = 0;
    public final vg6 b;
    public final wg6 c;
    public final qd d;

    public zf6(vg6 vg6Var, qd qdVar, wg6 wg6Var) {
        this.b = vg6Var;
        this.d = qdVar;
        this.c = wg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        wg6 wg6Var = this.c;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                qdVar.dismiss();
                vg6Var.presentFragment(wg6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(vg6Var.getParentActivity(), qf6.D0().y).getFromLocationName(vg6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = vg6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        wg6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                pl.e3(new zf6(vg6Var, qdVar, wg6Var));
                return;
        }
    }

    public zf6(vg6 vg6Var, wg6 wg6Var, qd qdVar) {
        this.b = vg6Var;
        this.c = wg6Var;
        this.d = qdVar;
    }
}
