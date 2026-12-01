package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vvc extends FrameLayout implements vsb {
    public final ysb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public vvc(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setPadding(gl.M(36.0f), gl.M(8.0f), gl.M(36.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, uxe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        et2.s(textView, 1, 14.0f);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, uxe.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.z6));
    }

    @Override
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(ctb.v0(i, ysbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(ctb.v0(i, ysbVar));
        this.d.setTextColor(ctb.v0(ctb.z6, ysbVar));
    }
}
