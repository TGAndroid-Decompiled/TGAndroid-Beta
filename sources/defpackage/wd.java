package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadialProgressView;
public class wd extends Dialog implements Drawable.Callback, ut7 {
    public static final int s1 = 0;
    public final Drawable A0;
    public final Rect B0;
    public final float C0;
    public m35 D0;
    public final BitmapDrawable[] E;
    public lm0 E0;
    public final boolean[] F;
    public boolean F0;
    public final AnimatorSet[] G;
    public boolean G0;
    public byte H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public int J;
    public final ed J0;
    public DialogInterface.OnCancelListener K;
    public final ed K0;
    public wd L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public mkc P;
    public final nvb P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public boolean R0;
    public CharSequence S;
    public int S0;
    public String T;
    public int T0;
    public CharSequence U;
    public long U0;
    public int V;
    public boolean V0;
    public View W;
    public FrameLayout W0;
    public boolean X;
    public lf0 X0;
    public int Y;
    public qd Y0;
    public byte Z;
    public int Z0;
    public int a;
    public HashMap a0;
    public int a1;
    public View b;
    public short b0;
    public int b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public dx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public hxa f;
    public nvb f0;
    public boolean f1;
    public final byte g0;
    public boolean g1;
    public TextView h;
    public int h0;
    public ViewGroup h1;
    public boolean i0;
    public float i1;
    public boolean j0;
    public AnimatorSet j1;
    public boolean k0;
    public ValueAnimator k1;
    public g99 l0;
    public boolean l1;
    public CharSequence m0;
    public boolean m1;
    public dx3 n;
    public td n0;
    public boolean n1;
    public String o0;
    public final ed o1;
    public td p0;
    public boolean p1;
    public String q0;
    public final ed q1;
    public FrameLayout r;
    public wp9 r0;
    public final ud r1;
    public FrameLayout s;
    public String s0;
    public td t0;
    public ViewGroup u0;
    public b96 v0;
    public kd w;
    public TextView w0;
    public LinearLayout x;
    public s56 x0;
    public pd y;
    public final int[] y0;
    public boolean z0;

