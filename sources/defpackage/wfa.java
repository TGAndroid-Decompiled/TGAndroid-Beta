package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class wfa extends LinearLayout {
    public TextView a;
    public aa6 b;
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
        aa6 aa6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(rf6.a0(null, null, 2131752079, loa.m(new StringBuilder("+"), gg7.w1(i2).b2(Long.valueOf(zhf.h(i2).n)).phone, oc8.g())));
            String M0 = rf6.M0(2131752078, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new eff(rf6.M0(2131752077, null), (qte) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            aa6Var.setText(spannableStringBuilder);
            textView.setText(rf6.M0(2131752075, null));
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131752076, null));
        } else if (i == 1) {
            textView2.setText(rf6.M0(2131742112, null));
            aa6Var.setText(rf6.M0(2131742111, null));
            textView.setText(rf6.M0(2131742109, null));
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131742110, null));
        } else if (i == 2) {
            textView2.setText(rf6.M0(2131749185, null));
            aa6Var.setText(rf6.M0(2131749186, null));
            textView.setText(rf6.M0(2131749187, null));
            textView3.setVisibility(8);
        }
    }
}
