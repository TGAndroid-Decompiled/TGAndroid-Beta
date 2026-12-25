package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class yha {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final zha e;

    public yha(zha zhaVar) {
        this.e = zhaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, gia giaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((giaVar.r || giaVar.S) && giaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = giaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), giaVar.f.w());
            giaVar.f.setAlpha(f);
            giaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
