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
public class zt4 extends FrameLayout implements za4, bwb {
    public Runnable E;
    public long F;
    public final po G;
    public final ArrayList H;
    public final xwb I;
    public yt4 J;
    public int K;
    public final on0 a;
    public final on0 b;
    public final ab4 c;
    public final ewb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public rm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public zt4(Context context, ewb ewbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, false);
        this.b = new on0(1, this, r63Var, 380L, true);
        this.c = new ab4(2, this, uo.a, 280L);
        this.F = -1L;
        this.G = new po((int[]) null);
        this.H = new ArrayList();
        this.d = ewbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(am.M(48.0f), 0, am.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232531);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, b1f.d(24, 24.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        if (jh6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(linearLayout, b1f.d(-2, -1.0f, i3 | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231992);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new jh3(this, (byte) 21));
        if (jh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView2, b1f.d(24, 24.0f, i4 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        xwb xwbVar = new xwb((byte) 7, getContext(), this);
        this.I = xwbVar;
        xwbVar.setOrientation(0);
        xwbVar.setVisibility(0);
        addView(xwbVar, b1f.d(-2, 32.0f, (jh6.a0 ? 5 : 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.Ni));
    }

    public final void b() {
        boolean z;
        r63 r63Var;
        if (!this.n && this.r.length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        long j = this.F;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        on0 on0Var = this.a;
        if (i > 0 && z != on0Var.f) {
            if (z) {
                j = 380;
            }
            on0Var.d = j;
            ab4 ab4Var = on0Var.h;
            if (ab4Var != null) {
                ab4Var.d = j;
            }
            if (z) {
                r63Var = r63.h;
            } else {
                r63Var = r63.g;
            }
            on0Var.c = r63Var;
            if (ab4Var != null) {
                ab4Var.c = r63Var;
            }
        }
        on0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(am.M(6.0f) + ((int) this.c.f), am.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + am.M(48.0f);
        if (!jh6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = am.Q;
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
                if (((bl4) arrayList.get(i)).h) {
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
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.setBounds(getPaddingLeft() - am.M(4.0f), getPaddingTop() - am.M(4.0f), am.M(4.0f) + (getWidth() - getPaddingRight()), am.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((bl4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) r63.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, (byte) 1));
        xwb xwbVar = this.I;
        TransitionManager.beginDelayedTransition(xwbVar, transitionSet);
        int i3 = 0;
        while (i3 < xwbVar.getChildCount()) {
            if (!arrayList2.remove(((s7) xwbVar.getChildAt(i3)).getFilter())) {
                xwbVar.removeViewAt(i3);
                i3--;
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            bl4 bl4Var = (bl4) arrayList2.get(i4);
            bl4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(bl4Var);
            s7Var.setOnClickListener(new sg3(this, s7Var, (byte) 15));
            boolean z2 = jh6.a0;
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
            xwbVar.addView(s7Var, b1f.t(-2, -1, 0, i, 0, i2, 0));
        }
        for (int i5 = 0; i5 < xwbVar.getChildCount(); i5++) {
            s7 s7Var2 = (s7) xwbVar.getChildAt(i5);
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
        xwbVar.setTag(num);
    }

    public final void g(bl4 bl4Var) {
        hl3 hl3Var;
        if (bl4Var.h) {
            ArrayList arrayList = this.H;
            arrayList.remove(bl4Var);
            int i = this.K;
            if (i < 0 || i > arrayList.size() - 1) {
                this.K = arrayList.size() - 1;
            }
            f();
            yt4 yt4Var = this.J;
            if (yt4Var != null && (hl3Var = ((el3) yt4Var).a.D0) != null) {
                hl3Var.Q(false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            gt4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            gt4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        rm0 rm0Var = this.s;
        boolean z2 = true;
        if (rm0Var != null && rm0Var.c != i2) {
            rm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(yt4 yt4Var) {
        this.J = yt4Var;
    }

    public void setupBlurredBackground(rm0 rm0Var) {
        zr8.r(rm0Var, am.M(20.0f), 4.0f);
        this.s = rm0Var;
    }

    @Override
    public final void updateColors() {
        boolean o;
        float f;
        int r1;
        Drawable b0;
        ewb ewbVar = this.d;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        if (this.x) {
            b0 = jwb.d0(am.M(20.0f), jwb.w0(jwb.d6, ewbVar));
        } else {
            int M = am.M(20.0f);
            if (this.y) {
                r1 = jwb.w0(jwb.d6, ewbVar);
            } else {
                int i = jwb.G6;
                if (o) {
                    f = 0.07f;
                } else {
                    f = 0.05f;
                }
                r1 = jwb.r1(f, jwb.w0(i, ewbVar));
            }
            b0 = jwb.b0(M, r1);
        }
        this.w = b0;
        int i2 = jwb.G6;
        int r12 = jwb.r1(0.6f, jwb.w0(i2, ewbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(r12, mode);
        int r13 = jwb.r1(0.6f, jwb.w0(i2, ewbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(r13, mode);
        imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, am.M(17.0f)));
        int r14 = jwb.r1(0.5f, jwb.w0(i2, ewbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(r14);
        n7Var.setTextColor(jwb.w0(i2, ewbVar));
        n7Var.setCursorColor(jwb.w0(jwb.Ni, ewbVar));
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(jwb.r1(0.6f, jwb.w0(jwb.G6, ewbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, am.M(17.0f)));
            }
        }
        xwb xwbVar = this.I;
        int childCount2 = xwbVar.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            if (xwbVar.getChildAt(i4) instanceof s7) {
                ((s7) xwbVar.getChildAt(i4)).updateColors();
            }
        }
        invalidate();
    }

    @Override
    public final void I(float f, int i) {
    }
}
