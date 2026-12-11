package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class zja extends LinearLayout {
    public TextView a;
    public hc6 b;
    public TextView c;
    public TextView d;
    public int e;
    public int f;

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setType(int i) {
        int i2 = this.f;
        TextView textView = this.c;
        hc6 hc6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(jh6.a0(null, null, 2131752115, gwb.k(new StringBuilder("+"), li7.s1(i2).X1(Long.valueOf(djc.h(i2).n)).phone, qe8.g())));
            String M0 = jh6.M0(2131752114, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new kgc(jh6.M0(2131752113, null), (bvb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            hc6Var.setText(spannableStringBuilder);
            textView.setText(jh6.M0(2131752111, null));
            textView3.setVisibility(0);
            textView3.setText(jh6.M0(2131752112, null));
        } else if (i == 1) {
            textView2.setText(jh6.M0(2131742280, null));
            hc6Var.setText(jh6.M0(2131742279, null));
            textView.setText(jh6.M0(2131742277, null));
            textView3.setVisibility(0);
            textView3.setText(jh6.M0(2131742278, null));
        } else if (i == 2) {
            textView2.setText(jh6.M0(2131749273, null));
            hc6Var.setText(jh6.M0(2131749274, null));
            textView.setText(jh6.M0(2131749275, null));
            textView3.setVisibility(8);
        }
    }
}
