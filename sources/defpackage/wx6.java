package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class wx6 extends MediaRouter2$ControllerCallback {
    public final by6 a;

    public wx6(by6 by6Var) {
        this.a = by6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
