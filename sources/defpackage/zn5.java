package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public abstract class zn5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public ym5 H;
    public boolean H0;
    public ym5 I;
    public float I0;
    public final hl5 J;
    public float J0;
    public final pj5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final wga M;
    public float M0;
    public final df0 N;
    public ValueAnimator N0;
    public final TextView O;
    public final UndoView[] O0;
    public boolean P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public float R;
    public ValueAnimator R0;
    public float S;
    public long S0;
    public float T;
    public rb5 T0;
    public float U;
    public float V;
    public boolean W;
    public final int a;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public float c;
    public boolean c0;
    public long d;
    public float d0;
    public gh2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final e93 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final eb1 j0;
    public boolean k0;
    public final z04 l0;
    public fh2 m0;
    public float n;
    public final yl5 n0;
    public final d71 o0;
    public final e7 p0;
    public final View q0;
    public ValueAnimator r;
    public final View r0;
    public boolean s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public boolean x0;
    public final rp y;
    public float y0;
    public float z0;

    public zn5(LaunchActivity launchActivity, hl5 hl5Var, pj5 pj5Var, ArrayList arrayList, fh2 fh2Var, yl5 yl5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new rp((int[]) null);
        this.S = 1.0f;
        this.c0 = true;
        final tj5 tj5Var = (tj5) this;
        this.l0 = new z04(tj5Var, (byte) 15);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = hl5Var;
        this.K = pj5Var;
        this.L = arrayList;
        this.m0 = fh2Var;
        this.n0 = yl5Var;
        d71 d71Var = new d71(launchActivity, (byte) 2);
        this.o0 = d71Var;
        ag0 ag0Var = new ag0(false);
        ag0Var.a(-1);
        d71Var.setImageDrawable(ag0Var);
        d71Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d71Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        d71Var.setBackground(l8c.d0(or2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, or2.p(-16777216, 114)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, mgf.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, or2.p(-16777216, 114)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, mgf.e(160, -1, 5));
        addView(d71Var, mgf.e(56, -1, 51));
        d71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                tj5 tj5Var2 = tj5Var;
                switch (b) {
                    case 0:
                        tj5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (tj5Var2.b) {
                            boolean z = !tj5Var2.f;
                            tj5Var2.f = z;
                            tj5Var2.g0.a(z, true);
                            tj5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        e7 e7Var = new e7((byte) 2, launchActivity, tj5Var);
        this.p0 = e7Var;
        int M = cn.M(20.0f);
        int p = or2.p(-1, 100);
        l4a h0 = l8c.h0(M, M, M, M, 0, p, p);
        eb1 eb1Var = new eb1(tj5Var, launchActivity, h0, (byte) 8);
        this.j0 = eb1Var;
        eb1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                tj5 tj5Var2 = tj5Var;
                switch (b) {
                    case 0:
                        tj5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (tj5Var2.b) {
                            boolean z = !tj5Var2.f;
                            tj5Var2.f = z;
                            tj5Var2.g0.a(z, true);
                            tj5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        h0.setCallback(eb1Var);
        addView(eb1Var);
        e93 e93Var = new e93(launchActivity, 2131232310);
        this.g0 = e93Var;
        e93Var.i = -cn.M(1.0f);
        e93Var.j = cn.M(2.0f);
        e93Var.k = cn.M(1.0f);
        e93Var.invalidateSelf();
        e7Var.setImageDrawable(e93Var);
        e7Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        addView(e7Var, mgf.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131752541, null));
        addView(textView, mgf.e(-2, -2, 51));
        addView(textView2, mgf.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(xo6.M0(2131754803, null));
        int M2 = cn.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(l8c.d0(or2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new yk3(tj5Var, yl5Var, (byte) 28));
        addView(imageView, mgf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        wga wgaVar = new wga(tj5Var, launchActivity, l8c.Z(cn.M(18.0f), or2.p(l8c.v0(null, l8c.ch, false), 204)), (byte) 19);
        this.M = wgaVar;
        df0 df0Var = new df0(launchActivity, true);
        this.N = df0Var;
        df0Var.setStyle(10);
        wgaVar.setClipChildren(false);
        wgaVar.setClipToPadding(false);
        wgaVar.addView(df0Var, mgf.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        wgaVar.addView(textView3, mgf.e(-2, -2, 16));
        addView(wgaVar, mgf.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new iv1(tj5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(cn.M(10.0f));
            addView(this.O0[i], mgf.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(yl5.u5);
    }

    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            yl5 yl5Var = ((tj5) this).U0;
            tj5 tj5Var = yl5Var.S3;
            if (tj5Var != null) {
                yl5Var.n5.a(!tj5Var.c0, true);
            }
            z04 z04Var = this.l0;
            if (z && this.b) {
                if (!this.k0) {
                    this.k0 = true;
                    cn.h3(z04Var, 3000L);
                }
            } else {
                this.k0 = false;
                cn.r(z04Var);
            }
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ym5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        long j;
        if (this.K0) {
            this.K0 = false;
            float f = this.M0;
            float[] fArr = new float[2];
            if (z) {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            } else {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            }
            this.N0 = ofFloat;
            ofFloat.addUpdateListener(new wn5(this, (byte) 0));
            this.N0.addListener(new yn5(this, (byte) 1));
            ValueAnimator valueAnimator = this.N0;
            m93 m93Var = m93.f;
            valueAnimator.setInterpolator(m93Var);
            ValueAnimator valueAnimator2 = this.N0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.N0.setInterpolator(m93Var);
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                um5 um5Var = ym5Var.a;
                ValueAnimator valueAnimator3 = this.N0;
                if (um5Var.I) {
                    um5Var.K.add(valueAnimator3);
                } else {
                    valueAnimator3.start();
                }
            } else {
                this.N0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.L0 = false;
    }

    public final boolean c() {
        if (!this.f && System.currentTimeMillis() - this.h > 2000 && !this.K0 && !this.x0) {
            return true;
        }
        return false;
    }

    public final void d() {
        ym5 ym5Var = this.H;
        if (ym5Var != null) {
            if (ym5Var.r0 || ym5Var.s0 != 0.0f) {
                ym5Var.r0 = false;
                ym5Var.s0 = 0.0f;
                ym5Var.a.invalidate();
                ym5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        ym5 ym5Var;
        int i2;
        ym5 ym5Var2;
        ym5 ym5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (yl5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            hl5 hl5Var = this.J;
            float y = hl5Var.getY() - getTop();
            float measuredHeight = (hl5Var.getMeasuredHeight() + y) - hl5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = yl5.u5;
            if (!z3 && (ym5Var = this.H) != null && !ym5Var.S && ym5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ym5 ym5Var4 = this.I;
            if (ym5Var4 != null && ym5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            ym5 ym5Var5 = this.H;
            if (ym5Var5 != null && ym5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = cn.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                if (!this.K0 && this.N0 == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight();
                    if (!yl5.t5 && !yl5.u5) {
                        i = cn.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.H.getX(), this.H.getY());
                ym5 ym5Var6 = this.H;
                float f5 = this.M0;
                if (ym5Var6.r0 != z || ym5Var6.s0 != f5) {
                    ym5Var6.r0 = z;
                    ym5Var6.s0 = f5;
                    ym5Var6.a.invalidate();
                    ym5Var6.invalidate();
                }
                ym5 ym5Var7 = this.H;
                if (!this.D0 && this.F0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ym5Var7.i(this.C0, this.y0, this.z0, this.v0, this.w0, z2);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (yl5.t5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.d0) * (-cn.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (yl5.t5) {
                    M = 0;
                } else {
                    M = cn.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - cn.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i3].getX() - cn.M(8.0f), undoViewArr2[i3].getY() - cn.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - cn.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (yl5.t5) {
                        M2 = 0;
                    } else {
                        M2 = cn.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - cn.M(26.0f));
                }
                if (undoViewArr2[i3].getAlpha() != 1.0f) {
                    undoViewArr = undoViewArr2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, undoViewArr2[i3].getMeasuredWidth(), undoViewArr2[i3].getMeasuredHeight(), (int) (undoViewArr2[i3].getAlpha() * 255.0f), 31);
                } else {
                    undoViewArr = undoViewArr2;
                    canvas.save();
                }
                canvas.scale(undoViewArr[i3].getScaleX(), undoViewArr[i3].getScaleY(), undoViewArr[i3].getMeasuredWidth() / 2.0f, undoViewArr[i3].getMeasuredHeight() / 2.0f);
                undoViewArr[i3].draw(canvas);
                canvas.restore();
                canvas.restore();
            }
        }
        float f6 = (1.0f - this.d0) * this.c;
        ValueAnimator valueAnimator = this.R0;
        GradientDrawable gradientDrawable = this.e0;
        GradientDrawable gradientDrawable2 = this.f0;
        if (valueAnimator != null && (ym5Var2 = this.I) != null && (ym5Var3 = this.H) != null) {
            boolean z4 = ym5Var2.c0;
            boolean z5 = ym5Var3.c0;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - ym5Var3.getAlpha();
                } else {
                    alpha = ym5Var3.getAlpha();
                }
                f = alpha * f6;
            } else if (!z5) {
                f = 0.0f;
            } else {
                f = f6;
            }
            int i4 = (int) (f * 255.0f);
            gradientDrawable.setAlpha(i4);
            gradientDrawable2.setAlpha(i4);
        } else {
            ym5 ym5Var8 = this.H;
            float f7 = 255.0f * f6;
            if (ym5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ym5Var8.d0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.o0.setAlpha(f6);
        fh2 fh2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (fh2Var != null && fh2Var.b.rtmp_stream) {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (yl5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-cn.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        } else {
            e7Var.setAlpha(f6);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        }
        int measuredWidth3 = getMeasuredWidth();
        TextView textView = this.h0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.i0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - cn.M(1.0f);
        e93 e93Var = this.g0;
        float f8 = e93Var.g;
        float z6 = rl4.z(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - cn.M(21.0f);
        if (yl5.u5) {
            i2 = cn.M(328.0f);
        } else if (yl5.t5) {
            i2 = cn.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = z6 - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        eb1 eb1Var = this.j0;
        eb1Var.setTranslationX(f9 - cn.M(36.0f));
        eb1Var.setTranslationY((a.getCurrentActionBarHeight() - eb1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(f9 - cn.M(44.0f));
        textView.setAlpha((1.0f - e93Var.g) * f6);
        textView2.setAlpha(e93Var.g * f6);
        eb1Var.setAlpha(f6);
        float f10 = this.S;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        wga wgaVar = this.M;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.S = f11;
            if (f11 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            wgaVar.invalidate();
        }
        boolean z7 = this.P;
        float f12 = this.R;
        if (z7) {
            if (f12 != 1.0f) {
                float f13 = f12 + 0.10666667f;
                this.R = f13;
                if (f13 > 1.0f) {
                    this.R = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f12 != 0.0f) {
            float f14 = f12 - 0.10666667f;
            this.R = f14;
            if (f14 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
        }
        if (yl5.t5) {
            wgaVar.setTranslationY(cn.M(16.0f));
        } else {
            wgaVar.setTranslationY((cn.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + cn.M(8.0f));
        }
        wgaVar.setAlpha(this.R * this.c);
        wgaVar.setScaleX((this.R * 0.5f) + 0.5f);
        wgaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (yl5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pj5 pj5Var = this.K;
        if (pj5Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < pj5Var.getChildCount(); i7++) {
                dm5 dm5Var = (dm5) pj5Var.getChildAt(i7);
                if (dm5Var.getVisibility() == 0 && dm5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pj5Var.getX() + dm5Var.getX(), pj5Var.getY() + dm5Var.getY());
                    canvas.scale(dm5Var.getScaleX(), dm5Var.getScaleY(), dm5Var.getMeasuredWidth() / 2.0f, dm5Var.getMeasuredHeight() / 2.0f);
                    dm5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        hl5 hl5Var = this.J;
        if (z) {
            if ((view instanceof ym5) && ((ym5) view).B0) {
                float y = hl5Var.getY() - getTop();
                float measuredHeight = (hl5Var.getMeasuredHeight() + y) - hl5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ym5) {
                    ym5 ym5Var = (ym5) view;
                    if (ym5Var != this.H && ym5Var != this.I && !this.b0 && !ym5Var.B0) {
                        if (ym5Var.c != null) {
                            float y2 = hl5Var.getY() - getTop();
                            float measuredHeight2 = (hl5Var.getMeasuredHeight() + y2) - hl5Var.getTranslationY();
                            float f = this.c;
                            if (ym5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (yl5.u5) {
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild3 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild3;
                        } else {
                            return super.drawChild(canvas, view, j);
                        }
                    }
                } else if (!this.W) {
                    return super.drawChild(canvas, view, j);
                }
            }
        }
        return true;
    }

    public final void e(ym5 ym5Var) {
        this.L.remove(ym5Var);
        long F1 = fi7.F1(ym5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(F1, longSparseIntArray.get(F1, 0) - 1);
    }

    public final void f() {
        zn5 zn5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            zn5Var = this;
            ofFloat.addUpdateListener(new j25(zn5Var, this.C0, this.v0, this.w0, (byte) 1));
            zn5Var.F0.addListener(new yn5(zn5Var, (byte) 2));
            zn5Var.F0.setDuration(350L);
            zn5Var.F0.setInterpolator(m93.f);
            zn5Var.F0.start();
            zn5Var.h = System.currentTimeMillis();
        } else {
            zn5Var = this;
        }
        zn5Var.E0 = false;
        zn5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        View[] viewArr = this.O0;
        if (viewArr[0].getVisibility() == 0) {
            UndoView undoView = viewArr[0];
            viewArr[0] = viewArr[1];
            viewArr[1] = undoView;
            undoView.d(2, true);
            removeView(viewArr[0]);
            addView(viewArr[0]);
        }
        return viewArr[0];
    }

    public final void h(defpackage.gh2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn5.h(gh2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                if (fi7.F1(((ym5) arrayList.get(i)).x.a.peer) == fi7.F1(groupCallParticipant.peer)) {
                    ((ym5) arrayList.get(i)).setAmplitude(f);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void j();

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int measuredWidth;
        int i4;
        int i5;
        boolean z = yl5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(328.0f);
        } else if (yl5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (yl5.t5 && !yl5.u5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.r0.setVisibility(i3);
        eb1 eb1Var = this.j0;
        eb1Var.getLayoutParams().height = cn.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = eb1Var.getLayoutParams();
        int M = cn.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
        if (yl5.t5) {
            i4 = cn.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.O0[i6].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams2.rightMargin = cn.M(344.0f);
            } else {
                if (yl5.t5) {
                    i5 = cn.M(180.0f);
                } else {
                    i5 = 0;
                }
                marginLayoutParams2.rightMargin = i5;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(fh2 fh2Var) {
        this.m0 = fh2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.Q0 != z) {
            this.Q0 = z;
            d71 d71Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d71Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = cn.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -cn.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.Q0) {
                d71Var.setImageDrawable(getContext().getDrawable(2131232099));
                return;
            }
            ag0 ag0Var = new ag0(false);
            ag0Var.a(-1);
            d71Var.setImageDrawable(ag0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ym5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        df0 df0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        TLRPC.Chat N0;
        TLRPC.User user;
        int i2 = 0;
        if (this.b && !this.Q0 && this.e != null && this.r == null && this.m0 != null) {
            int i3 = this.n0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.S0 < 500) {
                if (this.T0 == null) {
                    rb5 rb5Var = new rb5(this, (byte) 16);
                    this.T0 = rb5Var;
                    cn.h3(rb5Var, (System.currentTimeMillis() - this.S0) + 50);
                    return;
                }
                return;
            }
            this.S0 = System.currentTimeMillis();
            int i4 = 0;
            int i5 = 0;
            SpannableStringBuilder spannableStringBuilder = null;
            while (true) {
                int m = this.m0.P.m();
                df0Var = this.N;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.m0.P.f(this.m0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (fi7.F1(this.e.a.peer) == fi7.F1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long F1 = fi7.F1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.Q = fi7.F1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (F1 > 0) {
                                    user = pq7.v1(i3).a2(Long.valueOf(F1));
                                    N0 = null;
                                } else {
                                    N0 = pq7.v1(i3).N0(Long.valueOf(F1));
                                    user = null;
                                }
                                if (user != null || N0 != null) {
                                    df0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(uwc.k(user, true), new etc(cn.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(N0.title, new etc(cn.o()), 0);
                                    }
                                }
                            }
                            i5++;
                            if (i5 == 3) {
                                break;
                            }
                        }
                    }
                } else {
                    i = i4;
                    j = j2;
                }
                i4 = i + 1;
                j2 = j;
            }
            if (i5 == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z4 = this.P;
            TextView textView = this.O;
            if (!z4 && z2) {
                z3 = false;
            } else if (!z2 && z4) {
                this.P = z2;
                invalidate();
                return;
            } else {
                if (z4 && z2) {
                    wga wgaVar = this.M;
                    this.T = wgaVar.getLeft();
                    this.V = wgaVar.getRight();
                    this.U = textView.getLeft();
                    this.S = 0.0f;
                }
                z3 = z;
            }
            if (!z2) {
                this.P = z2;
                invalidate();
                return;
            }
            String J0 = xo6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = cn.M(40.0f);
                } else if (i5 == 2) {
                    i2 = cn.M(64.0f);
                } else {
                    i2 = cn.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = cn.M(16.0f);
            this.P = z2;
            invalidate();
            while (i5 < 3) {
                df0Var.b(i5, i3, null);
                i5++;
            }
            df0Var.a(z3);
        } else if (this.P) {
            this.P = false;
            this.R = 0.0f;
        }
    }
}
