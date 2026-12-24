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
public final class xi9 extends LinearLayout implements e8c {
    public final byte a = 0;
    public final h8c b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public xi9(Activity activity, int i, long j, String str, h8c h8cVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = h8cVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(cn.M(1.66f), 1.0f);
        textView.setGravity(17);
        wi9 wi9Var = new wi9(activity, (byte) 0);
        this.d = wi9Var;
        wi9Var.setTextAlignment(4);
        wi9Var.setGravity(17);
        wi9Var.setTextSize(1, 12.0f);
        wi9Var.setLineSpacing(cn.M(2.0f), 1.0f);
        wi9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wi9Var.setMaxWidth(cn.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231616);
            textView.setText(xo6.M0(2131742239, null));
            wi9Var.setText(xo6.M0(2131742240, null));
            wi9Var.setMaxWidth(Math.min(cn.M(160.0f), ws5.a(wi9Var.getText(), wi9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231616);
            textView.setText(xo6.M0(2131752708, null));
            wi9Var.setText(xo6.M0(2131752709, null));
            wi9Var.setMaxWidth(Math.min(cn.M(160.0f), ws5.a(wi9Var.getText(), wi9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(xo6.M0(2131752776, null));
            wi9Var.setText(xo6.M0(2131752777, null));
            wi9Var.setMaxWidth(Math.min(cn.M(160.0f), ws5.a(wi9Var.getText(), wi9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231624);
                ui9 c = vi9.f(hwc.w0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(xo6.M0(2131752610, null));
                wi9Var.setMaxWidth(cn.M(208.0f));
                wi9Var.setTextAlignment(2);
                wi9Var.setGravity(3);
                wi9Var.setText(cn.W2(xo6.a0(null, null, 2131752612, str2)));
                wi9Var.setPadding(cn.M(28.0f), 0, 0, 0);
                wi9 wi9Var2 = new wi9(activity, (byte) 0);
                this.e = wi9Var2;
                wi9Var2.setMaxWidth(cn.M(208.0f));
                wi9Var2.setTextAlignment(2);
                wi9Var2.setGravity(3);
                wi9Var2.setTextSize(1, 13.0f);
                wi9Var2.setText(cn.W2(xo6.M0(2131752611, null)));
                wi9Var2.setPadding(cn.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, mgf.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, mgf.t(-2, -2, 49, 20, 0, 20, 6));
        addView(wi9Var, mgf.t(-2, -2, 49, i3, 0, i3, ((wi9) this.e) == null ? 19 : 9));
        View view = (wi9) this.e;
        if (view != null) {
            addView(view, mgf.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(l8c.A6));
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
        h8c h8cVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                wi9 wi9Var = (wi9) view;
                if (textView2 != null && wi9Var != null) {
                    int i = l8c.Tc;
                    textView2.setTextColor(l8c.u0(i, h8cVar));
                    wi9Var.setTextColor(l8c.u0(i, h8cVar));
                    wi9 wi9Var2 = (wi9) textView;
                    if (wi9Var2 != null) {
                        wi9Var2.setTextColor(l8c.u0(i, h8cVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = l8c.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(l8c.u0(i2, h8cVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(l8c.u0(i2, h8cVar));
                textView.setTextColor(l8c.q1(0.75f, l8c.u0(i2, h8cVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public xi9(Context context, xw9 xw9Var, h8c h8cVar) {
        super(context);
        this.b = h8cVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, mgf.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), mgf.p(0, -2, 1.0f, 119));
        addView(textView2, mgf.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(xw9Var.a);
        textView.setText(xw9Var.b);
        textView2.setText((CharSequence) xw9Var.c.get(0));
        updateColors();
    }
}
