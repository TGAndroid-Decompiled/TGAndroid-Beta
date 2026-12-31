package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zg9 extends LinearLayout {
    public final TextView a;

    public zg9(Context context, wue wueVar) {
        super(context);
        setOrientation(1);
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageDrawable(new a79(2131624332, pm.M(130.0f), pm.M(130.0f)));
        addView(wf0Var, g2i.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, ave.u6, wueVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, g2i.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
