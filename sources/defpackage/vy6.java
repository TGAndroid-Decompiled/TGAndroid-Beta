package defpackage;

import android.media.MediaRouter;
public final class vy6 extends MediaRouter.VolumeCallback {
    public final uy6 a;

    public vy6(uy6 uy6Var) {
        this.a = uy6Var;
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
