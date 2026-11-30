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
public final class zd5 extends FrameLayout implements hqb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final kqb N;
    public final lm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public dn8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final de0 a;
    public final ff0 b;
    public final qoa c;
    public final xg2 d;
    public final rb0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public zd5(int i, int i2, kqb kqbVar, Context context, boolean z, boolean z2) {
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
        this.x = pdc.t0;
        this.O = new lm(this, 0L, 350L, t43.h);
        this.N = kqbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(24.0f));
        boolean z3 = sc6.a0;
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
        addView(de0Var, que.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        ff0 ff0Var = new ff0(context, (byte) 2);
        this.b = ff0Var;
        ep7.i(ff0Var);
        if (z2) {
            i4 = pqb.eh;
        } else {
            i4 = pqb.G6;
        }
        nrb.W(ff0Var, i4, kqbVar);
        ff0Var.setTypeface(gl.o());
        ff0Var.setTextSize(16);
        if (sc6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ff0Var.setGravity(i5 | 48);
        boolean z4 = sc6.a0;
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
        addView(ff0Var, que.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        qoaVar.setTextSize(14);
        if (sc6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        qoaVar.setGravity(i9 | 48);
        boolean z5 = sc6.a0;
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
        addView(qoaVar, que.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.d = xg2Var;
            xg2Var.b(-1, pqb.d6, pqb.k7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z6 = sc6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(xg2Var, que.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static rb0 a(boolean z) {
        float f;
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        rb0Var.p = f;
        rb0Var.h(pqb.w0(null, pqb.T7, false), pqb.w0(null, pqb.a8, false));
        return rb0Var;
    }

    public static in2 b(Context context, boolean z) {
        in2 in2Var = new in2(new ih5(new dn8(pqb.Dk, pqb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(2131232370), 0, 0);
        if (z) {
            int M = gl.M(18.0f);
            int M2 = gl.M(18.0f);
            in2Var.e = M;
            in2Var.f = M2;
        }
        return in2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new zh4(this, (byte) 10));
                this.H.addListener(new yd5(this, (byte) 0));
                this.H.setDuration(180L);
                this.H.setInterpolator(t43.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                de0 de0Var = this.a;
                de0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                de0Var.setScaleY(f2);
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
        dn8 dn8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            de0 de0Var = this.a;
            float height = (de0Var.getHeight() / 2.0f) + de0Var.getY() + gl.M(18.0f);
            float width = (de0Var.getWidth() / 2.0f) + de0Var.getX() + gl.M(18.0f);
            canvas.save();
            Paint paint2 = pqb.s0;
            int i = pqb.d6;
            kqb kqbVar = this.N;
            paint2.setColor(pqb.v0(i, kqbVar));
            canvas.drawCircle(width, height, gl.M(11.33f) * d, pqb.s0);
            if (this.R == null) {
                dn8 dn8Var2 = this.T;
                if (dn8Var2 == null) {
                    dn8 dn8Var3 = new dn8(pqb.Ck, pqb.Dk, -1, -1, this.N);
                    this.T = dn8Var3;
                    dn8Var = dn8Var3;
                } else {
                    dn8Var = dn8Var2;
                }
                dn8Var.d((int) (width - gl.M(10.0f)), 0.0f, (int) (height - gl.M(10.0f)), (int) (gl.M(10.0f) + width), 0.0f, (int) (gl.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(pqb.v0(pqb.c8, kqbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, gl.M(10.0f) * d, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232250).mutate();
                this.U = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable = this.U;
            drawable.setBounds((int) (width - (((drawable.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.U.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
            this.U.setAlpha((int) (d * 255.0f));
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.F = z;
    }

    public final void f(int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = ce7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == fg3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = fg3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public xg2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public qoa getStatusTextView() {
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
        int i = (this.O.d(this.P) > 0.0f ? 1 : (this.O.d(this.P) == 0.0f ? 0 : -1));
        kqb kqbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = pqb.v0(pqb.W6, kqbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            de0 de0Var = this.a;
            canvas.drawCircle((de0Var.getMeasuredWidth() / 2) + de0Var.getLeft(), (de0Var.getMeasuredHeight() / 2) + de0Var.getTop(), (gl.M(4.0f) * this.J) + gl.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = sc6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = gl.M(f);
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - gl.M(f2);
            if (this.L) {
                pqb.k0.setColor(pqb.v0(pqb.Xg, kqbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), pqb.k0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), pqb.U0("paintDivider", kqbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            z = xg2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.setEnabled(z);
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
        qoa qoaVar = this.c;
        if (qoaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = qoaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    qoaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        de0 de0Var = this.a;
        if (de0Var != null) {
            de0Var.invalidate();
        }
        try {
            if (this.s && de0Var != null) {
                Drawable t = de0Var.getImageReceiver().t();
                if (t instanceof rb0) {
                    ((rb0) t).h(pqb.w0(null, pqb.T7, false), pqb.w0(null, pqb.a8, false));
                    de0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public zd5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
