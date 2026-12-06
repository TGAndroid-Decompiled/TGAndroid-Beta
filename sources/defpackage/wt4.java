package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class wt4 extends FrameLayout implements wa4, kvb {
    public Runnable E;
    public long F;
    public final io G;
    public final ArrayList H;
    public final gwb I;
    public vt4 J;
    public int K;
    public final in0 a;
    public final in0 b;
    public final xa4 c;
    public final nvb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public lm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public wt4(Context context, nvb nvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, false);
        this.b = new in0(1, this, n63Var, 380L, true);
        this.c = new xa4(2, this, no.a, 280L);
        this.F = -1L;
        this.G = new io((int[]) null);
        this.H = new ArrayList();
        this.d = nvbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(ul.M(48.0f), 0, ul.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232529);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, n0f.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (fg6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, n0f.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231990);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new qj3(this, (byte) 20));
        if (fg6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, n0f.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        gwb gwbVar = new gwb((byte) 7, getContext(), this);
        this.I = gwbVar;
        gwbVar.setOrientation(0);
        gwbVar.setVisibility(0);
        addView(gwbVar, n0f.d(-2, 32.0f, (fg6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.Ni));
    }

    public final void b() {
        boolean z;
        n63 n63Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        in0 in0Var = this.a;
        if (i > 0 && z != in0Var.f) {
            if (z) {
                j = 380;
            }
            in0Var.d = j;
            xa4 xa4Var = in0Var.h;
            if (xa4Var != null) {
                xa4Var.d = j;
            }
            if (z) {
                n63Var = n63.h;
            } else {
                n63Var = n63.g;
            }
            in0Var.c = n63Var;
            if (xa4Var != null) {
                xa4Var.c = n63Var;
            }
        }
        in0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(ul.M(6.0f) + ((int) this.c.f), ul.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + ul.M(48.0f);
        if (!fg6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = ul.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((xk4) arrayList.get(i)).h) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                f();
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.w.draw(canvas);
        }
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.setBounds(getPaddingLeft() - ul.M(4.0f), getPaddingTop() - ul.M(4.0f), ul.M(4.0f) + (getWidth() - getPaddingRight()), ul.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xk4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f() {
        Integer num;
        boolean z;
        int i;
        int i2;
        ArrayList arrayList = this.H;
        boolean isEmpty = arrayList.isEmpty();
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new j7((byte) 1).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) n63.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        gwb gwbVar = this.I;
        TransitionManager.beginDelayedTransition(gwbVar, transitionSet);
        int i3 = 0;
        while (i3 < gwbVar.getChildCount()) {
            if (!arrayList2.remove(((s7) gwbVar.getChildAt(i3)).getFilter())) {
                gwbVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            xk4 xk4Var = (xk4) arrayList2.get(i4);
            xk4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(xk4Var);
            s7Var.setOnClickListener(new og3(this, s7Var, (byte) 15));
            boolean z2 = fg6.a0;
            if (z2) {
                i = 6;
            } else {
                i = 0;
            }
            if (z2) {
                i2 = 0;
            } else {
                i2 = 6;
            }
            gwbVar.addView(s7Var, n0f.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < gwbVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) gwbVar.getChildAt(i5);
            if (i5 == this.K) {
                z = true;
            } else {
                z = false;
            }
            s7Var2.setExpanded(z);
        }
        if (!isEmpty) {
            num = 1;
        } else {
            num = null;
        }
        gwbVar.setTag(num);
    }

    public final void g(xk4 xk4Var) {
        el3 el3Var;
        if (xk4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(xk4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            vt4 vt4Var = this.J;
            if (vt4Var != null && (el3Var = ((bl3) vt4Var).a.D0) != null) {
                el3Var.R(false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ct4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ct4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        lm0 lm0Var = this.s;
        boolean z2 = true;
        if (lm0Var != null && lm0Var.c != i2) {
            lm0Var.setAlpha(i2);
            z = true;
        } else {
            z = false;
        }
        Drawable drawable = this.w;
        if (drawable != null && drawable.getAlpha() != (i = 255 - i2)) {
            this.w.setAlpha(i);
        } else {
            z2 = z;
        }
        if (z2) {
            invalidate();
        }
    }

    public void setCloseButtonHideDuration(long j) {
        this.F = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(vt4 vt4Var) {
        this.J = vt4Var;
    }

    public void setupBlurredBackground(lm0 lm0Var) {
        er8.r(lm0Var, ul.M(20.0f), 4.0f);
        this.s = lm0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int r1;
        Drawable b0;
        nvb nvbVar = this.d;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        if (this.x) {
            b0 = svb.d0(ul.M(20.0f), svb.w0(svb.d6, nvbVar));
        } else {
            int M = ul.M(20.0f);
            if (this.y) {
                r1 = svb.w0(svb.d6, nvbVar);
            } else {
                int i = svb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                r1 = svb.r1(f, svb.w0(i, nvbVar));
            }
            b0 = svb.b0(M, r1);
        }
        this.w = b0;
        int i2 = svb.G6;
        int r12 = svb.r1(0.6f, svb.w0(i2, nvbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(r12, mode);
        int r13 = svb.r1(0.6f, svb.w0(i2, nvbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(r13, mode);
        imageView.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, ul.M(17.0f)));
        int r14 = svb.r1(0.5f, svb.w0(i2, nvbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(r14);
        n7Var.setTextColor(svb.w0(i2, nvbVar));
        n7Var.setCursorColor(svb.w0(svb.Ni, nvbVar));
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(svb.r1(0.6f, svb.w0(svb.G6, nvbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, ul.M(17.0f)));
            }
        }
        gwb gwbVar = this.I;
        int childCount2 = gwbVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (gwbVar.getChildAt(i4) instanceof s7) {
                ((s7) gwbVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void J(float f, int i) {
    }
}
