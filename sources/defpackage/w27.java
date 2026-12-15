package defpackage;

import android.media.MediaRouter;
public final class w27 extends MediaRouter.VolumeCallback {
    public final v27 a;

    public w27(v27 v27Var) {
        this.a = v27Var;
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
