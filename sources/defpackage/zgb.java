package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
public final class zgb extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final ld0 b;
    public final xf0 c;
    public final xf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final mi6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public zgb(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        ga1 ga1Var = new ga1(this, context, f6cVar);
        addView(ga1Var, zdf.p(72, -1, 0.0f, 115));
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setRoundRadius(cm.M(46.0f));
        ga1Var.addView(xf0Var, zdf.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new ld0((f6c) null);
        xf0 xf0Var2 = new xf0(context);
        this.c = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(46.0f));
        ga1Var.addView(xf0Var2, zdf.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, zdf.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(cm.o());
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = zdf.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        mi6 mi6Var = new mi6(context, null);
        this.n = mi6Var;
        m7c.X(mi6Var, i2, f6cVar);
        mi6Var.setTextSize(1, 13.0f);
        mi6Var.setEllipsize(truncateAt);
        mi6Var.setSingleLine(true);
        linearLayout.addView(mi6Var, zdf.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, zdf.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(cm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, zdf.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = y40.e(context, 2131232790);
        e.setBounds(0, 0, cm.M(21.0f), cm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        mq2 mq2Var = new mq2(0, y40.e(context, 2131231970));
        mq2Var.d = false;
        mq2Var.c(cm.M(18.0f));
        mq2Var.s = cm.M(0.5f);
        spannableString2.setSpan(mq2Var, 0, spannableString2.length(), 33);
    }

    public static pq2 a(int i, String str) {
        if (i != 44) {
            return lqa.a(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        pq2 pq2Var = (pq2) hashMap.get(str);
        if (pq2Var == null) {
            HashMap hashMap2 = I;
            pq2 a = lqa.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return pq2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.y) {
            f = 71.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }
}
