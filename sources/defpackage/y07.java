package defpackage;

import android.media.MediaRouter;
public final class y07 extends MediaRouter.VolumeCallback {
    public final x07 a;

    public y07(x07 x07Var) {
        this.a = x07Var;
    }

    @Override
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.a(routeInfo, i);
    }

    @Override
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.b(routeInfo, i);
    }
}
