package defpackage;

import android.media.MediaRouter;
public final class w17 extends MediaRouter.VolumeCallback {
    public final v17 a;

    public w17(v17 v17Var) {
        this.a = v17Var;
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
