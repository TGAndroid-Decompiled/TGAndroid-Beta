package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import java.util.HashMap;
public abstract class y27 extends cj9 {
    public s37 v;
    public final ImageButton w;
    public final MediaRouteVolumeSlider x;
    public final g37 y;

    public y27(g37 g37Var, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        super(view);
        int color;
        int color2;
        this.y = g37Var;
        this.w = imageButton;
        this.x = mediaRouteVolumeSlider;
        Context context = g37Var.E;
        Drawable a = q5e.a(context, 2131232008);
        if (d8f.h(context)) {
            a.setTint(context.getColor(2131099765));
        }
        imageButton.setImageDrawable(a);
        if (d8f.h(context)) {
            color = context.getColor(2131099757);
            color2 = context.getColor(2131099755);
        } else {
            color = context.getColor(2131099756);
            color2 = context.getColor(2131099754);
        }
        mediaRouteVolumeSlider.a(color, color2);
    }

    public final void t(s37 s37Var) {
        boolean z;
        this.v = s37Var;
        int i = s37Var.p;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ImageButton imageButton = this.w;
        imageButton.setActivated(z);
        imageButton.setOnClickListener(new h6(this, (byte) 10));
        s37 s37Var2 = this.v;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.x;
        mediaRouteVolumeSlider.setTag(s37Var2);
        mediaRouteVolumeSlider.setMax(s37Var.q);
        mediaRouteVolumeSlider.setProgress(i);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.y.L);
    }

    public final void u(boolean z) {
        ImageButton imageButton = this.w;
        if (imageButton.isActivated() == z) {
            return;
        }
        imageButton.setActivated(z);
        HashMap hashMap = this.y.O;
        if (z) {
            hashMap.put(this.v.c, Integer.valueOf(this.x.getProgress()));
        } else {
            hashMap.remove(this.v.c);
        }
    }
}
