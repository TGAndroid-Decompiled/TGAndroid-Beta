package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;
public final class zg5 extends ViewGroup implements vk2, ax7, lc4 {
    public static final Rect P = new Rect();
    public final s45 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public wg5 M;
    public final s41 N;
    public final RectF O;
    public final fo0 a;
    public final fo0 b;
    public final wk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final vf1 h;
    public final ImageReceiver n;
    public cn r;
    public af9 s;
    public final qza w;
    public xg5 x;
    public boolean y;

    public zg5(Context context) {
        super(context);
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 320L, false);
        this.b = new fo0(1, this, i63Var, 320L, false);
        this.c = new wk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        vf1 vf1Var = new vf1();
        this.h = vf1Var;
        this.H = new s45(this, (byte) 14);
        this.N = new s41(this, (byte) 6);
        this.O = new RectF();
        qza qzaVar = new qza(context);
        this.w = qzaVar;
        qzaVar.setDisablePaddingsOffset(true);
        qzaVar.setTextSize(14.0f);
        qzaVar.setTextColor(-1);
        qzaVar.setLinkTextColor(-11683585);
        qzaVar.setHintTextColor(-1);
        addView(qzaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.o0(nm.M(11.0f));
        vf1Var.c.setStrokeWidth(nm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean F0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        vf1 vf1Var = this.h;
        vf1Var.a.setAlpha(round);
        vf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final void I(float f, float f2) {
        wg5 wg5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (wg5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((zd3) wg5Var).x0(groupCallMessage);
        }
    }

    @Override
    public final boolean I1() {
        return false;
    }

    @Override
    public final boolean J0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    public final int a(float f, float f2) {
        xg5 xg5Var = this.x;
        if (xg5Var != null) {
            RectF rectF = xg5Var.e;
            RectF rectF2 = this.O;
            rectF2.set(rectF);
            rectF2.inset(-nm.M(5.0f), -nm.M(5.0f));
            if (rectF2.contains(f, f2)) {
                return 1;
            }
            if (this.x.c.contains(f, f2)) {
                return 0;
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xg5 xg5Var = this.x;
        if (xg5Var != null) {
            canvas.drawPath(xg5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.I != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.K) {
                    f += view.getY();
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        return;
                    }
                }
                canvas.save();
                canvas.clipPath(this.x.d);
                canvas.translate(0.0f, -f);
                float f2 = this.J;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.I);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.O;
                rectF2.set(rectF);
                rectF2.inset(nm.M(1.0f), nm.M(1.0f));
                this.h.a(nm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            cn cnVar = this.r;
            if (cnVar != null) {
                cnVar.draw(canvas);
            }
        }
    }

    @Override
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.L;
    }

    public float getReactionCenterX() {
        xg5 xg5Var = this.x;
        if (xg5Var != null) {
            return xg5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        cn cnVar = this.r;
        if (cnVar != null) {
            cnVar.b(this);
        }
        ex7.e().b(this, ex7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.H);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.n.J();
        cn cnVar = this.r;
        if (cnVar != null) {
            cnVar.o(this);
        }
        ex7.e().n(this, ex7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xg5 xg5Var = this.x;
        if (xg5Var == null) {
            return;
        }
        int round = Math.round(xg5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        qza qzaVar = this.w;
        qzaVar.layout(round, round2, qzaVar.getMeasuredWidth() + round, qzaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        xg5 xg5Var = this.x;
        if (xg5Var == null || this.y || xg5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            af9 af9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - nm.M(44.0f), Integer.MIN_VALUE);
            qza qzaVar = this.w;
            qzaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = qzaVar.getMeasuredWidth();
            if (af9Var == null) {
                ceil = nm.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + nm.M(70.0f);
            }
            int e = zt6.e(8.0f, qzaVar.getMeasuredHeight(), nm.M(28.0f));
            xg5 xg5Var2 = new xg5();
            xg5Var2.a = size;
            xg5Var2.b = e;
            RectF rectF = xg5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            xg5Var2.d.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), Path.Direction.CW);
            if (qzaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = xg5Var2.e;
            rectF2.set(0.0f, 0.0f, nm.M(22.0f), nm.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-nm.M(4.0f)) - rectF2.width(), nm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(nm.M(4.0f), nm.M(3.0f));
            }
            RectF rectF3 = xg5Var2.f;
            rectF3.set(0.0f, 0.0f, nm.M(28.0f), nm.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + nm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - nm.M(33.0f), 0.0f);
            }
            rectF3.inset(nm.M(1.0f), nm.M(1.0f));
            float M = (rectF.top + nm.M(19.0f)) - qzaVar.getLayout().getLineBaseline(0);
            PointF pointF = xg5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - nm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + nm.M(32.0f), 0.0f);
            }
            this.x = xg5Var2;
            this.d.i0(rectF2);
            this.n.i0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = P;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + nm.M(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        s45 s45Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(s45Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(s45Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = mk7.w1(t9f.w0).f2(groupCallMessage.fromId);
        String l = gj3.l(f2);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.q(f2);
        this.d.S(f2, sd0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.b0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        af9 af9Var = groupCallMessage.visibleReaction;
        qza qzaVar = this.w;
        if (af9Var == null) {
            CharSequence k0 = dc7.k0(groupCallMessage.message, false, true, qzaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b2 = b(k0);
            if (b != b2) {
                if (b2) {
                    c = 8295;
                } else {
                    c = 8294;
                }
                spannableStringBuilder2.append(c);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(k0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (af9Var.f != null) {
            lsb lsbVar = (lsb) zz6.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (lsbVar != null) {
                imageReceiver.b0(au5.b(lsbVar.select_animation), "28_28", null, null, null, 0);
            }
        } else if (af9Var.g != 0) {
            cn cnVar = new cn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        qzaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(wg5 wg5Var) {
        this.M = wg5Var;
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void k(View view, float f, float f2) {
    }

    @Override
    public final void r1(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }
}
