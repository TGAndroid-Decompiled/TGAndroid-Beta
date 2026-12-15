package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class w3d extends LinearLayout implements vxb {
    public final yxb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public w3d(Context context, yxb yxbVar) {
        super(context);
        setOrientation(0);
        this.a = yxbVar;
        setPadding(bm.M(20.0f), 0, bm.M(13.0f), 0);
        LinearLayout i = ps9.i(context, 1);
        i.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(i, h3f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmono.ttf"));
        TextView m = ct8.m(i, textView, h3f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, h3f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, h3f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.b.setTextColor(cyb.u0(i, yxbVar));
        int i2 = cyb.t6;
        this.c.setTextColor(cyb.u0(i2, yxbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(cyb.u0(i2, yxbVar), PorterDuff.Mode.SRC_IN));
    }
}
