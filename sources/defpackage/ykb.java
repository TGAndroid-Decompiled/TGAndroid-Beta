package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class ykb extends vkb {
    public final xkb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final zkb d;

    public ykb(zkb zkbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = zkbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        xkb xkbVar = new xkb(this, a.b, am.p);
        this.a = xkbVar;
        xkbVar.setMaxWidth(am.q.x);
        xkbVar.setIsVideo(false);
        xkbVar.d(djc.t0, tLObject.c);
        xkbVar.setText(tLObject.a());
        xkbVar.e(3, tL_mediaAreaWeather.color);
        xkbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        zkb zkbVar = this.d;
        double d = zkbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = zkbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + zkbVar.b), (float) (d4 + zkbVar.c));
        xkb xkbVar = this.a;
        float min = Math.min(f2 / ((xkbVar.getWidthInternal() - xkbVar.getPaddingLeft()) - xkbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((xkbVar.getHeightInternal() - xkbVar.getPaddingTop()) - xkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - xkbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - xkbVar.getPaddingTop());
        xkbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        xkb xkbVar = this.a;
        if (z) {
            xkbVar.L = true;
            if (xkbVar.M) {
                xkbVar.s.I();
                return;
            } else {
                xkbVar.r.I();
                return;
            }
        }
        xkbVar.L = false;
        xkbVar.r.K();
        xkbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
