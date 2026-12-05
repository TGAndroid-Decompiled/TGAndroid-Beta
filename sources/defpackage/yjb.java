package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class yjb extends vjb {
    public final xjb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final zjb d;

    public yjb(zjb zjbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = zjbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        xjb xjbVar = new xjb(this, a.b, pl.p);
        this.a = xjbVar;
        xjbVar.setMaxWidth(pl.q.x);
        xjbVar.setIsVideo(false);
        xjbVar.d(nic.t0, tLObject.c);
        xjbVar.setText(tLObject.a());
        xjbVar.e(3, tL_mediaAreaWeather.color);
        xjbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        zjb zjbVar = this.d;
        double d = zjbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = zjbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + zjbVar.b), (float) (d4 + zjbVar.c));
        xjb xjbVar = this.a;
        float min = Math.min(f2 / ((xjbVar.getWidthInternal() - xjbVar.getPaddingLeft()) - xjbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((xjbVar.getHeightInternal() - xjbVar.getPaddingTop()) - xjbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - xjbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - xjbVar.getPaddingTop());
        xjbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        xjb xjbVar = this.a;
        if (z) {
            xjbVar.L = true;
            if (xjbVar.M) {
                xjbVar.s.I();
                return;
            } else {
                xjbVar.r.I();
                return;
            }
        }
        xjbVar.L = false;
        xjbVar.r.K();
        xjbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
