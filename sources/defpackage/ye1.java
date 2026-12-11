package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ye1 extends oh9 {
    @Override
    public final void b(MediaError mediaError) {
        lf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        lf4.b("onStatusUpdated");
        fp.E();
    }
}
