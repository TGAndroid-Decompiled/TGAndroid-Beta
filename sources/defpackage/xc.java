package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class xc extends ViewGroup {
    public final TextView a;
    public final TextView b;
    public boolean c;
    public final yc d;

    public xc(yc ycVar, Context context) {
        super(context);
        this.d = ycVar;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setSingleLine();
        textView2.setGravity(16);
        addView(textView2);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M = cn.M(10.0f);
        int M2 = cn.M(6.83f);
        int i6 = i4 - i2;
        int i7 = i3 - i;
        boolean z2 = xo6.a0;
        TextView textView = this.a;
        int measuredWidth = textView.getMeasuredWidth();
        if (z2) {
            i5 = (i7 - M) - measuredWidth;
        } else {
            i5 = M;
        }
        int measuredHeight = textView.getMeasuredHeight();
        int i8 = (i6 - measuredHeight) / 2;
        textView.layout(i5, i8, textView.getMeasuredWidth() + i5, measuredHeight + i8);
        int i9 = measuredWidth + M2 + M;
        TextView textView2 = this.b;
        if (textView2.getVisibility() != 8) {
            if (this.c) {
                int measuredWidth2 = textView2.getMeasuredWidth();
                if (z2) {
                    i9 = (i7 - i9) - measuredWidth2;
                }
                int measuredHeight2 = textView2.getMeasuredHeight();
                int i10 = (i6 - measuredHeight2) / 2;
                textView2.layout(i9, i10, textView2.getMeasuredWidth() + i9, measuredHeight2 + i10);
                return;
            }
            textView2.layout(0, 0, 0, 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int M = cn.M(10.0f);
        int M2 = cn.M(6.83f);
        boolean z = true;
        int i3 = M << 1;
        int min = Math.min(this.d.e, View.MeasureSpec.getSize(i)) - i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        this.c = false;
        TextView textView = this.b;
        int visibility = textView.getVisibility();
        TextView textView2 = this.a;
        if (visibility != 8) {
            textView2.measure(0, makeMeasureSpec);
            textView.measure(0, makeMeasureSpec);
            if (textView.getMeasuredWidth() + textView2.getMeasuredWidth() + M2 > min) {
                z = false;
            }
            this.c = z;
            if (z) {
                min -= textView.getMeasuredWidth() + M2;
                i3 += textView.getMeasuredWidth() + M2;
            } else {
                textView.measure(1073741824, makeMeasureSpec);
            }
        }
        textView2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(48.0f), min), Integer.MIN_VALUE), makeMeasureSpec);
        setMeasuredDimension(textView2.getMeasuredWidth() + i3, size);
    }
}
