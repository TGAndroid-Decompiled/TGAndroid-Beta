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
public final class xg5 extends ViewGroup implements uk2, uv7, kc4 {
    public static final Rect P = new Rect();
    public final r45 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public ug5 M;
    public final r41 N;
    public final RectF O;
    public final fo0 a;
    public final fo0 b;
    public final vk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final uf1 h;
    public final ImageReceiver n;
    public cn r;
    public id9 s;
    public final vxa w;
    public vg5 x;
    public boolean y;

    public xg5(Context context) {
        super(context);
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 320L, false);
        this.b = new fo0(1, this, h63Var, 320L, false);
        this.c = new vk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        uf1 uf1Var = new uf1();
        this.h = uf1Var;
        this.H = new r45(this, (byte) 14);
        this.N = new r41(this, (byte) 6);
        this.O = new RectF();
        vxa vxaVar = new vxa(context);
        this.w = vxaVar;
        vxaVar.setDisablePaddingsOffset(true);
        vxaVar.setTextSize(14.0f);
        vxaVar.setTextColor(-1);
        vxaVar.setLinkTextColor(-11683585);
        vxaVar.setHintTextColor(-1);
        addView(vxaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.o0(nm.M(11.0f));
        uf1Var.c.setStrokeWidth(nm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean E0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        uf1 uf1Var = this.h;
        uf1Var.a.setAlpha(round);
        uf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final boolean H1() {
        return false;
    }

    @Override
    public final void I(float f, float f2) {
        ug5 ug5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (ug5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((yd3) ug5Var).y0(groupCallMessage);
        }
    }

    @Override
    public final boolean I0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean V() {
        return true;
    }

    public final int a(float f, float f2) {
        vg5 vg5Var = this.x;
        if (vg5Var != null) {
            RectF rectF = vg5Var.e;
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
        if (i == yv7.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vg5 vg5Var = this.x;
        if (vg5Var != null) {
            canvas.drawPath(vg5Var.d, this.e);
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
        vg5 vg5Var = this.x;
        if (vg5Var != null) {
            return vg5Var.f.centerX();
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
        yv7.e().b(this, yv7.r4);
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
        yv7.e().n(this, yv7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vg5 vg5Var = this.x;
        if (vg5Var == null) {
            return;
        }
        int round = Math.round(vg5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        vxa vxaVar = this.w;
        vxaVar.layout(round, round2, vxaVar.getMeasuredWidth() + round, vxaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        vg5 vg5Var = this.x;
        if (vg5Var == null || this.y || vg5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            id9 id9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - nm.M(44.0f), Integer.MIN_VALUE);
            vxa vxaVar = this.w;
            vxaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = vxaVar.getMeasuredWidth();
            if (id9Var == null) {
                ceil = nm.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + nm.M(70.0f);
            }
            int e = ss6.e(8.0f, vxaVar.getMeasuredHeight(), nm.M(28.0f));
            vg5 vg5Var2 = new vg5();
            vg5Var2.a = size;
            vg5Var2.b = e;
            RectF rectF = vg5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            vg5Var2.d.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), Path.Direction.CW);
            if (vxaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = vg5Var2.e;
            rectF2.set(0.0f, 0.0f, nm.M(22.0f), nm.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-nm.M(4.0f)) - rectF2.width(), nm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(nm.M(4.0f), nm.M(3.0f));
            }
            RectF rectF3 = vg5Var2.f;
            rectF3.set(0.0f, 0.0f, nm.M(28.0f), nm.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + nm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - nm.M(33.0f), 0.0f);
            }
            rectF3.inset(nm.M(1.0f), nm.M(1.0f));
            float M = (rectF.top + nm.M(19.0f)) - vxaVar.getLayout().getLineBaseline(0);
            PointF pointF = vg5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - nm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + nm.M(32.0f), 0.0f);
            }
            this.x = vg5Var2;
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
        r45 r45Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(r45Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(r45Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = gj7.w1(b6f.w0).f2(groupCallMessage.fromId);
        String l = fj3.l(f2);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.q(f2);
        this.d.S(f2, sd0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.b0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        id9 id9Var = groupCallMessage.visibleReaction;
        vxa vxaVar = this.w;
        if (id9Var == null) {
            CharSequence k0 = xa7.k0(groupCallMessage.message, false, true, vxaVar.getPaint());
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
        } else if (id9Var.f != null) {
            dqb dqbVar = (dqb) sy6.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (dqbVar != null) {
                imageReceiver.b0(yt5.b(dqbVar.select_animation), "28_28", null, null, null, 0);
            }
        } else if (id9Var.g != 0) {
            cn cnVar = new cn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        vxaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(ug5 ug5Var) {
        this.M = ug5Var;
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void a0(float f, int i) {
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
