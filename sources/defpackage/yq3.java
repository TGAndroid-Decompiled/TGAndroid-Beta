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
public final class yq3 extends FrameLayout implements hrd {
    public final LinearLayout a;
    public final LinearLayout b;
    public final zn c;
    public final pj6 d;
    public final ImageView e;
    public final ImageView f;
    public final vg0 h;
    public final bf0 n;
    public boolean r;

    public yq3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(an.M(9.0f), an.M(5.0f), an.M(9.0f), an.M(7.0f));
        bf0 bf0Var = new bf0(context, false);
        this.n = bf0Var;
        bf0Var.setStepFactor(0.56790125f);
        bf0Var.setVisibility(8);
        bf0Var.setCount(0);
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        vg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (qo6.a0) {
            i = an.M(24.0f);
        } else {
            i = 0;
        }
        if (qo6.a0) {
            M = 0;
        } else {
            M = an.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        zn znVar = new zn(context);
        this.c = znVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        znVar.setEllipsize(truncateAt);
        znVar.setTextSize(1, 14.0f);
        znVar.setTypeface(an.o());
        znVar.setMaxLines(5);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(znVar, tzg.p(-2, -2, 0.0f, i2 | 48));
        pj6 pj6Var = new pj6(context, null);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setEllipsize(truncateAt);
        pj6Var.setMaxLines(5);
        linearLayout.addView(pj6Var, tzg.p(-1, -2, 0.0f, 48));
        e38.i(znVar);
        e38.i(pj6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (qo6.a0) {
            linearLayout2.addView(linearLayout, tzg.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(bf0Var, tzg.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(vg0Var, tzg.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(vg0Var, tzg.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(bf0Var, tzg.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, tzg.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, tzg.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230876);
        if (qo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, tzg.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232111);
        imageView2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        addView(imageView2, tzg.d(36, 36.0f, (qo6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        bf0 bf0Var = this.n;
        if (min != bf0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            bf0Var.setAvatarsTextSize(an.M(22.0f));
            bf0Var.setSize(an.M(36.0f));
        } else {
            bf0Var.setAvatarsTextSize(an.M(20.0f));
            bf0Var.setSize(an.M(30.0f));
        }
        bf0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        bf0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = bf0Var.getLayoutParams();
        if (min <= 1) {
            M = an.M(36.0f);
        } else {
            M = an.M(xr1.i(min, 1, 18, 30));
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
                bf0Var.b(i3, i, tLObject);
            }
        }
        bf0Var.a(false);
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
        zn znVar = this.c;
        znVar.setVisibility(i);
        znVar.setText(charSequence);
        znVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = an.M(24.0f);
        } else {
            i3 = 0;
        }
        if (qo6.a0) {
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
        Point point = an.q;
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
        super.setOnClickListener(new qk3(this, onClickListener, (byte) 7));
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
            i = ord.k7;
        } else {
            i = ord.A6;
        }
        this.c.setTextColor(ord.v0(null, i, false));
        int i2 = ord.s6;
        int v0 = ord.v0(null, i2, false);
        pj6 pj6Var = this.d;
        pj6Var.setTextColor(v0);
        pj6Var.setLinkTextColor(ord.v0(null, ord.Rc, false));
        int v02 = ord.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = ord.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(grd.c(null, grd.b(ord.v0(null, grd.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
