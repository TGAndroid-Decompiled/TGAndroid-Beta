package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class x22 extends FrameLayout implements tqb {
    public final wqb a;
    public final TextView b;
    public final TextView c;

    public x22(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setPadding(0, hm.L(42.0f), 0, hm.L(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.r(-1, -2, 17));
        df0 df0Var = new df0(context);
        df0Var.setImageDrawable(new q49(2131624315, hm.L(120.0f), hm.L(120.0f)));
        linearLayout.addView(df0Var, dve.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, dve.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.b.setTextColor(brb.v0(i, wqbVar));
        this.c.setTextColor(brb.v0(brb.y6, wqbVar));
    }
}
