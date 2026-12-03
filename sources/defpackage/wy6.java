package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
import java.util.HashSet;
public final class wy6 extends ArrayAdapter {
    public final float a;
    public final xy6 b;

    public wy6(xy6 xy6Var, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.b = xy6Var;
        this.a = i0f.c(context);
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        int i3 = 0;
        xy6 xy6Var = this.b;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(2131492931, viewGroup, false);
        } else {
            xy6.o(xy6Var.f0, (LinearLayout) view.findViewById(2131296736));
            View findViewById = view.findViewById(2131296577);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            int i4 = xy6Var.e0;
            layoutParams.width = i4;
            layoutParams.height = i4;
            findViewById.setLayoutParams(layoutParams);
        }
        f07 f07Var = (f07) getItem(i);
        if (f07Var != null) {
            boolean z = f07Var.g;
            TextView textView = (TextView) view.findViewById(2131296566);
            textView.setEnabled(z);
            textView.setText(f07Var.d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(2131296578);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = xy6Var.V;
            int b = i0f.b(context);
            int i5 = 255;
            if (Color.alpha(b) != 255) {
                b = lo2.k(b, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.a(b, b);
            mediaRouteVolumeSlider.setTag(f07Var);
            xy6Var.i0.put(f07Var, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.b(!z);
            mediaRouteVolumeSlider.setEnabled(z);
            if (z) {
                if (xy6Var.P) {
                    if (f07Var.e() && !h07.g()) {
                        i2 = 0;
                    } else {
                        i2 = f07Var.o;
                    }
                    if (i2 == 1) {
                        mediaRouteVolumeSlider.setMax(f07Var.q);
                        mediaRouteVolumeSlider.setProgress(f07Var.p);
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(xy6Var.c0);
                    }
                }
                mediaRouteVolumeSlider.setMax(100);
                mediaRouteVolumeSlider.setProgress(100);
                mediaRouteVolumeSlider.setEnabled(false);
            }
            ImageView imageView = (ImageView) view.findViewById(2131296577);
            if (!z) {
                i5 = (int) (this.a * 255.0f);
            }
            imageView.setAlpha(i5);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(2131296736);
            if (xy6Var.a0.contains(f07Var)) {
                i3 = 4;
            }
            linearLayout.setVisibility(i3);
            HashSet hashSet = xy6Var.Y;
            if (hashSet != null && hashSet.contains(f07Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override
    public final boolean isEnabled(int i) {
        return false;
    }
}
