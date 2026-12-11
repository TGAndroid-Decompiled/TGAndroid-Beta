package defpackage;

import android.media.MediaRouter;
public final class ym8 extends h17 {
    public final MediaRouter.RouteInfo a;

    public ym8(MediaRouter.RouteInfo routeInfo) {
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
