package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class zea extends LinearLayout {
    public TextView a;
    public n86 b;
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
        n86 n86Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(nd6.a0(null, null, 2131752089, yqb.k(new StringBuilder("+"), ye7.t1(i2).Y1(Long.valueOf(aec.h(i2).n)).phone, o98.f())));
            String M0 = nd6.M0(2131752088, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new ibc(nd6.M0(2131752087, null), (spb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            n86Var.setText(spannableStringBuilder);
            textView.setText(nd6.M0(2131752085, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131752086, null));
        } else if (i == 1) {
            textView2.setText(nd6.M0(2131742402, null));
            n86Var.setText(nd6.M0(2131742401, null));
            textView.setText(nd6.M0(2131742399, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131742400, null));
        } else if (i == 2) {
            textView2.setText(nd6.M0(2131749265, null));
            n86Var.setText(nd6.M0(2131749266, null));
            textView.setText(nd6.M0(2131749267, null));
            textView3.setVisibility(8);
        }
    }
}