    public wd(int i, nvb nvbVar, Context context) {
        super(context, 2131755352);
        boolean z;
        boolean z2;
        float f;
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = svb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        this.J0 = new ed(this, (byte) 0);
        this.K0 = new ed(this, (byte) 4);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.o1 = new ed(this, (byte) 1);
        this.q1 = new ed(this, (byte) 2);
        this.r1 = new ud(this, (byte) 0);
        this.P0 = svb.b1(nvbVar);
        this.g0 = i;
        int i2 = svb.h5;
        this.Z0 = i2;
        int h = h(i2);
        this.S0 = h;
        if (ul.B(h) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (fma.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || wc6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R0 = z2;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = f10.e(context, 2131232591);
            this.A0 = e;
            if (i == 3) {
                f = 0.55f;
            } else if (z) {
                f = 0.8f;
            } else {
                f = 0.985f;
            }
            this.C0 = f;
            e.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.I = i == 3;
    }

    public static boolean b(View view) {
        if (!view.onCheckIsTextEditor()) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (childCount > 0) {
                    childCount--;
                    if (b(viewGroup.getChildAt(childCount))) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void a(float f) {
        Window window = getWindow();
        if (window != null && this.i1 > 0.0f) {
            ValueAnimator valueAnimator = this.k1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(window.getAttributes().dimAmount, f);
            this.k1 = ofFloat;
            ofFloat.addUpdateListener(new id(this, ofFloat, window, (byte) 0));
            ofFloat.setDuration(220L).setInterpolator(n63.j);
            ofFloat.start();
        }
    }

    public final AnimatorSet c(float f, float f2) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.5f);
        DecelerateInterpolator decelerateInterpolator2 = new DecelerateInterpolator(1.5f);
        ArrayList arrayList = new ArrayList();
        qd qdVar = this.Y0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qdVar, View.SCALE_X, qdVar.getScaleX(), f);
        qd qdVar2 = this.Y0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qdVar2, View.SCALE_Y, qdVar2.getScaleY(), f);
        ofFloat.setDuration(220L).setInterpolator(decelerateInterpolator);
        ofFloat2.setDuration(220L).setInterpolator(decelerateInterpolator);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
        ViewGroup viewGroup = this.h1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.ALPHA, viewGroup.getAlpha(), f2);
        ofFloat3.setDuration(150L).setInterpolator(decelerateInterpolator2);
        arrayList.add(ofFloat3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public final void d(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.U0;
        if (currentTimeMillis < j) {
            ul.f3(new ed(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dx3 dx3Var;
        if (i == yt7.n4 && (dx3Var = this.n) != null) {
            dx3Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        View view;
        Activity X;
        mkc mkcVar = this.P;
        boolean z = false;
        if (mkcVar != null) {
            this.P = null;
            mkcVar.a(new ed(this, (byte) 0));
        } else if (this.f1) {
        } else {
            this.f1 = true;
            yt7.e().n(this, yt7.n4);
            DialogInterface.OnDismissListener onDismissListener = this.O;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            wd wdVar = this.L;
            if (wdVar != null) {
                wdVar.dismiss();
            }
            if (this.g1 && this.Y0 != null && this.h1 != null && super.isShowing()) {
                Window window = getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (view != null && view.isAttachedToWindow() && ((X = ul.X(getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    AnimatorSet animatorSet = this.j1;
                    if (animatorSet != null) {
                        this.j1 = null;
                        animatorSet.cancel();
                    }
                    this.p1 = false;
                    ul.r(this.q1);
                    ValueAnimator valueAnimator = this.k1;
                    if (valueAnimator != null) {
                        this.k1 = null;
                        valueAnimator.cancel();
                    }
                    this.l1 = true;
                    this.m1 = false;
                    if (Build.VERSION.SDK_INT < 30 || !wra.x(view, new ed(this, (byte) 3))) {
                        z = true;
                    }
                    this.n1 = z;
                    AnimatorSet c = c(0.9f, 0.0f);
                    this.j1 = c;
                    c.addListener(new v5(this, c, (byte) 3));
                    c.start();
                    a(0.0f);
                    ul.f3(this.o1, 500L);
                    return;
                }
            }
            e();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.l1 && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.l1 && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public final void e() {
        this.l1 = false;
        ul.r(this.o1);
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        ul.r(this.K0);
        m35 m35Var = this.D0;
        if (m35Var != null) {
            Bitmap bitmap = m35Var.d;
            m35Var.b(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.D0 = null;
        }
        this.E0 = null;
    }

    public final View f(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    public final int g() {
        int M;
        int M2 = (ul.q.x - ul.M(48.0f)) - (this.T0 << 1);
        if (ul.Q1()) {
            if (ul.P1()) {
                M = ul.M(446.0f);
            } else {
                M = ul.M(496.0f);
            }
        } else {
            M = ul.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    public int h(int i) {
        return svb.w0(i, this.P0);
    }

    public final ViewGroup i(boolean z) {
        Object[] objArr;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        byte b;
        lm0 lm0Var;
        float f5;
        int i4;
        float f6;
        float f7;
        float f8;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f9;
        qd qdVar = new qd(this, getContext());
        this.Y0 = qdVar;
        qdVar.setOrientation(1);
        boolean z2 = this.R0;
        byte b2 = this.g0;
        if ((z2 || b2 == 3) && b2 != 2) {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            if (this.R0) {
                this.Y0.setWillNotDraw(false);
            }
        } else {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            this.Y0.setBackground(this.A0);
            qd qdVar2 = this.Y0;
            mj mjVar = wpc.a;
            qdVar2.setOutlineProvider(new upc(ul.M(8.0f), ul.M(20.0f)));
            this.Y0.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.Y0;
        boolean z3 = this.V0;
        nvb nvbVar = this.P0;
        if (z3) {
            if (this.W0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.W0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) {
                    public final wd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        wd wdVar = this.b;
                        switch (b3) {
                            case 0:
                                wdVar.dismiss();
                                return;
                            case 1:
                                new r6b(wdVar.getContext(), wdVar.P0).show();
                                return;
                            default:
                                DialogInterface.OnClickListener onClickListener = wdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(wdVar, ((Integer) view.getTag()).intValue());
                                }
                                wdVar.dismiss();
                                return;
                        }
                    }
                });
            }
            if (this.X0 == null) {
                lf0 lf0Var = new lf0(uic.t0, nvbVar, getContext());
                this.X0 = lf0Var;
                b7f.a(lf0Var);
                this.X0.setOnClickListener(new View.OnClickListener(this) {
                    public final wd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        wd wdVar = this.b;
                        switch (b3) {
                            case 0:
                                wdVar.dismiss();
                                return;
                            case 1:
                                new r6b(wdVar.getContext(), wdVar.P0).show();
                                return;
                            default:
                                DialogInterface.OnClickListener onClickListener = wdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(wdVar, ((Integer) view.getTag()).intValue());
                                }
                                wdVar.dismiss();
                                return;
                        }
                    }
                });
            }
            ul.D2(this.Y0);
            ul.D2(this.X0);
            this.W0.addView(this.Y0, n0f.e(-2, -2, 17));
            this.W0.addView(this.X0, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.W0;
        }
        if (z) {
            if (this.V0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 119;
                setContentView(viewGroup, layoutParams);
            } else if (this.a > 0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                setContentView(viewGroup, layoutParams2);
            } else {
                setContentView(viewGroup);
            }
        }
        if (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) {
            objArr = null;
        } else {
            objArr = 1;
        }
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 16.0f;
                this.Y0.addView(this.W, n0f.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            ?? imageView = new ImageView(getContext());
            this.l0 = imageView;
            Drawable drawable = this.c0;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof ez) {
                    ez ezVar = (ez) drawable2;
                    this.l0.addOnAttachStateChangeListener(new jd(ezVar, (byte) 0));
                    ezVar.a(this.l0);
                }
            } else {
                int i17 = this.V;
                if (i17 != 0) {
                    imageView.setImageResource(i17);
                } else {
                    imageView.setAutoRepeat(this.Q0);
                    g99 g99Var = this.l0;
                    int i18 = this.Y;
                    byte b3 = this.Z;
                    g99Var.f(i18, b3, b3, null);
                    if (this.a0 != null) {
                        d99 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put((String) entry.getKey(), num);
                            animatedDrawable.C();
                        }
                        this.a1 = this.d0;
                    }
                    this.l0.d();
                }
            }
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
                this.l0.setBackground(new vd(this.l0, this.d0, ul.M(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i19 = this.e0;
                g99 g99Var2 = this.l0;
                if (i19 >= 0) {
                    qwb.B(g99Var2, svb.c0(ul.M(10.0f), 0, this.d0), qwb.M(this.e0), this.f0);
                } else {
                    g99Var2.setBackground(svb.c0(ul.M(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            g99 g99Var3 = this.l0;
            if (z4) {
                g99Var3.setTranslationY(ul.M(16.0f));
            } else {
                g99Var3.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.Y0.addView(this.l0, n0f.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.Y0.addView(frameLayout2, n0f.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            hxa hxaVar = new hxa(null, getContext(), false);
            this.f = hxaVar;
            yt7.i(hxaVar);
            hxa hxaVar2 = this.f;
            hxaVar2.s = (byte) 3;
            hxaVar2.setText(this.S);
            hxa hxaVar3 = this.f;
            int h = h(svb.j5);
            this.c1 = h;
            hxaVar3.setTextColor(h);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(ul.o());
            hxa hxaVar4 = this.f;
            if (this.X) {
                i14 = 1;
            } else if (fg6.a0) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            hxaVar4.setGravity(i14 | 48);
            FrameLayout frameLayout3 = this.s;
            hxa hxaVar5 = this.f;
            boolean z5 = this.X;
            if (z5) {
                i15 = 1;
            } else if (fg6.a0) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i20 = i15 | 48;
            if (z5) {
                f9 = 4.0f;
            } else {
                if (this.T != null) {
                    i16 = 2;
                } else if (this.Q != null) {
                    i16 = 14;
                } else {
                    i16 = 10;
                }
                f9 = i16;
            }
            frameLayout3.addView(hxaVar5, n0f.d(-2, -2.0f, i20, 0.0f, 19.0f, 0.0f, f9));
        } else {
            f2 = 4.0f;
        }
        String str = this.T;
        ud udVar = this.r1;
        if (str != null) {
            f3 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            qwb.X(this.h, svb.J5, udVar);
            this.h.setTextSize(1, 14.0f);
            TextView textView2 = this.h;
            if (fg6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            textView2.setGravity(i11 | 48);
            qd qdVar3 = this.Y0;
            TextView textView3 = this.h;
            if (fg6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            int i21 = i12 | 48;
            if (this.Q != null) {
                i13 = 14;
            } else {
                i13 = 10;
            }
            qdVar3.addView(textView3, n0f.t(-2, -2, i21, 24, 0, 24, i13));
        } else {
            f3 = 20.0f;
        }
        if (b2 == 0) {
            BitmapDrawable[] bitmapDrawableArr = this.E;
            bitmapDrawableArr[0] = (BitmapDrawable) getContext().getResources().getDrawable(2131231243).mutate();
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(2131231244).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            kd kdVar = new kd(this, getContext(), (byte) 0);
            this.w = kdVar;
            kdVar.setVerticalScrollBarEnabled(false);
            ul.w3(this.w, h(svb.A5));
            this.Y0.addView(this.w, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        dx3 dx3Var = new dx3(getContext());
        this.n = dx3Var;
        yt7.i(dx3Var);
        dx3 dx3Var2 = this.n;
        if (this.X) {
            i = svb.y6;
        } else {
            i = svb.j5;
        }
        int h2 = h(i);
        this.d1 = h2;
        dx3Var2.setTextColor(h2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new ql((byte) 0));
        qwb.G(this.n, svb.k5, udVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        dx3 dx3Var3 = this.n;
        if (this.X) {
            i2 = 1;
        } else if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        dx3Var3.setGravity(i2 | 48);
        if (b2 == 2) {
            qd qdVar4 = this.Y0;
            dx3 dx3Var4 = this.n;
            if (fg6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i22 = i7 | 48;
            if (this.S == null) {
                i8 = 19;
            } else {
                i8 = 0;
            }
            qdVar4.addView(dx3Var4, n0f.t(-2, -2, i22, 24, i8, 24, 20));
            b96 b96Var = new b96(getContext());
            this.v0 = b96Var;
            b96Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(h(svb.F5));
            this.v0.setBackColor(h(svb.G5));
            this.Y0.addView(this.v0, n0f.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView4 = new TextView(getContext());
            this.w0 = textView4;
            textView4.setTypeface(ul.o());
            TextView textView5 = this.w0;
            if (fg6.a0) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            textView5.setGravity(i9 | 48);
            qwb.X(this.w0, svb.q5, udVar);
            this.w0.setTextSize(1, 14.0f);
            qd qdVar5 = this.Y0;
            TextView textView6 = this.w0;
            if (fg6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            qdVar5.addView(textView6, n0f.t(-2, -2, i10 | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b2 == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i23 = svb.M5;
            this.Z0 = i23;
            this.S0 = h(i23);
            if (!this.R0) {
                this.r.setBackgroundDrawable(svb.b0(ul.M(18.0f), this.S0));
            }
            this.Y0.addView(this.r, n0f.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), nvbVar);
            radialProgressView.setSize(ul.M(32.0f));
            radialProgressView.setProgressColor(h(svb.N5));
            this.r.addView(radialProgressView, n0f.e(86, 86, 17));
        } else {
            dx3 dx3Var5 = this.d;
            if (dx3Var5 != null) {
                this.x.addView(dx3Var5, n0f.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            LinearLayout linearLayout2 = this.x;
            dx3 dx3Var6 = this.n;
            if (this.X) {
                i3 = 1;
            } else if (fg6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i24 = i3 | 48;
            if (this.b == null && this.Q == null) {
                b = 0;
            } else {
                b = this.H;
            }
            linearLayout2.addView(dx3Var6, n0f.t(-2, -2, i24, 24, 0, 24, b));
            TextView textView7 = this.c;
            if (textView7 != null) {
                this.x.addView(textView7, n0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        dx3 dx3Var7 = this.n;
        if (!isEmpty) {
            dx3Var7.setText(this.U);
            this.n.setVisibility(0);
        } else {
            dx3Var7.setVisibility(8);
        }
        if (this.Q != null) {
            int i25 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.Q;
                if (i25 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i25] != null) {
                    nd ndVar = new nd(getContext(), nvbVar);
                    CharSequence charSequence = this.Q[i25];
                    int[] iArr = this.R;
                    if (iArr != null) {
                        i6 = iArr[i25];
                    } else {
                        i6 = 0;
                    }
                    ndVar.a(i6, charSequence);
                    ndVar.setTag(Integer.valueOf(i25));
                    this.L0.add(ndVar);
                    this.x.addView(ndVar, n0f.o(-1, 50));
                    ndVar.setOnClickListener(new View.OnClickListener(this) {
                        public final wd b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view2) {
                            byte b32 = r2;
                            wd wdVar = this.b;
                            switch (b32) {
                                case 0:
                                    wdVar.dismiss();
                                    return;
                                case 1:
                                    new r6b(wdVar.getContext(), wdVar.P0).show();
                                    return;
                                default:
                                    DialogInterface.OnClickListener onClickListener = wdVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(wdVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    wdVar.dismiss();
                                    return;
                            }
                        }
                    });
                }
                i25++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, n0f.o(-1, this.e));
        }
        if (objArr != null) {
            if (!this.G0) {
                TextPaint textPaint = new TextPaint();
                to9.p(textPaint, ul.M(16.0f));
                CharSequence charSequence2 = this.m0;
                if (charSequence2 != null) {
                    i5 = (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + ul.M(24.0f) + f4);
                } else {
                    i5 = 0;
                }
                if (this.o0 != null) {
                    if (i5 > 0) {
                        i5 += ul.M(8.0f);
                    }
                    String str2 = this.o0;
                    i5 = (int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + ul.M(24.0f) + i5);
                }
                if (this.q0 != null) {
                    if (i5 > 0) {
                        i5 += ul.M(8.0f);
                    }
                    String str3 = this.q0;
                    i5 = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + ul.M(24.0f) + i5);
                }
                if (this.s0 != null) {
                    if (i5 > 0) {
                        i5 += ul.M(8.0f);
                    }
                    String str4 = this.s0;
                    i5 = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + ul.M(24.0f) + i5);
                }
                if (i5 > ul.q.x - ul.M(64.0f)) {
                    if (this.H0 && this.m0 != null && this.o0 != null && this.q0 != null && this.s0 != null) {
                        this.I0 = true;
                    } else {
                        this.G0 = true;
                    }
                }
            }
            if (this.G0) {
                LinearLayout linearLayout3 = new LinearLayout(getContext());
                linearLayout3.setOrientation(1);
                this.u0 = linearLayout3;
            } else {
                this.u0 = new ld((byte) 0, getContext(), this);
            }
            TextView textView8 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView8 != null) {
                viewGroup2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(f2));
                this.u0.setTranslationY(-ul.M(6.0f));
            } else {
                viewGroup2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            }
            qd qdVar6 = this.Y0;
            ViewGroup viewGroup3 = this.u0;
            if (this.I0) {
                i4 = 96;
            } else {
                i4 = 52;
            }
            qdVar6.addView(viewGroup3, n0f.o(-1, i4));
            if (this.X) {
                this.u0.setTranslationY(-ul.M(8.0f));
            }
            if (this.m0 != null) {
                f6 = 64.0f;
                md mdVar = new md(getContext(), (byte) 0);
                mdVar.setMinWidth(ul.M(64.0f));
                mdVar.setTag(-1);
                mdVar.setTextSize(1, 16.0f);
                qwb.X(mdVar, this.J, udVar);
                mdVar.setGravity(17);
                mdVar.setTypeface(ul.o());
                mdVar.setText(this.m0);
                f7 = 6.0f;
                mdVar.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                boolean z6 = this.G0;
                ViewGroup viewGroup4 = this.u0;
                f8 = 12.0f;
                if (z6) {
                    viewGroup4.addView(mdVar, n0f.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(mdVar, n0f.e(-2, 40, 53));
                }
                mdVar.setOnClickListener(new t(this, mdVar, (byte) 8));
            } else {
                f6 = 64.0f;
                f7 = 6.0f;
                f8 = 12.0f;
            }
            if (this.o0 != null) {
                md mdVar2 = new md(getContext(), (byte) 1);
                mdVar2.setMinWidth(ul.M(f6));
                mdVar2.setTag(-2);
                mdVar2.setTextSize(1, 16.0f);
                qwb.X(mdVar2, this.J, udVar);
                mdVar2.setGravity(17);
                mdVar2.setTypeface(ul.o());
                mdVar2.setEllipsize(TextUtils.TruncateAt.END);
                mdVar2.setSingleLine(true);
                mdVar2.setText(this.o0.toString());
                mdVar2.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar2.setPadding(ul.M(f8), 0, ul.M(f8), 0);
                boolean z7 = this.G0;
                ViewGroup viewGroup5 = this.u0;
                if (z7) {
                    viewGroup5.addView(mdVar2, 0, n0f.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(mdVar2, n0f.e(-2, 40, 53));
                }
                mdVar2.setOnClickListener(new t(this, mdVar2, (byte) 9));
            }
            if (this.s0 != null) {
                md mdVar3 = new md(getContext(), (byte) 2);
                mdVar3.setMinWidth(ul.M(f6));
                mdVar3.setTag(-3);
                mdVar3.setTextSize(1, 16.0f);
                qwb.X(mdVar3, this.J, udVar);
                mdVar3.setGravity(17);
                mdVar3.setTypeface(ul.o());
                mdVar3.setEllipsize(TextUtils.TruncateAt.END);
                mdVar3.setSingleLine(true);
                mdVar3.setText(this.s0.toString());
                mdVar3.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar3.setPadding(ul.M(f8), 0, ul.M(f8), 0);
                boolean z8 = this.G0;
                ViewGroup viewGroup6 = this.u0;
                if (z8) {
                    viewGroup6.addView(mdVar3, 1, n0f.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(mdVar3, n0f.e(-2, 40, 51));
                }
                mdVar3.setOnClickListener(new t(this, mdVar3, (byte) 10));
            }
            if (this.q0 != null) {
                md mdVar4 = new md(getContext(), (byte) 3);
                mdVar4.setMinWidth(ul.M(f6));
                mdVar4.setTag(-4);
                mdVar4.setTextSize(1, 16.0f);
                qwb.X(mdVar4, this.J, udVar);
                mdVar4.setGravity(17);
                mdVar4.setTypeface(ul.o());
                mdVar4.setEllipsize(TextUtils.TruncateAt.END);
                mdVar4.setSingleLine(true);
                mdVar4.setText(this.q0.toString());
                mdVar4.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar4.setPadding(ul.M(f8), 0, ul.M(f8), 0);
                boolean z9 = this.G0;
                ViewGroup viewGroup7 = this.u0;
                if (z9) {
                    viewGroup7.addView(mdVar4, 0, n0f.r(-1, 40, 7));
                } else {
                    viewGroup7.addView(mdVar4, n0f.e(-2, 40, 53));
                }
                mdVar4.setOnClickListener(new t(this, mdVar4, (byte) 11));
            }
            if (this.G0) {
                for (int i26 = 1; i26 < this.u0.getChildCount(); i26++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i26).getLayoutParams()).topMargin = ul.M(f7);
                }
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
        layoutParams3.copyFrom(window.getAttributes());
        if (this.V0) {
            layoutParams3.width = -1;
            layoutParams3.height = -1;
            layoutParams3.flags |= 1024;
            this.M = ul.q.x;
            this.Y0.getLayoutParams().width = g();
            window.setWindowAnimations(2131755178);
        } else if (b2 == 3) {
            layoutParams3.width = -1;
        } else {
            if (this.N0) {
                layoutParams3.dimAmount = this.O0;
                layoutParams3.flags |= 2;
            } else {
                layoutParams3.dimAmount = f4;
                layoutParams3.flags ^= 2;
            }
            this.M = ul.q.x;
            layoutParams3.width = g();
        }
        if (z && Build.VERSION.SDK_INT >= 30) {
            this.g1 = true;
            this.h1 = viewGroup;
            window.setWindowAnimations(2131755178);
            if ((layoutParams3.flags & 2) != 0) {
                f5 = layoutParams3.dimAmount;
            } else {
                f5 = 0.0f;
            }
            this.i1 = f5;
            if (f5 > 0.0f) {
                layoutParams3.dimAmount = 0.0f;
            }
        }
        View view3 = this.b;
        if (view3 != null && this.z0 && b(view3)) {
            layoutParams3.flags &= -131073;
            layoutParams3.softInputMode = 16;
        } else {
            layoutParams3.flags |= 131072;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams3.layoutInDisplayCutoutMode = 0;
        }
        if (this.R0) {
            m35 m35Var = this.D0;
            if (m35Var != null) {
                Bitmap bitmap = m35Var.d;
                lm0Var = null;
                m35Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.D0 = null;
            } else {
                lm0Var = null;
            }
            this.E0 = lm0Var;
            ul.l2(new og2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    @Override
    public boolean isShowing() {
        if (super.isShowing() && !this.l1) {
            return true;
        }
        return false;
    }

    public final p11 j(int i, boolean z, boolean z2) {
        View f = f(i);
        if (z2) {
            this.k0 = false;
        }
        gd gdVar = new gd(f, (byte) 0);
        we7 we7Var = new we7(this, f, z, (byte) 4);
        ?? obj = new Object();
        obj.a = gdVar;
        obj.c = we7Var;
        return obj;
    }

    public final void k() {
        TextView textView = (TextView) f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, this.r1);
        }
    }

    public final void l(int i, boolean z) {
        int i2;
        boolean[] zArr = this.F;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.G;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.E[i];
        if (bitmapDrawable != null) {
            if (z) {
                i2 = 255;
            } else {
                i2 = 0;
            }
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", i2));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, (byte) 1));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void m(int i) {
        this.Z0 = -1;
        this.S0 = i;
        Drawable drawable = this.A0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
        }
        lm0 lm0Var = this.E0;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
    }

    public final void n(boolean z) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.F0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void o(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                nd ndVar = (nd) arrayList.get(i);
                ndVar.a.setTextColor(i2);
                ndVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        s56 s56Var = this.x0;
        if (s56Var != null) {
            s56Var.r(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i(true);
        yt7.e().b(this, yt7.n4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.p1) {
            ed edVar = this.q1;
            ul.r(edVar);
            ul.e3(edVar);
        }
    }

    public final void p(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            dx3 dx3Var = this.n;
            if (!isEmpty) {
                dx3Var.setText(this.U);
                this.n.setVisibility(0);
                return;
            }
            dx3Var.setVisibility(8);
        }
    }

    public final void q(int i) {
        this.h0 = i;
        b96 b96Var = this.v0;
        if (b96Var != null) {
            b96Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void r(int i) {
        this.e1 = true;
        hxa hxaVar = this.f;
        if (hxaVar != null) {
            hxaVar.setTextColor(i);
        }
        dx3 dx3Var = this.n;
        if (dx3Var != null) {
            dx3Var.setTextColor(i);
        }
    }

    public final void s() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = fg6.M0(2131744431, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744432, null);
            alertDialog$Builder.j(fg6.M0(2131742807, null), null);
            alertDialog$Builder.g(fg6.M0(2131744440, null), new fd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.postDelayed(runnable, j);
        }
    }

    @Override
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.K = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.S = charSequence;
        hxa hxaVar = this.f;
        if (hxaVar != null) {
            hxaVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        this.f1 = false;
        super.show();
        if (this.g1 && this.Y0 != null && this.h1 != null) {
            boolean z = this.l1;
            this.l1 = false;
            ul.r(this.o1);
            AnimatorSet animatorSet = this.j1;
            View view = null;
            if (animatorSet != null) {
                this.j1 = null;
                animatorSet.cancel();
            }
            this.p1 = false;
            ed edVar = this.q1;
            ul.r(edVar);
            ValueAnimator valueAnimator = this.k1;
            if (valueAnimator != null) {
                this.k1 = null;
                valueAnimator.cancel();
            }
            if (!z) {
                this.Y0.setScaleX(0.9f);
                this.Y0.setScaleY(0.9f);
                this.h1.setAlpha(0.0f);
            }
            AnimatorSet c = c(1.0f, 1.0f);
            this.j1 = c;
            c.start();
            if (getWindow() != null) {
                view = getWindow().peekDecorView();
            }
            if (view != null && view.hasWindowFocus()) {
                a(this.i1);
            } else {
                this.p1 = true;
                ul.f3(edVar, 500L);
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && this.g0 == 3) {
            frameLayout.setScaleX(0.0f);
            this.r.setScaleY(0.0f);
            this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
        }
        this.U0 = System.currentTimeMillis();
    }

    public void t(long j) {
        ed edVar = this.K0;
        ul.r(edVar);
        ul.f3(edVar, j);
    }

    public final void u() {
        g99 g99Var;
        int w0;
        if (this.e0 >= 0 && this.a0 != null && (g99Var = this.l0) != null && g99Var.getAnimatedDrawable() != null && (w0 = svb.w0(this.e0, this.f0)) != this.a1) {
            d99 animatedDrawable = this.l0.getAnimatedDrawable();
            for (Map.Entry entry : this.a0.entrySet()) {
                if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                    entry.setValue(Integer.valueOf(w0));
                    animatedDrawable.M(w0, (String) entry.getKey());
                }
            }
            this.a1 = w0;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.removeCallbacks(runnable);
        }
    }

    public wd(Context context) {
        this(3, null, context);
    }
}
