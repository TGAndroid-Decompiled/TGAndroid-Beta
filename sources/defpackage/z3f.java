package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class z3f extends FrameLayout implements tie {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final y3f d;
    public final y3f e;
    public int f;
    public int h;

    public z3f(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131743340, null));
        linearLayout.addView(textView, nqh.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(nm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, nqh.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), nqh.p(-2, 1, 17.0f, 1));
        y3f y3fVar = new y3f(activity);
        this.d = y3fVar;
        y3fVar.setPadding(nm.M(10.0f), nm.M(5.0f), nm.M(10.0f), nm.M(7.0f));
        y3fVar.setTypeface(nm.o());
        y3fVar.setTextSize(1, 14.22f);
        y3fVar.setText(ki6.M0(2131743359, null));
        linearLayout2.addView(y3fVar, nqh.o(-2, 30));
        linearLayout2.addView(new Space(activity), nqh.p(-2, 1, 17.0f, 1));
        y3f y3fVar2 = new y3f(activity);
        this.e = y3fVar2;
        y3fVar2.setPadding(nm.M(10.0f), nm.M(5.0f), nm.M(10.0f), nm.M(7.0f));
        y3fVar2.setTypeface(nm.o());
        y3fVar2.setTextSize(1, 14.22f);
        y3fVar2.setText(ki6.M0(2131743349, null));
        linearLayout2.addView(y3fVar2, nqh.o(-2, 30));
        linearLayout2.addView(new Space(activity), nqh.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, nqh.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, nqh.e(-1, -1, 119));
        updateColors();
    }

    public static String a(v3f v3fVar) {
        if (v3fVar == null) {
            return "";
        }
        String str = v3fVar.f;
        String valueOf = String.valueOf(v3fVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return h50.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = nm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        y3f y3fVar;
        y3f y3fVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (y3fVar = this.d) != null && (y3fVar2 = this.e) != null) {
            textView2.setTextColor(aje.v0(null, aje.A6, false));
            textView.setTextColor(aje.v0(null, aje.s6, false));
            int i = aje.C6;
            y3fVar.setTextColor(aje.v0(null, i, false));
            int v0 = aje.v0(null, i, false);
            float f2 = 0.15f;
            if (aje.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int q1 = aje.q1(f, v0);
            if (y3fVar.getBackground() != null) {
                if (q1 != this.f) {
                    aje.G1(y3fVar.getBackground(), q1, true);
                }
            } else {
                y3fVar.setBackground(aje.d0(q1, 7, nm.M(8.0f)));
            }
            int i2 = aje.k7;
            y3fVar2.setTextColor(aje.v0(null, i2, false));
            int v02 = aje.v0(null, i2, false);
            if (aje.I.o()) {
                f2 = 0.3f;
            }
            int q12 = aje.q1(f2, v02);
            if (y3fVar2.getBackground() != null) {
                if (q12 != this.h) {
                    aje.G1(y3fVar2.getBackground(), q12, true);
                }
            } else {
                y3fVar2.setBackground(aje.d0(q12, 7, nm.M(8.0f)));
            }
            this.f = q1;
            this.h = q12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
