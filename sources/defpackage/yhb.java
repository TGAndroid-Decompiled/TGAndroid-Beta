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
public final class yhb extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final yg0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final tj6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public yhb(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        db1 db1Var = new db1(this, context, z6cVar);
        addView(db1Var, eff.p(72, -1, 0.0f, 115));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(46.0f));
        db1Var.addView(yg0Var, eff.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new le0((z6c) null);
        yg0 yg0Var2 = new yg0(context);
        this.c = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(46.0f));
        db1Var.addView(yg0Var2, eff.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, eff.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(cn.o());
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = eff.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        tj6 tj6Var = new tj6(context, null);
        this.n = tj6Var;
        f8c.X(tj6Var, i2, z6cVar);
        tj6Var.setTextSize(1, 13.0f);
        tj6Var.setEllipsize(truncateAt);
        tj6Var.setSingleLine(true);
        linearLayout.addView(tj6Var, eff.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        f8c.X(textView2, d7c.t6, z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, eff.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, eff.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = y50.e(context, 2131232791);
        e.setBounds(0, 0, cn.M(21.0f), cn.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        nr2 nr2Var = new nr2(0, y50.e(context, 2131231971));
        nr2Var.d = false;
        nr2Var.c(cn.M(18.0f));
        nr2Var.s = cn.M(0.5f);
        spannableString2.setSpan(nr2Var, 0, spannableString2.length(), 33);
    }

    public static qr2 a(int i, String str) {
        if (i != 44) {
            return cra.a(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        qr2 qr2Var = (qr2) hashMap.get(str);
        if (qr2Var == null) {
            HashMap hashMap2 = I;
            qr2 a = cra.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return qr2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), d7c.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}
