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
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131743532, null));
        linearLayout.addView(textView, tye.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(ol.O(2.0f), 1.0f);
        linearLayout.addView(textView2, tye.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), tye.p(-2, 1, 17.0f, 1));
        wec wecVar = new wec(activity);
        this.d = wecVar;
        wecVar.setPadding(ol.M(10.0f), ol.M(5.0f), ol.M(10.0f), ol.M(7.0f));
        wecVar.setTypeface(ol.o());
        wecVar.setTextSize(1, 14.22f);
        wecVar.setText(pf6.M0(2131743551, null));
        linearLayout2.addView(wecVar, tye.o(-2, 30));
        linearLayout2.addView(new Space(activity), tye.p(-2, 1, 17.0f, 1));
        wec wecVar2 = new wec(activity);
        this.e = wecVar2;
        wecVar2.setPadding(ol.M(10.0f), ol.M(5.0f), ol.M(10.0f), ol.M(7.0f));
        wecVar2.setTypeface(ol.o());
        wecVar2.setTextSize(1, 14.22f);
        wecVar2.setText(pf6.M0(2131743541, null));
        linearLayout2.addView(wecVar2, tye.o(-2, 30));
        linearLayout2.addView(new Space(activity), tye.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, tye.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, tye.e(-1, -1, 119));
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
        return z00.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = ol.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.q.y, Integer.MIN_VALUE);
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
            textView2.setTextColor(xtb.w0(null, xtb.G6, false));
            textView.setTextColor(xtb.w0(null, xtb.y6, false));
            int i = xtb.I6;
            wecVar.setTextColor(xtb.w0(null, i, false));
            int w0 = xtb.w0(null, i, false);
            float f2 = 0.15f;
            if (xtb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = xtb.p1(f, w0);
            if (wecVar.getBackground() != null) {
                if (p1 != this.f) {
                    xtb.F1(wecVar.getBackground(), p1, true);
                }
            } else {
                wecVar.setBackground(xtb.f0(p1, 7, ol.M(8.0f)));
            }
            int i2 = xtb.q7;
            wecVar2.setTextColor(xtb.w0(null, i2, false));
            int w02 = xtb.w0(null, i2, false);
            if (xtb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = xtb.p1(f2, w02);
            if (wecVar2.getBackground() != null) {
                if (p12 != this.h) {
                    xtb.F1(wecVar2.getBackground(), p12, true);
                }
            } else {
                wecVar2.setBackground(xtb.f0(p12, 7, ol.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
