package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class yz6 extends MediaRouter2$ControllerCallback {
    public final d07 a;

    public yz6(d07 d07Var) {
        this.a = d07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
