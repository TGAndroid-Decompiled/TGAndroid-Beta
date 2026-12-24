package defpackage;

import android.media.MediaRouter;
public final class z37 extends MediaRouter.VolumeCallback {
    public final y37 a;

    public z37(y37 y37Var) {
        this.a = y37Var;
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
