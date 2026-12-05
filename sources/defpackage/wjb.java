package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class wjb extends vjb {
    public final ihb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final ha9 c;
    public final zjb d;

    public wjb(zjb zjbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = zjbVar;
        ihb ihbVar = new ihb(null);
        this.a = ihbVar;
        ha9 ha9Var = new ha9(null);
        this.c = ha9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ihbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ihbVar.a();
        }
        ha9Var.i = true;
        ha9Var.e(nb9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        ha9 ha9Var = this.c;
        em emVar = ha9Var.b;
        if (emVar != null) {
            imageReceiver = emVar.k;
        } else {
            imageReceiver = ha9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            u89 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            zjb zjbVar = this.d;
            double d = zjbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + zjbVar.b);
            double d2 = zjbVar.c;
            double d3 = zjbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            ihb ihbVar = this.a;
            ihbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            ihbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = pl.Q;
            float height = (ihbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (ihbVar.getBounds().centerX() - height), (int) (ihbVar.getBounds().centerY() - height), (int) (ihbVar.getBounds().centerX() + height), (int) (ihbVar.getBounds().centerY() + height));
            ihbVar.c(1.0f);
            ihbVar.draw(canvas);
            ha9Var.c(rect);
            ha9Var.h = f;
            if (ihbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            ha9Var.d(i);
            ha9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        ha9 ha9Var = this.c;
        if (ha9Var.f == view) {
            return;
        }
        if (ha9Var.g) {
            ha9Var.b(false);
            ha9Var.f = view;
            ha9Var.b(true);
            return;
        }
        ha9Var.f = view;
    }
}
