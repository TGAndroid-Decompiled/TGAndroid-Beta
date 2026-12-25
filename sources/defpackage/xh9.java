package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class xh9 extends LinearLayout implements w6c {
    public final byte a = 0;
    public final z6c b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public xh9(Activity activity, int i, long j, String str, z6c z6cVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = z6cVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(cn.M(1.66f), 1.0f);
        textView.setGravity(17);
        wh9 wh9Var = new wh9(activity, (byte) 0);
        this.d = wh9Var;
        wh9Var.setTextAlignment(4);
        wh9Var.setGravity(17);
        wh9Var.setTextSize(1, 12.0f);
        wh9Var.setLineSpacing(cn.M(2.0f), 1.0f);
        wh9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wh9Var.setMaxWidth(cn.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231616);
            textView.setText(uo6.M0(2131742242, null));
            wh9Var.setText(uo6.M0(2131742243, null));
            wh9Var.setMaxWidth(Math.min(cn.M(160.0f), ss5.a(wh9Var.getText(), wh9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231616);
            textView.setText(uo6.M0(2131752708, null));
            wh9Var.setText(uo6.M0(2131752709, null));
            wh9Var.setMaxWidth(Math.min(cn.M(160.0f), ss5.a(wh9Var.getText(), wh9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(uo6.M0(2131752776, null));
            wh9Var.setText(uo6.M0(2131752777, null));
            wh9Var.setMaxWidth(Math.min(cn.M(160.0f), ss5.a(wh9Var.getText(), wh9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231624);
                uh9 c = vh9.f(yuc.w0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(uo6.M0(2131752610, null));
                wh9Var.setMaxWidth(cn.M(208.0f));
                wh9Var.setTextAlignment(2);
                wh9Var.setGravity(3);
                wh9Var.setText(cn.W2(uo6.a0(null, null, 2131752612, str2)));
                wh9Var.setPadding(cn.M(28.0f), 0, 0, 0);
                wh9 wh9Var2 = new wh9(activity, (byte) 0);
                this.e = wh9Var2;
                wh9Var2.setMaxWidth(cn.M(208.0f));
                wh9Var2.setTextAlignment(2);
                wh9Var2.setGravity(3);
                wh9Var2.setTextSize(1, 13.0f);
                wh9Var2.setText(cn.W2(uo6.M0(2131752611, null)));
                wh9Var2.setPadding(cn.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, eff.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, eff.t(-2, -2, 49, 20, 0, 20, 6));
        addView(wh9Var, eff.t(-2, -2, 49, i3, 0, i3, ((wh9) this.e) == null ? 19 : 9));
        View view = (wh9) this.e;
        if (view != null) {
            addView(view, eff.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(d7c.A6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        z6c z6cVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                wh9 wh9Var = (wh9) view;
                if (textView2 != null && wh9Var != null) {
                    int i = d7c.Tc;
                    textView2.setTextColor(d7c.u0(i, z6cVar));
                    wh9Var.setTextColor(d7c.u0(i, z6cVar));
                    wh9 wh9Var2 = (wh9) textView;
                    if (wh9Var2 != null) {
                        wh9Var2.setTextColor(d7c.u0(i, z6cVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = d7c.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, z6cVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(d7c.u0(i2, z6cVar));
                textView.setTextColor(d7c.q1(0.75f, d7c.u0(i2, z6cVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public xh9(Context context, xv9 xv9Var, z6c z6cVar) {
        super(context);
        this.b = z6cVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, eff.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), eff.p(0, -2, 1.0f, 119));
        addView(textView2, eff.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(xv9Var.a);
        textView.setText(xv9Var.b);
        textView2.setText((CharSequence) xv9Var.c.get(0));
        updateColors();
    }
}
