package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xj5 extends FrameLayout implements h0c {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final k0c N;
    public final gn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public ov8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final mf0 a;
    public final og0 b;
    public final xxa c;
    public final yi2 d;
    public final ad0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public xj5(int i, int i2, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f3;
        this.x = znc.t0;
        this.O = new gn(this, 0L, 350L, a73.h);
        this.N = k0cVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z3 = wi6.a0;
        if (z3) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i12 = i3 | 48;
        if (z3) {
            f = 0.0f;
        } else {
            f = i2 + 13;
        }
        if (z3) {
            f2 = i2 + 13;
        } else {
            f2 = 0.0f;
        }
        addView(mf0Var, n6f.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        og0 og0Var = new og0(context, (byte) 2);
        this.b = og0Var;
        xw7.i(og0Var);
        if (z2) {
            i4 = p0c.Wg;
        } else {
            i4 = p0c.A6;
        }
        r1c.W(og0Var, i4, k0cVar);
        og0Var.setTypeface(bm.o());
        og0Var.setTextSize(16);
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        og0Var.setGravity(i5 | 48);
        boolean z4 = wi6.a0;
        if (z4) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i13 = i6 | 48;
        if (z4) {
            i7 = 28;
        } else {
            i7 = 72;
        }
        float f4 = i7 + i2;
        if (z4) {
            i8 = 72;
        } else {
            i8 = 28;
        }
        addView(og0Var, n6f.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setTextSize(14);
        if (wi6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        xxaVar.setGravity(i9 | 48);
        boolean z5 = wi6.a0;
        if (z5) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        int i14 = i10 | 48;
        if (z5) {
            i11 = 28;
        } else {
            i11 = 72;
        }
        addView(xxaVar, n6f.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.d = yi2Var;
            yi2Var.b(-1, p0c.X5, p0c.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z6 = wi6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(yi2Var, n6f.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static ad0 a(boolean z) {
        float f;
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        ad0Var.p = f;
        ad0Var.h(p0c.v0(null, p0c.N7, false), p0c.v0(null, p0c.U7, false));
        return ad0Var;
    }

    public static jp2 b(Context context, boolean z) {
        jp2 jp2Var = new jp2(new hn5(new ov8(p0c.vk, p0c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232376), 0, 0);
        if (z) {
            int M = bm.M(18.0f);
            int M2 = bm.M(18.0f);
            jp2Var.e = M;
            jp2Var.f = M2;
        }
        return jp2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new kd4(this, (byte) 19));
                this.H.addListener(new xx4(this, (byte) 9));
                this.H.setDuration(180L);
                this.H.setInterpolator(a73.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                mf0 mf0Var = this.a;
                mf0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                mf0Var.setScaleY(f2);
                if (!this.I) {
                    f3 = 0.0f;
                }
                this.J = f3;
            }
            invalidate();
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.F = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        ov8 ov8Var;
        super.dispatchDraw(canvas);
        float e = this.O.e(this.P);
        if (e > 0.0f) {
            mf0 mf0Var = this.a;
            float height = (mf0Var.getHeight() / 2.0f) + mf0Var.getY() + bm.M(18.0f);
            float width = (mf0Var.getWidth() / 2.0f) + mf0Var.getX() + bm.M(18.0f);
            canvas.save();
            Paint paint2 = p0c.q0;
            int i = p0c.X5;
            k0c k0cVar = this.N;
            paint2.setColor(p0c.u0(i, k0cVar));
            canvas.drawCircle(width, height, bm.M(11.33f) * e, p0c.q0);
            if (this.R == null) {
                ov8 ov8Var2 = this.T;
                if (ov8Var2 == null) {
                    ov8 ov8Var3 = new ov8(p0c.uk, p0c.vk, -1, -1, this.N);
                    this.T = ov8Var3;
                    ov8Var = ov8Var3;
                } else {
                    ov8Var = ov8Var2;
                }
                ov8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(p0c.u0(p0c.W7, k0cVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, bm.M(10.0f) * e, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232256).mutate();
                this.U = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable = this.U;
            drawable.setBounds((int) (width - (((drawable.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.U.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
            this.U.setAlpha((int) (e * 255.0f));
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.F = z;
    }

    public final void f(int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = pk7.u1(this.x).Q2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == qi3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = qi3.j(requirementToContact);
        this.O.g(this.P, true);
        invalidate();
    }

    public yi2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public xxa getStatusTextView() {
        return this.c;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        float f2 = 0.0f;
        int i = (this.O.e(this.P) > 0.0f ? 1 : (this.O.e(this.P) == 0.0f ? 0 : -1));
        k0c k0cVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int u0 = p0c.u0(p0c.Q6, k0cVar);
            Paint paint = this.K;
            paint.setColor(u0);
            mf0 mf0Var = this.a;
            canvas.drawCircle((mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft(), (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop(), (bm.M(4.0f) * this.J) + bm.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = wi6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = bm.M(f);
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - bm.M(f2);
            if (this.L) {
                p0c.i0.setColor(p0c.u0(p0c.Pg, k0cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), p0c.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), p0c.U0(k0cVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            z = yi2Var.a.q;
        } else {
            z = this.I;
        }
        if (z) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        Object obj = this.f;
        if ((obj instanceof String) && !"premium".equalsIgnoreCase((String) obj) && !"miniapps".equalsIgnoreCase((String) this.f)) {
            f = 50.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override
    public final void updateColors() {
        int textColor;
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = xxaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    xxaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.invalidate();
        }
        try {
            if (this.s && mf0Var != null) {
                Drawable s = mf0Var.getImageReceiver().s();
                if (s instanceof ad0) {
                    ((ad0) s).h(p0c.v0(null, p0c.N7, false), p0c.v0(null, p0c.U7, false));
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public xj5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
