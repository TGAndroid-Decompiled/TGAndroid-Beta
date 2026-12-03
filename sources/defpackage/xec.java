package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class xec extends FrameLayout implements ptb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final wec d;
    public final wec e;
    public int f;
    public int h;

    public xec(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(qf6.M0(2131743530, null));
        linearLayout.addView(textView, sye.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(pl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, sye.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        wec wecVar = new wec(activity);
        this.d = wecVar;
        wecVar.setPadding(pl.M(10.0f), pl.M(5.0f), pl.M(10.0f), pl.M(7.0f));
        wecVar.setTypeface(pl.o());
        wecVar.setTextSize(1, 14.22f);
        wecVar.setText(qf6.M0(2131743549, null));
        linearLayout2.addView(wecVar, sye.o(-2, 30));
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        wec wecVar2 = new wec(activity);
        this.e = wecVar2;
        wecVar2.setPadding(pl.M(10.0f), pl.M(5.0f), pl.M(10.0f), pl.M(7.0f));
        wecVar2.setTypeface(pl.o());
        wecVar2.setTextSize(1, 14.22f);
        wecVar2.setText(qf6.M0(2131743539, null));
        linearLayout2.addView(wecVar2, sye.o(-2, 30));
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, sye.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, sye.e(-1, -1, 119));
        updateColors();
    }

    public static String a(uec uecVar) {
        if (uecVar == null) {
            return "";
        }
        String str = uecVar.f;
        String valueOf = String.valueOf(uecVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return a10.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = pl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        wec wecVar;
        wec wecVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (wecVar = this.d) != null && (wecVar2 = this.e) != null) {
            textView2.setTextColor(wtb.w0(null, wtb.G6, false));
            textView.setTextColor(wtb.w0(null, wtb.y6, false));
            int i = wtb.I6;
            wecVar.setTextColor(wtb.w0(null, i, false));
            int w0 = wtb.w0(null, i, false);
            float f2 = 0.15f;
            if (wtb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = wtb.p1(f, w0);
            if (wecVar.getBackground() != null) {
                if (p1 != this.f) {
                    wtb.F1(wecVar.getBackground(), p1, true);
                }
            } else {
                wecVar.setBackground(wtb.f0(p1, 7, pl.M(8.0f)));
            }
            int i2 = wtb.q7;
            wecVar2.setTextColor(wtb.w0(null, i2, false));
            int w02 = wtb.w0(null, i2, false);
            if (wtb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = wtb.p1(f2, w02);
            if (wecVar2.getBackground() != null) {
                if (p12 != this.h) {
                    wtb.F1(wecVar2.getBackground(), p12, true);
                }
            } else {
                wecVar2.setBackground(wtb.f0(p12, 7, pl.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
