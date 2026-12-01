package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class xdc extends FrameLayout implements ssb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final wdc d;
    public final wdc e;
    public int f;
    public int h;

    public xdc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131743538, null));
        linearLayout.addView(textView, rxe.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(gl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, rxe.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), rxe.p(-2, 1, 17.0f, 1));
        wdc wdcVar = new wdc(activity);
        this.d = wdcVar;
        wdcVar.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        wdcVar.setTypeface(gl.o());
        wdcVar.setTextSize(1, 14.22f);
        wdcVar.setText(ue6.M0(2131743557, null));
        linearLayout2.addView(wdcVar, rxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), rxe.p(-2, 1, 17.0f, 1));
        wdc wdcVar2 = new wdc(activity);
        this.e = wdcVar2;
        wdcVar2.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        wdcVar2.setTypeface(gl.o());
        wdcVar2.setTextSize(1, 14.22f);
        wdcVar2.setText(ue6.M0(2131743547, null));
        linearLayout2.addView(wdcVar2, rxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), rxe.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, rxe.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, rxe.e(-1, -1, 119));
        updateColors();
    }

    public static String a(udc udcVar) {
        if (udcVar == null) {
            return "";
        }
        String str = udcVar.f;
        String valueOf = String.valueOf(udcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return m00.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = gl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        wdc wdcVar;
        wdc wdcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (wdcVar = this.d) != null && (wdcVar2 = this.e) != null) {
            textView2.setTextColor(zsb.w0(null, zsb.G6, false));
            textView.setTextColor(zsb.w0(null, zsb.y6, false));
            int i = zsb.I6;
            wdcVar.setTextColor(zsb.w0(null, i, false));
            int w0 = zsb.w0(null, i, false);
            float f2 = 0.15f;
            if (zsb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = zsb.p1(f, w0);
            if (wdcVar.getBackground() != null) {
                if (p1 != this.f) {
                    zsb.F1(wdcVar.getBackground(), p1, true);
                }
            } else {
                wdcVar.setBackground(zsb.f0(p1, 7, gl.M(8.0f)));
            }
            int i2 = zsb.q7;
            wdcVar2.setTextColor(zsb.w0(null, i2, false));
            int w02 = zsb.w0(null, i2, false);
            if (zsb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = zsb.p1(f2, w02);
            if (wdcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    zsb.F1(wdcVar2.getBackground(), p12, true);
                }
            } else {
                wdcVar2.setBackground(zsb.f0(p12, 7, gl.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
