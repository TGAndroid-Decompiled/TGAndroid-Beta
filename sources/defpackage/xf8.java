package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class xf8 extends FrameLayout {
    public static final Rect f0 = new Rect();
    public boolean E;
    public int F;
    public boolean G;
    public final boolean H;
    public hu6 I;
    public lu6 J;
    public final Paint K;
    public AnimatorSet L;
    public final iwb M;
    public wxa N;
    public vxa O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    private Path T;
    public Bitmap U;
    public Float V;
    public float W;
    public final tf8 a;
    public vf8 a0;
    public final i46 b;
    public SpannableString b0;
    public final FrameLayout c;
    public SpannableString c0;
    public final mi2 d;
    public int d0;
    public final ImageView e;
    public boolean e0;
    public final TextView f;
    public final uf8 h;
    public AnimatorSet n;
    public boolean r;
    public boolean s;
    public final o28 w;
    public boolean x;
    public wf8 y;

    public xf8(Context context, iwb iwbVar) {
        super(context);
        this.w = new o28(this, (byte) 18);
        this.H = true;
        this.K = new Paint();
        this.T = new Path();
        this.W = 1.0f;
        this.d0 = -1;
        this.M = iwbVar;
        setWillNotDraw(false);
        i46 i46Var = new i46((byte) 9, context, this);
        this.b = i46Var;
        addView(i46Var, k1f.c(80.0f, 80));
        tf8 tf8Var = new tf8(this, context);
        this.a = tf8Var;
        tf8Var.setBlurAllowed(true);
        i46Var.addView(tf8Var, k1f.c(-1.0f, -1));
        uf8 uf8Var = new uf8(context, (byte) 0);
        uf8Var.b = new RectF();
        this.h = uf8Var;
        uf8Var.setWillNotDraw(false);
        uf8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        i46Var.addView(uf8Var, k1f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232575);
        uf8Var.addView(imageView, k1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        uf8Var.addView(textView, k1f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        mi2 mi2Var = new mi2(24, iwbVar, context);
        this.d = mi2Var;
        mi2Var.setDrawBackgroundAsArc(7);
        mi2Var.b(nwb.W9, nwb.X9, nwb.V9);
        addView(mi2Var, k1f.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        mi2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, k1f.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.F = bm.M(80.0f);
    }

    public final void a() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean b() {
        return this.d.a.q;
    }

    public final void c(int i, boolean z, boolean z2) {
        float f;
        float f2;
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.E) {
            AnimatorSet animatorSet = this.L;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.L = null;
            }
            float f3 = 1.0f;
            i46 i46Var = this.b;
            if (z2) {
                this.L = new AnimatorSet();
                if (z) {
                    f2 = 0.787f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i46Var, View.SCALE_X, f2);
                ofFloat.addUpdateListener(new oe6(this, (byte) 14));
                AnimatorSet animatorSet2 = this.L;
                if (z) {
                    f3 = 0.787f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(i46Var, View.SCALE_Y, f3));
                this.L.setDuration(200L);
                this.L.addListener(new si4((byte) 20, this, z));
                this.L.start();
            } else {
                if (z) {
                    f = 0.787f;
                } else {
                    f = 1.0f;
                }
                i46Var.setScaleX(f);
                if (z) {
                    f3 = 0.787f;
                }
                i46Var.setScaleY(f3);
                a();
            }
        }
        hu6 hu6Var = this.I;
        if (hu6Var != null && hu6Var.c() && b()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    @Override
    public final void clearAnimation() {
        float f;
        super.clearAnimation();
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
            mi2 mi2Var = this.d;
            float f2 = 1.0f;
            if (mi2Var.a.q) {
                f = 0.787f;
            } else {
                f = 1.0f;
            }
            i46 i46Var = this.b;
            i46Var.setScaleX(f);
            if (mi2Var.a.q) {
                f2 = 0.787f;
            }
            i46Var.setScaleY(f2);
            a();
        }
    }

    public final void d(boolean z, Float f) {
        if (this.P != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.U;
            tf8 tf8Var = this.a;
            if (isLaidOut) {
                this.U = bm.K3(tf8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.W = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.U = null;
                }
                this.W = 1.0f;
            }
            this.P = z;
            this.V = f;
            tf8Var.setHasBlur(z);
            tf8Var.invalidate();
            if (z) {
                i(z);
            }
        }
    }

    public final void e(hu6 hu6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        float f;
        vf8 vf8Var;
        ArrayList arrayList;
        boolean z6 = false;
        this.x = false;
        hu6 hu6Var2 = this.I;
        o28 o28Var = this.w;
        if (hu6Var2 != null && hu6Var2 != hu6Var) {
            ArrayList arrayList2 = hu6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(o28Var);
            }
            if (hu6Var2.Z != null && ((arrayList = hu6Var2.a0) == null || arrayList.isEmpty())) {
                hu6.b0.cancelRunnable(hu6Var2.Z);
                hu6Var2.Z = null;
                hu6Var2.X = false;
            }
        }
        this.I = hu6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((vf8Var = this.a0) == null || !((q72) ((cf1) vf8Var).b).s)) {
            hu6Var.j(o28Var, false);
        }
        hu6 hu6Var3 = this.I;
        boolean z7 = hu6Var3.b;
        float f2 = 0.0f;
        ImageView imageView = this.e;
        TextView textView = this.f;
        uf8 uf8Var = this.h;
        tf8 tf8Var = this.a;
        if (z7 && !hu6Var3.d()) {
            tf8Var.r();
            uf8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
            textView.setText(bm.h0(this.I.E, false, false));
        } else if (this.I.c() && b()) {
            uf8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
            textView.setText(kh6.M0(2131745029, null));
        } else {
            imageView.setVisibility(8);
            uf8Var.setVisibility(4);
        }
        hu6 hu6Var4 = this.I;
        String str = hu6Var4.g;
        if (str != null) {
            tf8Var.p(str, null, nwb.R4);
        } else {
            String str2 = hu6Var4.c;
            if (str2 != null) {
                tf8Var.p(str2, null, nwb.R4);
            } else if (hu6Var4.I != null) {
                if (hu6Var4.b && !hu6Var4.d()) {
                    tf8Var.p("vthumb://" + this.I.C + ":" + this.I.I, null, nwb.R4);
                } else {
                    hu6 hu6Var5 = this.I;
                    tf8Var.s(hu6Var5.J, hu6Var5.K, true);
                    tf8Var.p("thumb://" + this.I.C + ":" + this.I.I, null, nwb.R4);
                }
            } else {
                tf8Var.setImageDrawable(nwb.R4);
            }
        }
        if (z2 && PhotoViewer.Q0(this.I.I)) {
            z5 = true;
        } else {
            z5 = false;
        }
        tf8Var.getImageReceiver().v0(!z5, true);
        if (z5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.d.setAlpha(f);
        if (!z5) {
            f2 = 1.0f;
        }
        uf8Var.setAlpha(f2);
        requestLayout();
        setHasSpoiler(hu6Var.M);
        if (hu6Var.c() && b()) {
            z6 = true;
        }
        setHighQuality(z6);
        g(hu6Var.N, z);
    }

    public final void f(defpackage.lu6 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf8.f(lu6):void");
    }

    public final void g(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.S && j == this.R) {
            return;
        }
        this.R = j;
        this.S = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.b0 == null) {
                this.b0 = new SpannableString("⭐");
                wo2 wo2Var = new wo2(2131232786, 0);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                SpannableString spannableString = this.b0;
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.b0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.c0 == null) {
                    this.c0 = new SpannableString("l");
                    wo2 wo2Var2 = new wo2(2131232252, 0);
                    SpannableString spannableString2 = this.c0;
                    spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.c0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        tf8 tf8Var = this.a;
        tf8Var.setBlurredText(spannableStringBuilder);
        tf8Var.invalidate();
        this.b.invalidate();
    }

    public mi2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (this.E && getVisibility() == 0 && getAlpha() == 1.0f && getScaleX() == 1.0f && getScaleY() == 1.0f && !getClipToOutline()) {
            i46 i46Var = this.b;
            if (i46Var.getScaleX() != 1.0f || i46Var.getScaleY() != 1.0f) {
                return vo2.k(nwb.w0(nwb.X9, this.M), this.d0);
            }
            return 0;
        }
        return 0;
    }

    public lf0 getImageView() {
        return this.a;
    }

    public hu6 getPhotoEntry() {
        return this.I;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(boolean z) {
        float f;
        float f2 = 0.0f;
        mi2 mi2Var = this.d;
        float alpha = mi2Var.getAlpha();
        if (z) {
            if (alpha == 1.0f) {
                return;
            }
        } else if (alpha == 0.0f) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        this.n.setDuration(180L);
        AnimatorSet animatorSet3 = this.n;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float[] fArr = {f};
        uf8 uf8Var = this.h;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uf8Var, property, fArr);
        if (z) {
            f2 = 1.0f;
        }
        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(mi2Var, property, f2));
        this.n.addListener(new v48(this, (byte) 7));
        this.n.start();
    }

    public final void i(boolean z) {
        tf8 tf8Var;
        i46 i46Var = this.b;
        if (i46Var != null && (tf8Var = this.a) != null && tf8Var.getMeasuredHeight() > 0 && tf8Var.getMeasuredWidth() > 0) {
            vxa vxaVar = this.O;
            if (z) {
                if (vxaVar == null) {
                    this.O = vxa.e(i46Var);
                }
            } else if (vxaVar != null) {
                vxaVar.b(this);
                this.O = null;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            if (vxaVar.i) {
                this.O = vxa.e(this);
            } else {
                vxaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            vxaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hu6 hu6Var;
        lu6 lu6Var;
        if (!this.e0) {
            if (this.d.a.q || this.b.getScaleX() != 1.0f || (((hu6Var = this.I) != null && PhotoViewer.Q0(hu6Var.I)) || ((lu6Var = this.J) != null && PhotoViewer.Q0(lu6Var.g())))) {
                int w0 = nwb.w0(nwb.X9, this.M);
                Paint paint = this.K;
                paint.setColor(w0);
                tf8 tf8Var = this.a;
                canvas.drawRect(0.0f, 0.0f, tf8Var.getMeasuredWidth(), tf8Var.getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        hu6 hu6Var = this.I;
        if (hu6Var != null && hu6Var.h() && this.I.d()) {
            sb.append(kh6.M0(2131753947, null));
        } else {
            hu6 hu6Var2 = this.I;
            if (hu6Var2 != null && hu6Var2.b) {
                sb.append(kh6.M0(2131753918, null) + ", " + kh6.z(this.I.E));
            } else {
                sb.append(kh6.M0(2131753933, null));
            }
        }
        if (this.I != null) {
            sb.append(". ");
            sb.append(kh6.D0().y0().format(this.I.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296266, kh6.M0(2131747483, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.E) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), js8.B(2.0f, this.F, 1073741824));
            return;
        }
        int i3 = 6;
        if (this.G) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824);
            if (this.r) {
                i3 = 0;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(i3 + 80), 1073741824));
            return;
        }
        if (this.r) {
            i3 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(i3 + 80), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == 2131296266) {
            View view = (View) getParent();
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getLeft(), (getHeight() + getTop()) - 1, 0));
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getLeft(), (getHeight() + getTop()) - 1, 0));
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDelegate(wf8 wf8Var) {
        this.y = wf8Var;
    }

    public void setFastScrollDelegate(vf8 vf8Var) {
        this.a0 = vf8Var;
    }

    public void setHasSpoiler(boolean z) {
        d(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2;
        if (z && b()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Q != z2) {
            this.Q = z2;
            hu6 hu6Var = this.I;
            if (hu6Var != null) {
                boolean z3 = hu6Var.b;
                ImageView imageView = this.e;
                uf8 uf8Var = this.h;
                TextView textView = this.f;
                if (z3 && !hu6Var.d()) {
                    this.a.r();
                    uf8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(13.0f);
                    textView.setText(bm.h0(this.I.E, false, false));
                } else if (this.I.c()) {
                    uf8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = bm.M(0.0f);
                    textView.setText(kh6.M0(2131745029, null));
                } else {
                    imageView.setVisibility(8);
                    uf8Var.setVisibility(4);
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.G = z;
    }

    public void setItemSize(int i) {
        this.F = i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        int i2 = this.F;
        layoutParams.height = i2;
        layoutParams.width = i2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        mi2 mi2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mi2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = bm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        mi2Var.setDrawBackgroundAsArc(6);
        this.E = true;
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.d0 != i) {
            this.d0 = i;
            this.a.invalidate();
        }
    }
}
