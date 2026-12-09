package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class y3d extends FrameLayout implements fwb {
    public final iwb a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;

    public y3d(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(10.0f));
        addView(lf0Var, k1f.d(28, 28.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.d(-1, -2.0f, 23, 62.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = js8.m(linearLayout, textView, k1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.c.setTextColor(nwb.w0(i, iwbVar));
        this.d.setTextColor(nwb.w0(nwb.z6, iwbVar));
    }
}
