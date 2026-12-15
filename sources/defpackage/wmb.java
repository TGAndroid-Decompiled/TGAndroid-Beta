package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class wmb extends tmb {
    public final vmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final xmb d;

    public wmb(xmb xmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = xmbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        vmb vmbVar = new vmb(this, a.b, bm.p);
        this.a = vmbVar;
        vmbVar.setMaxWidth(bm.q.x);
        vmbVar.setIsVideo(false);
        vmbVar.d(ilc.t0, tLObject.c);
        vmbVar.setText(tLObject.a());
        vmbVar.e(3, tL_mediaAreaWeather.color);
        vmbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        xmb xmbVar = this.d;
        double d = xmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = xmbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + xmbVar.b), (float) (d4 + xmbVar.c));
        vmb vmbVar = this.a;
        float min = Math.min(f2 / ((vmbVar.getWidthInternal() - vmbVar.getPaddingLeft()) - vmbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((vmbVar.getHeightInternal() - vmbVar.getPaddingTop()) - vmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - vmbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - vmbVar.getPaddingTop());
        vmbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        vmb vmbVar = this.a;
        if (z) {
            vmbVar.L = true;
            if (vmbVar.M) {
                vmbVar.s.I();
                return;
            } else {
                vmbVar.r.I();
                return;
            }
        }
        vmbVar.L = false;
        vmbVar.r.K();
        vmbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
