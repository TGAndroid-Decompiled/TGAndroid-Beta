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
public final class zn3 extends FrameLayout implements rle {
    public final LinearLayout a;
    public final LinearLayout b;
    public final mn c;
    public final od6 d;
    public final ImageView e;
    public final ImageView f;
    public final cg0 h;
    public final ie0 n;
    public boolean r;

    public zn3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(nm.M(9.0f), nm.M(5.0f), nm.M(9.0f), nm.M(7.0f));
        ie0 ie0Var = new ie0(context, false);
        this.n = ie0Var;
        ie0Var.setStepFactor(0.56790125f);
        ie0Var.setVisibility(8);
        ie0Var.setCount(0);
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        cg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (fj6.a0) {
            i = nm.M(24.0f);
        } else {
            i = 0;
        }
        if (fj6.a0) {
            M = 0;
        } else {
            M = nm.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        mn mnVar = new mn(context);
        this.c = mnVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        mnVar.setEllipsize(truncateAt);
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setMaxLines(5);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(mnVar, euh.p(-2, -2, 0.0f, i2 | 48));
        od6 od6Var = new od6(context, null);
        this.d = od6Var;
        od6Var.setTextSize(1, 13.0f);
        od6Var.setEllipsize(truncateAt);
        od6Var.setMaxLines(5);
        linearLayout.addView(od6Var, euh.p(-1, -2, 0.0f, 48));
        ex7.i(mnVar);
        ex7.i(od6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (fj6.a0) {
            linearLayout2.addView(linearLayout, euh.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(ie0Var, euh.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(cg0Var, euh.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(cg0Var, euh.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(ie0Var, euh.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, euh.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, euh.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230876);
        if (fj6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, euh.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232111);
        imageView2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        addView(imageView2, euh.d(36, 36.0f, (fj6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        ie0 ie0Var = this.n;
        if (min != ie0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            ie0Var.setAvatarsTextSize(nm.M(22.0f));
            ie0Var.setSize(nm.M(36.0f));
        } else {
            ie0Var.setAvatarsTextSize(nm.M(20.0f));
            ie0Var.setSize(nm.M(30.0f));
        }
        ie0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ie0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = ie0Var.getLayoutParams();
        if (min <= 1) {
            M = nm.M(36.0f);
        } else {
            M = nm.M(oq1.i(min, 1, 18, 30));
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
                ie0Var.b(i3, i, tLObject);
            }
        }
        ie0Var.a(false);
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
        mn mnVar = this.c;
        mnVar.setVisibility(i);
        mnVar.setText(charSequence);
        mnVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = nm.M(24.0f);
        } else {
            i3 = 0;
        }
        if (fj6.a0) {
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
        Point point = nm.q;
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
        super.setOnClickListener(new vh3(this, onClickListener, (byte) 7));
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
            i = yle.k7;
        } else {
            i = yle.A6;
        }
        this.c.setTextColor(yle.v0(null, i, false));
        int i2 = yle.s6;
        int v0 = yle.v0(null, i2, false);
        od6 od6Var = this.d;
        od6Var.setTextColor(v0);
        od6Var.setLinkTextColor(yle.v0(null, yle.Rc, false));
        int v02 = yle.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = yle.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(qle.c(null, qle.b(yle.v0(null, qle.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
