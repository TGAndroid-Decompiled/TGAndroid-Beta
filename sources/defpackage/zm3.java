package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class zm3 extends FrameLayout implements bwb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final zm c;
    public final hc6 d;
    public final ImageView e;
    public final ImageView f;
    public final lf0 h;
    public final rd0 n;
    public boolean r;

    public zm3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(am.M(9.0f), am.M(5.0f), am.M(9.0f), am.M(7.0f));
        rd0 rd0Var = new rd0(context, false);
        this.n = rd0Var;
        rd0Var.setStepFactor(0.56790125f);
        rd0Var.setVisibility(8);
        rd0Var.setCount(0);
        lf0 lf0Var = new lf0(context);
        this.h = lf0Var;
        lf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (jh6.a0) {
            i = am.M(24.0f);
        } else {
            i = 0;
        }
        if (jh6.a0) {
            M = 0;
        } else {
            M = am.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        zm zmVar = new zm(context);
        this.c = zmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        zmVar.setEllipsize(truncateAt);
        zmVar.setTextSize(1, 14.0f);
        zmVar.setTypeface(am.o());
        zmVar.setMaxLines(5);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(zmVar, b1f.p(-2, -2, 0.0f, i2 | 48));
        hc6 hc6Var = new hc6(context, null);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setEllipsize(truncateAt);
        hc6Var.setMaxLines(5);
        linearLayout.addView(hc6Var, b1f.p(-1, -2, 0.0f, 48));
        ru7.i(zmVar);
        ru7.i(hc6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (jh6.a0) {
            linearLayout2.addView(linearLayout, b1f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(rd0Var, b1f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(lf0Var, b1f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(lf0Var, b1f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(rd0Var, b1f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, b1f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, b1f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (jh6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, b1f.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232106);
        imageView2.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        addView(imageView2, b1f.d(36, 36.0f, (jh6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int size;
        boolean z;
        int i2;
        int M;
        TLObject tLObject;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        int min = Math.min(3, size);
        rd0 rd0Var = this.n;
        if (min != rd0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            rd0Var.setAvatarsTextSize(am.M(22.0f));
            rd0Var.setSize(am.M(36.0f));
        } else {
            rd0Var.setAvatarsTextSize(am.M(20.0f));
            rd0Var.setSize(am.M(30.0f));
        }
        rd0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        rd0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = rd0Var.getLayoutParams();
        if (min <= 1) {
            M = am.M(36.0f);
        } else {
            M = am.M(kq1.j(min, 1, 18, 30));
        }
        layoutParams.width = M;
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            for (int i3 = 0; i3 < 3; i3++) {
                if (i3 >= arrayList.size()) {
                    tLObject = null;
                } else {
                    tLObject = (TLObject) arrayList.get(i3);
                }
                rd0Var.b(i3, i, tLObject);
            }
        }
        rd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        this.r = z2;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        zm zmVar = this.c;
        zmVar.setVisibility(i);
        zmVar.setText(charSequence);
        zmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = am.M(24.0f);
        } else {
            i3 = 0;
        }
        if (jh6.a0) {
            i4 = i3;
            i3 = 0;
        } else {
            i4 = 0;
        }
        this.b.setPadding(i4, 0, i3, 0);
        updateColors();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Point point = am.q;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        LinearLayout linearLayout = this.b;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(linearLayout.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight(), 1073741824));
        this.f.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.n.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.h.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.e.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(new sg3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.r) {
            i = jwb.q7;
        } else {
            i = jwb.G6;
        }
        this.c.setTextColor(jwb.x0(null, i, false));
        int i2 = jwb.y6;
        int x0 = jwb.x0(null, i2, false);
        hc6 hc6Var = this.d;
        hc6Var.setTextColor(x0);
        hc6Var.setLinkTextColor(jwb.x0(null, jwb.Xc, false));
        int x02 = jwb.x0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(x02, mode);
        int x03 = jwb.x0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(x03, mode);
        imageView.setBackground(awb.c(null, awb.b(jwb.x0(null, awb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
