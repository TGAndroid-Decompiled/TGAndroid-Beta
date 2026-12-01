package defpackage;

import android.media.MediaRouter;
public final class xj8 extends dz6 {
    public final MediaRouter.RouteInfo a;

    public xj8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
