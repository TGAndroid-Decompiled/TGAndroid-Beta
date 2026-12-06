package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class w95 extends FrameLayout implements kvb {
    public static final int h = 0;
    public final tm a;
    public final gj b;
    public final FrameLayout.LayoutParams c;
    public final nvb d;
    public int e;
    public boolean f;

    public w95(int i, nvb nvbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = nvbVar;
        qwb.h(svb.e7, nvbVar, this);
        tm tmVar = new tm(getContext());
        this.a = tmVar;
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        int i5 = svb.f7;
        qwb.X(tmVar, i5, nvbVar);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        tmVar.setGravity(i2 | 16);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(tmVar, n0f.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        gj gjVar = new gj(getContext(), true, true, true, (byte) 2);
        this.b = gjVar;
        gjVar.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        gjVar.b(0.9f, 420L, n63.h);
        gjVar.setTextSize(ul.M(14.0f));
        qwb.U(gjVar, i5, nvbVar);
        if (fg6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        gjVar.setGravity(i4);
        FrameLayout.LayoutParams d = n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(gjVar, d);
        WeakHashMap weakHashMap = gpc.a;
        new uoc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        gj gjVar = this.b;
        gjVar.c(charSequence, true, true);
        gjVar.setOnClickListener(onClickListener);
        gjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        gj gjVar = this.b;
        gjVar.c(charSequence2, false, true);
        gjVar.setOnClickListener(onClickListener);
        gjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(this.e), 1073741824));
    }

    public void setLayerHeight(int i) {
        this.e = i;
        requestLayout();
    }

    public void setNoBackground(boolean z) {
        this.f = z;
        updateColors();
    }

    public void setRightText(CharSequence charSequence) {
        gj gjVar = this.b;
        gjVar.c(charSequence, true, true);
        gjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = ul.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = ul.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        gj gjVar = this.b;
        gjVar.setVisibility(8);
        gjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        tm tmVar = this.a;
        nvb nvbVar = this.d;
        qwb.X(tmVar, i, nvbVar);
        qwb.U(this.b, i, nvbVar);
    }

    @Override
    public final void updateColors() {
        int w0;
        boolean z = this.f;
        nvb nvbVar = this.d;
        if (z) {
            w0 = 0;
        } else {
            w0 = svb.w0(svb.e7, nvbVar);
        }
        setBackgroundColor(w0);
        int i = svb.f7;
        this.a.setTextColor(svb.w0(i, nvbVar));
        this.b.setTextColor(svb.w0(i, nvbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public w95(Context context, nvb nvbVar) {
        this(16, nvbVar, context);
    }
}
