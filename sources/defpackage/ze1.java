package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ze1 extends xh9 {
    @Override
    public final void b(MediaError mediaError) {
        mf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        mf4.b("onStatusUpdated");
        fp.E();
    }
}
