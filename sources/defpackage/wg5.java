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
public final class wg5 extends FrameLayout implements ptb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final stb N;
    public final um O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public gq8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final bf0 a;
    public final dg0 b;
    public final ura c;
    public final ei2 d;
    public final pc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public wg5(int i, int i2, stb stbVar, Context context, boolean z, boolean z2) {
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
        this.x = ygc.t0;
        this.O = new um(this, 0L, 350L, k63.h);
        this.N = stbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z3 = qf6.a0;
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
        addView(bf0Var, sye.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 2);
        this.b = dg0Var;
        es7.i(dg0Var);
        if (z2) {
            i4 = wtb.eh;
        } else {
            i4 = wtb.G6;
        }
        uub.W(dg0Var, i4, stbVar);
        dg0Var.setTypeface(pl.o());
        dg0Var.setTextSize(16);
        if (qf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        dg0Var.setGravity(i5 | 48);
        boolean z4 = qf6.a0;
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
        addView(dg0Var, sye.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(14);
        if (qf6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        uraVar.setGravity(i9 | 48);
        boolean z5 = qf6.a0;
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
        addView(uraVar, sye.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.d = ei2Var;
            ei2Var.b(-1, wtb.d6, wtb.k7);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(3);
            boolean z6 = qf6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(ei2Var, sye.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static pc0 a(boolean z) {
        float f;
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        pc0Var.p = f;
        pc0Var.h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
        return pc0Var;
    }

    public static qo2 b(Context context, boolean z) {
        qo2 qo2Var = new qo2(new fk5(new gq8(wtb.Dk, wtb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(2131232370), 0, 0);
        if (z) {
            int M = pl.M(18.0f);
            int M2 = pl.M(18.0f);
            qo2Var.e = M;
            qo2Var.f = M2;
        }
        return qo2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new yh4(this, (byte) 13));
                this.H.addListener(new be5(this, (byte) 2));
                this.H.setDuration(180L);
                this.H.setInterpolator(k63.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                bf0 bf0Var = this.a;
                bf0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                bf0Var.setScaleY(f2);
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
        gq8 gq8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            bf0 bf0Var = this.a;
            float height = (bf0Var.getHeight() / 2.0f) + bf0Var.getY() + pl.M(18.0f);
            float width = (bf0Var.getWidth() / 2.0f) + bf0Var.getX() + pl.M(18.0f);
            canvas.save();
            Paint paint2 = wtb.s0;
            int i = wtb.d6;
            stb stbVar = this.N;
            paint2.setColor(wtb.v0(i, stbVar));
            canvas.drawCircle(width, height, pl.M(11.33f) * d, wtb.s0);
            if (this.R == null) {
                gq8 gq8Var2 = this.T;
                if (gq8Var2 == null) {
                    gq8 gq8Var3 = new gq8(wtb.Ck, wtb.Dk, -1, -1, this.N);
                    this.T = gq8Var3;
                    gq8Var = gq8Var3;
                } else {
                    gq8Var = gq8Var2;
                }
                gq8Var.d((int) (width - pl.M(10.0f)), 0.0f, (int) (height - pl.M(10.0f)), (int) (pl.M(10.0f) + width), 0.0f, (int) (pl.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(wtb.v0(wtb.c8, stbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, pl.M(10.0f) * d, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = ah7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == vh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = vh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public ei2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public ura getStatusTextView() {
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
        stb stbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = wtb.v0(wtb.W6, stbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            bf0 bf0Var = this.a;
            canvas.drawCircle((bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft(), (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop(), (pl.M(4.0f) * this.J) + pl.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = qf6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = pl.M(f);
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - pl.M(f2);
            if (this.L) {
                wtb.k0.setColor(wtb.v0(wtb.Xg, stbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), wtb.k0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), wtb.U0("paintDivider", stbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            z = ei2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.setEnabled(z);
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
        ura uraVar = this.c;
        if (uraVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = uraVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    uraVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        bf0 bf0Var = this.a;
        if (bf0Var != null) {
            bf0Var.invalidate();
        }
        try {
            if (this.s && bf0Var != null) {
                Drawable t = bf0Var.getImageReceiver().t();
                if (t instanceof pc0) {
                    ((pc0) t).h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
                    bf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public wg5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
