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
public final class wm3 extends FrameLayout implements kvb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final tm c;
    public final db6 d;
    public final ImageView e;
    public final ImageView f;
    public final gf0 h;
    public final md0 n;
    public boolean r;

    public wm3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(ul.M(9.0f), ul.M(5.0f), ul.M(9.0f), ul.M(7.0f));
        md0 md0Var = new md0(context, false);
        this.n = md0Var;
        md0Var.setStepFactor(0.56790125f);
        md0Var.setVisibility(8);
        md0Var.setCount(0);
        gf0 gf0Var = new gf0(context);
        this.h = gf0Var;
        gf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (fg6.a0) {
            i = ul.M(24.0f);
        } else {
            i = 0;
        }
        if (fg6.a0) {
            M = 0;
        } else {
            M = ul.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        tm tmVar = new tm(context);
        this.c = tmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        tmVar.setEllipsize(truncateAt);
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setMaxLines(5);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(tmVar, n0f.p(-2, -2, 0.0f, i2 | 48));
        db6 db6Var = new db6(context, null);
        this.d = db6Var;
        db6Var.setTextSize(1, 13.0f);
        db6Var.setEllipsize(truncateAt);
        db6Var.setMaxLines(5);
        linearLayout.addView(db6Var, n0f.p(-1, -2, 0.0f, 48));
        yt7.i(tmVar);
        yt7.i(db6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (fg6.a0) {
            linearLayout2.addView(linearLayout, n0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(md0Var, n0f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(gf0Var, n0f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(gf0Var, n0f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(md0Var, n0f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, n0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, n0f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (fg6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, n0f.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        addView(imageView2, n0f.d(36, 36.0f, (fg6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        md0 md0Var = this.n;
        if (min != md0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            md0Var.setAvatarsTextSize(ul.M(22.0f));
            md0Var.setSize(ul.M(36.0f));
        } else {
            md0Var.setAvatarsTextSize(ul.M(20.0f));
            md0Var.setSize(ul.M(30.0f));
        }
        md0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        md0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = md0Var.getLayoutParams();
        if (min <= 1) {
            M = ul.M(36.0f);
        } else {
            M = ul.M(iq1.j(min, 1, 18, 30));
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
                md0Var.b(i3, i, tLObject);
            }
        }
        md0Var.a(false);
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
        tm tmVar = this.c;
        tmVar.setVisibility(i);
        tmVar.setText(charSequence);
        tmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = ul.M(24.0f);
        } else {
            i3 = 0;
        }
        if (fg6.a0) {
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
        Point point = ul.q;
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
        super.setOnClickListener(new og3(this, onClickListener, (byte) 7));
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
            i = svb.q7;
        } else {
            i = svb.G6;
        }
        this.c.setTextColor(svb.x0(null, i, false));
        int i2 = svb.y6;
        int x0 = svb.x0(null, i2, false);
        db6 db6Var = this.d;
        db6Var.setTextColor(x0);
        db6Var.setLinkTextColor(svb.x0(null, svb.Xc, false));
        int x02 = svb.x0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(x02, mode);
        int x03 = svb.x0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(x03, mode);
        imageView.setBackground(jvb.c(null, jvb.b(svb.x0(null, jvb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
