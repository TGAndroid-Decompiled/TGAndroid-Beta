package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class wkb extends vkb {
    public final hib a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final nb9 c;
    public final zkb d;

    public wkb(zkb zkbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = zkbVar;
        hib hibVar = new hib(null);
        this.a = hibVar;
        nb9 nb9Var = new nb9(null);
        this.c = nb9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            hibVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            hibVar.a();
        }
        nb9Var.i = true;
        nb9Var.e(sc9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        nb9 nb9Var = this.c;
        pm pmVar = nb9Var.b;
        if (pmVar != null) {
            imageReceiver = pmVar.k;
        } else {
            imageReceiver = nb9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            z99 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            zkb zkbVar = this.d;
            double d = zkbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + zkbVar.b);
            double d2 = zkbVar.c;
            double d3 = zkbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            hib hibVar = this.a;
            hibVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            hibVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = am.Q;
            float height = (hibVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (hibVar.getBounds().centerX() - height), (int) (hibVar.getBounds().centerY() - height), (int) (hibVar.getBounds().centerX() + height), (int) (hibVar.getBounds().centerY() + height));
            hibVar.c(1.0f);
            hibVar.draw(canvas);
            nb9Var.c(rect);
            nb9Var.h = f;
            if (hibVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            nb9Var.d(i);
            nb9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        nb9 nb9Var = this.c;
        if (nb9Var.f == view) {
            return;
        }
        if (nb9Var.g) {
            nb9Var.b(false);
            nb9Var.f = view;
            nb9Var.b(true);
            return;
        }
        nb9Var.f = view;
    }
}
