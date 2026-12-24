package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import org.telegram.messenger.Utilities;
import org.telegram.ui.z;
public abstract class xe1 extends te1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final se1 Z0;
    public g76 a1;
    public final ud b1;
    public final ImageView c1;
    public ws5 d1;
    public int e1;
    public final int[] f1;
    public final ws5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final jp k1;
    public final v71 l1;
    public io0 m1;
    public final io n1;
    public final io o1;
    public final io p1;
    public boolean q1;
    public boolean r1;
    public final ue1 s1;
    public boolean t1;
    public kyc u1;
    public boolean v1;

    public xe1(Context context, z zVar, i6b i6bVar, FrameLayout frameLayout, h8c h8cVar, to0 to0Var, Runnable runnable) {
        super(context, zVar, i6bVar, frameLayout, h8cVar, to0Var);
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        float f4;
        float f5;
        int i3;
        float f6;
        int i4;
        this.e1 = 0;
        this.f1 = new int[]{Integer.MAX_VALUE, 3, 10, 30, 0};
        this.i1 = new RectF();
        jp jpVar = new jp(false, false, false);
        this.k1 = jpVar;
        this.l1 = new v71(this);
        m93 m93Var = m93.h;
        this.n1 = new io(this, 0L, 350L, m93Var);
        this.o1 = new io(this, 0L, 350L, m93Var);
        this.p1 = new io(this, 0L, 350L, m93Var);
        this.s1 = new ue1(this, (byte) 0);
        this.h1 = runnable;
        jpVar.w(cn.M(14.0f));
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        boolean z = this instanceof ns8;
        if (z) {
            jpVar.t(xo6.M0(2131747956, null), true, true);
            this.j1 = context.getResources().getDrawable(2131231852);
        } else {
            jpVar.t(xo6.M0(2131747955, null), true, true);
            this.j1 = context.getResources().getDrawable(2131231851);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(2131231085);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(l8c.d0(1090519039, 1, cn.M(18.0f)));
        C(false);
        if (z) {
            i = 48;
        } else {
            i = 80;
        }
        int i5 = i | 3;
        if (z) {
            f = 6.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            f2 = 6.0f;
            f3 = 0.0f;
        }
        float f7 = f3;
        addView(imageView, mgf.d(44, 44.0f, i5, 14.0f, f, 0.0f, f2));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        se1 se1Var = new se1(5);
        this.Z0 = se1Var;
        imageView2.setImageDrawable(se1Var);
        imageView2.setBackground(l8c.d0(1090519039, 1, cn.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        int i6 = i2 | 5;
        if (z) {
            f4 = 6.0f;
        } else {
            f4 = f7;
        }
        if (z) {
            f5 = f7;
        } else {
            f5 = 6.0f;
        }
        addView(imageView2, mgf.d(44, 44.0f, i6, 0.0f, f4, 10.0f, f5));
        if (z) {
            i3 = 1;
        } else {
            i3 = 3;
        }
        ws5 ws5Var = new ws5(context, i3);
        this.g1 = ws5Var;
        ws5Var.s(12.0f);
        int M = cn.M(12.0f);
        if (z) {
            f6 = 8.0f;
        } else {
            f6 = f7;
        }
        ws5Var.setPadding(M, cn.M(f6), cn.M(12.0f), cn.M(z ? f7 : 8.0f));
        ws5Var.p(1.0f, -21.0f);
        ws5Var.r(true);
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        addView(ws5Var, mgf.e(-1, 80, i4 | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        ud udVar = new ud(context);
        this.b1 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(l8c.d0(1090519039, 1, cn.M(16.0f)));
        addView(imageView3, mgf.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(xo6.M0(2131755003, null));
        anf.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, (byte) 4));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f7);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new z91(this, (byte) 6));
        imageView2.setOnClickListener(new ve1(this, zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        int i;
        float f;
        this.V0 = z;
        ImageView imageView = this.W0;
        imageView.animate().cancel();
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (!z) {
            f2 = cn.M(-8.0f);
        }
        imageView.setTranslationX(f2);
        ne1 ne1Var = this.f;
        ne1Var.getEditText().setTranslationX(cn.Y1(this.r0, getEditTextLeft() + cn.M(-26.0f), cn.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ne1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i2 = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i2);
        ne1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.q1 == z && z2) {
            return;
        }
        this.q1 = z;
        if (!z2) {
            this.o1.g(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        int i;
        this.X0 = z;
        ImageView imageView = this.Y0;
        imageView.animate().cancel();
        float f = 1.0f;
        int i2 = 0;
        float f2 = 0.0f;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (!z) {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (!z) {
                f2 = cn.M(8.0f);
            }
            alpha.translationX(f2).withEndAction(new we1(this, z, (byte) 0)).start();
        } else {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            if (!z) {
                f = 0.0f;
            }
            imageView.setAlpha(f);
            if (!z) {
                f2 = cn.M(8.0f);
            }
            imageView.setTranslationX(f2);
        }
        ne1 ne1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ne1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i2 = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i2);
        ne1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        float f;
        float f2;
        if (this.v1 != z) {
            if (z) {
                pq7.v1(this.b0).T1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f3 = 0.6f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 1.0f;
            }
            scaleX.scaleY(f3).setInterpolator(m93.h).setDuration(420L).withEndAction(new we1(this, z, (byte) 1)).start();
            if (z) {
                ud udVar = this.b1;
                Objects.requireNonNull(udVar);
                imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                ws5 ws5Var = this.d1;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    this.d1 = null;
                }
                if (pq7.f1().getInt("aihintshown", 0) < 3) {
                    ws5 ws5Var2 = new ws5(getContext(), 3);
                    this.d1 = ws5Var2;
                    ws5Var2.r(true);
                    this.d1.v(xo6.M0(2131754989, null));
                    this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + cn.M(4.0f));
                    addView(this.d1, mgf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ws5 ws5Var3 = this.d1;
                    ws5Var3.u0 = new h31(this, ws5Var2, (byte) 17);
                    ws5Var3.d = 4000L;
                    ws5Var3.y();
                    pq7.f1().edit().putInt("aihintshown", pq7.f1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ws5 ws5Var4 = this.d1;
            if (ws5Var4 != null) {
                ws5Var4.f(true);
                this.d1 = null;
            }
        }
    }

    public abstract boolean G();

    public final void H(h8c h8cVar) {
        this.a = h8cVar;
        this.h.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.O5, false), PorterDuff.Mode.SRC_IN));
        int M = cn.M(16.0f);
        int i = l8c.ig;
        ShapeDrawable I = l8c.I(M, l8c.u0(i, h8cVar));
        sr2 sr2Var = this.n;
        sr2Var.a = I;
        sr2Var.invalidateSelf();
        this.Z0.g(-1, l8c.u0(i, h8cVar), -1);
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int i2 = 0;
        if (!z && this.X0) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.Y0;
        imageView.setVisibility(i);
        if (z || !this.V0) {
            i2 = 8;
        }
        ImageView imageView2 = this.W0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override
    public final void d(boolean z) {
        int i;
        if (!z) {
            int i2 = 8;
            if (this.X0) {
                i = 0;
            } else {
                i = 8;
            }
            this.Y0.setVisibility(i);
            if (this.V0) {
                i2 = 0;
            }
            this.W0.setVisibility(i2);
        }
        ws5 ws5Var = this.g1;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-cn.M((1.0f - this.r0) * 4.0f));
            if (this instanceof ns8) {
                f2 = rectF.bottom - cn.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * cn.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = cn.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof ns8;
            jp jpVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.bottom + cn.M(10.0f), xyb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.bottom + cn.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.top - cn.M(42.0f), xyb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.top - cn.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            ko0 ko0Var = this.k0;
            if (ko0Var != null) {
                if (this.m1 == null) {
                    io0 c = ko0Var.c(this, null, false);
                    c.q(fie.i(this.a));
                    c.r(cn.M(5.0f));
                    c.s(cn.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = cn.Q;
                rectF2.round(rect);
                rect.inset(-cn.M(5.0f), -cn.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            Drawable drawable = this.j1;
            drawable.setBounds((int) (rectF2.left + cn.M(9.0f)), (int) (rectF2.centerY() - cn.M(10.0f)), (int) (rectF2.left + cn.M(29.0f)), (int) (rectF2.centerY() + cn.M(10.0f)));
            drawable.draw(canvas);
            jpVar.o(rectF2.left + cn.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            jpVar.C = (int) (e * 255.0f);
            jpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        io ioVar = this.o1;
        v71 v71Var = this.l1;
        if (action == 0) {
            if (ioVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = true;
            } else {
                z = false;
            }
            v71Var.c(z);
        } else if (motionEvent.getAction() == 2) {
            if (v71Var.i && (ioVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                v71Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && v71Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                if (this instanceof ns8) {
                    i = 2131747956;
                } else {
                    i = 2131747955;
                }
                this.k1.t(xo6.M0(i, null), true, true);
            }
            v71Var.c(false);
            return true;
        }
        if (!v71Var.i && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(View view) {
        if (view != this.g1) {
            return true;
        }
        return false;
    }

    @Override
    public int getCaptionDefaultLimit() {
        return pq7.v1(this.b0).r4.v1.f();
    }

    @Override
    public int getCaptionLimit() {
        if (hwc.h(this.b0).p()) {
            return getCaptionPremiumLimit();
        }
        return getCaptionDefaultLimit();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return pq7.v1(this.b0).r4.w1.f();
    }

    @Override
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override
    public int getEditTextLeft() {
        if (this.V0) {
            return cn.M(31.0f);
        }
        return 0;
    }

    @Override
    public int getEditTextStyle() {
        return 3;
    }

    @Override
    public final void r(int i) {
        float f;
        float M = (-Math.min(cn.M(34.0f), i)) - cn.M(10.0f);
        if (this instanceof ns8) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        this.g1.setTranslationY(M * f);
    }

    @Override
    public final void s(int i, int i2) {
        boolean z;
        boolean z2;
        CharSequence text = getText();
        boolean z3 = false;
        if (i2 > 2 && text != null && !TextUtils.isEmpty(text.toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        F(z);
        if (this.v1) {
            if (i < 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i2 < 3) {
                z3 = true;
            }
            if (z2 != z3) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.t1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.W0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(kyc kycVar) {
        this.u1 = kycVar;
    }

    @Override
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        int max;
        boolean z;
        this.e1 = i;
        if (i == Integer.MAX_VALUE) {
            max = 1;
        } else {
            max = Math.max(1, i);
        }
        if (this.e1 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Z0.f(max, z, true);
        ws5 ws5Var = this.g1;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
    }

    @Override
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override
    public void x(int i) {
        boolean z = this.p0;
        super.x(i);
        if (!z && this.P.c()) {
            B();
        }
    }

    public final void z() {
        boolean z;
        ue1 ue1Var = this.s1;
        cn.r(ue1Var);
        if (pq7.v1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = g41.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = pq7.v1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            cn.h3(ue1Var, 5000L);
        }
    }
}
