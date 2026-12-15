package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class yba extends FrameLayout {
    public final cyb a;
    public final TextView b;

    public yba(Context context, cyb cybVar) {
        super(context);
        int i;
        this.a = cybVar;
        izb.h(gyb.Y6, cybVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zu2.r(textView, 1, 14.0f);
        izb.X(textView, gyb.Z6, cybVar);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, l3f.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        izb.X(this.b, i, this.a);
    }
}
