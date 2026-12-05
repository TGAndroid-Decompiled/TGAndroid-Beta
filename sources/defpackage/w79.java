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
public final class w79 extends LinearLayout implements evb {
    public final byte a = 0;
    public final hvb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public w79(Activity activity, int i, long j, String str, hvb hvbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = hvbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(pl.M(1.66f), 1.0f);
        textView.setGravity(17);
        v79 v79Var = new v79(activity, (byte) 0);
        this.d = v79Var;
        v79Var.setTextAlignment(4);
        v79Var.setGravity(17);
        v79Var.setTextSize(1, 12.0f);
        v79Var.setLineSpacing(pl.M(2.0f), 1.0f);
        v79Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        v79Var.setMaxWidth(pl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(ag6.M0(2131742395, null));
            v79Var.setText(ag6.M0(2131742396, null));
            v79Var.setMaxWidth(Math.min(pl.M(160.0f), ok5.a(v79Var.getText(), v79Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(ag6.M0(2131752738, null));
            v79Var.setText(ag6.M0(2131752739, null));
            v79Var.setMaxWidth(Math.min(pl.M(160.0f), ok5.a(v79Var.getText(), v79Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(ag6.M0(2131752806, null));
            v79Var.setText(ag6.M0(2131752807, null));
            v79Var.setMaxWidth(Math.min(pl.M(160.0f), ok5.a(v79Var.getText(), v79Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                t79 c = u79.f(nic.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(ag6.M0(2131752640, null));
                v79Var.setMaxWidth(pl.M(208.0f));
                v79Var.setTextAlignment(2);
                v79Var.setGravity(3);
                v79Var.setText(pl.U2(ag6.a0(null, null, 2131752642, str2)));
                v79Var.setPadding(pl.M(28.0f), 0, 0, 0);
                v79 v79Var2 = new v79(activity, (byte) 0);
                this.e = v79Var2;
                v79Var2.setMaxWidth(pl.M(208.0f));
                v79Var2.setTextAlignment(2);
                v79Var2.setGravity(3);
                v79Var2.setTextSize(1, 13.0f);
                v79Var2.setText(pl.U2(ag6.M0(2131752641, null)));
                v79Var2.setPadding(pl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, j0f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, j0f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(v79Var, j0f.t(-2, -2, 49, i3, 0, i3, ((v79) this.e) == null ? 19 : 9));
        View view = (v79) this.e;
        if (view != null) {
            addView(view, j0f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(lvb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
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
        hvb hvbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                v79 v79Var = (v79) view;
                if (textView2 != null && v79Var != null) {
                    int i = lvb.Zc;
                    textView2.setTextColor(lvb.v0(i, hvbVar));
                    v79Var.setTextColor(lvb.v0(i, hvbVar));
                    v79 v79Var2 = (v79) textView;
                    if (v79Var2 != null) {
                        v79Var2.setTextColor(lvb.v0(i, hvbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = lvb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(lvb.v0(i2, hvbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(lvb.v0(i2, hvbVar));
                textView.setTextColor(lvb.p1(0.75f, lvb.v0(i2, hvbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public w79(Context context, bm9 bm9Var, hvb hvbVar) {
        super(context);
        this.b = hvbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, j0f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), j0f.p(0, -2, 1.0f, 119));
        addView(textView2, j0f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(bm9Var.a);
        textView.setText(bm9Var.b);
        textView2.setText((CharSequence) bm9Var.c.get(0));
        updateColors();
    }
}
