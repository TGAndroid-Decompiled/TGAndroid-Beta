package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wr1 extends tu1 {
    public final pn4 A3;
    public final nva B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final bw1 G3;
    public int g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public int n3;
    public int o3;
    public long p3;
    public float q3;
    public float r3;
    public boolean s3;
    public final float t3;
    public final Paint u3;
    public final Paint v3;
    public final pn4 w3;
    public final nva x3;
    public final pn4 y3;
    public final nva z3;

    public wr1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(bw1Var, context, zv1Var);
        this.G3 = bw1Var;
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList(10);
        this.t3 = 2000.0f;
        Paint paint = new Paint(1);
        this.u3 = paint;
        Paint paint2 = new Paint(1);
        this.v3 = paint2;
        pn4 pn4Var = new pn4(0.0f);
        this.w3 = pn4Var;
        nva nvaVar = new nva(pn4Var);
        nvaVar.h = 0.0f;
        nvaVar.g = 2000.0f;
        nvaVar.m = cq1.j(0.0f, 1500.0f, 1.0f);
        nvaVar.b(new su3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar2, float f, float f2) {
                byte b = r2;
                wr1 wr1Var = this.b;
                switch (b) {
                    case 0:
                        wr1Var.invalidate();
                        return;
                    case 1:
                        wr1Var.invalidate();
                        return;
                    default:
                        wr1Var.invalidate();
                        return;
                }
            }
        });
        this.x3 = nvaVar;
        pn4 pn4Var2 = new pn4(0.0f);
        this.y3 = pn4Var2;
        nva nvaVar2 = new nva(pn4Var2);
        nvaVar2.h = 0.0f;
        nvaVar2.m = cq1.j(0.0f, 400.0f, 0.5f);
        nvaVar2.b(new su3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar22, float f, float f2) {
                byte b = r2;
                wr1 wr1Var = this.b;
                switch (b) {
                    case 0:
                        wr1Var.invalidate();
                        return;
                    case 1:
                        wr1Var.invalidate();
                        return;
                    default:
                        wr1Var.invalidate();
                        return;
                }
            }
        });
        this.z3 = nvaVar2;
        pn4 pn4Var3 = new pn4(0.0f);
        this.A3 = pn4Var3;
        nva nvaVar3 = new nva(pn4Var3);
        nvaVar3.h = 0.0f;
        nvaVar3.m = cq1.j(0.0f, 200.0f, 1.0f);
        nvaVar3.b(new su3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar22, float f, float f2) {
                byte b = r2;
                wr1 wr1Var = this.b;
                switch (b) {
                    case 0:
                        wr1Var.invalidate();
                        return;
                    case 1:
                        wr1Var.invalidate();
                        return;
                    default:
                        wr1Var.invalidate();
                        return;
                }
            }
        });
        this.B3 = nvaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ol.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ol.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        bw1 bw1Var = this.G3;
        if (z && (velocityTracker = bw1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = bw1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = bw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            bw1Var.D9 = null;
        }
        bw1Var.A9 = false;
        bw1Var.C0.R = true;
        l6c l6cVar = bw1Var.n0;
        if (l6cVar != null) {
            l6cVar.settle(f);
        }
    }

    @Override
    public final boolean J0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        o87 T6;
        t87 t87Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        bw1 bw1Var = this.G3;
        if (motionEvent != null) {
            bw1Var.R4 = true;
        }
        if (bw1Var.k8() && bw1Var.x9 == null) {
            if (motionEvent == null) {
                if (bw1Var.A9) {
                    I1(false);
                }
                bw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) bw1Var).inPreviewMode;
                    if (!z2 && !bw1Var.A7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bw1Var.z9 = z3;
                    if (!z3) {
                        bw1Var.A9 = false;
                    } else {
                        bw1Var.A9 = false;
                        bw1Var.B9 = motionEvent.getX();
                        bw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = bw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        bw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (bw1Var.z9 || bw1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = bw1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - bw1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - bw1Var.C9);
                        if (bw1Var.z9 && !bw1Var.A9 && getScrollState() == 0 && x <= (-ol.a1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && bw1Var.C6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            bw1Var.C0.R = false;
                            bw1Var.z9 = false;
                            bw1Var.A9 = true;
                            bw1Var.B9 = motionEvent.getX();
                            l6c l6cVar = bw1Var.n0;
                            ValueAnimator valueAnimator = l6cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                l6cVar.K = null;
                            }
                            ol.u1(bw1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (bw1Var.A9) {
                            bw1Var.n0.setProgress((-(motionEvent.getX() - bw1Var.B9)) / bw1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (bw1Var.A9) {
                            VelocityTracker velocityTracker3 = bw1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        bw1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !bw1Var.E9 && !bw1Var.y9 && bw1Var.x9 == null) {
            z = ((e) bw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof ld2)) {
                    if (pressedChildView instanceof em1) {
                        em1 em1Var = (em1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (em1Var.V()) {
                            dvc dvcVar = em1Var.J0;
                            float f3 = (x2 - em1Var.L0) - (em1Var.k0 / 2.0f);
                            float paddingTop = (y - em1Var.M0) - em1Var.getPaddingTop();
                            cvc cvcVar = dvcVar.m;
                            if (cvcVar != null && cvcVar.n && dvcVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (bw1Var.x9 != null) {
                    bw1Var.Bc(0.0f);
                }
                bw1Var.x9 = pressedChildView;
                t87 p7 = bw1Var.p7();
                boolean O4 = bw1Var.O4(p7);
                int i = bw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && bw1Var.s4 == bw1Var.getUserConfig().e())) && (((arrayList = bw1Var.p4) == null || !arrayList.contains(p7)) && ((bw1Var.Z6(p7) != 1 || (t87.B0(p7.k) != bw1Var.d7 && !p7.m5())) && ((bw1Var.h != null || p7.e1() >= 0) && (((chat2 = bw1Var.e) == null || !ne2.c0(chat2) || O4) && !bw1Var.A7() && (!t87.c3(p7.k) || !p7.N3())))))) {
                    this.o3 = motionEvent.getPointerId(0);
                    bw1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
                bw1Var.Bc(0.0f);
                bw1Var.x9 = null;
                return;
            }
        }
        if (bw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(ol.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && bw1Var.y9 && !bw1Var.E9 && max <= (-ol.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                bw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                bw1Var.C0.R = false;
                bw1Var.y9 = false;
                bw1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (bw1Var.E9) {
                if (Math.abs(max) >= ol.M(50.0f)) {
                    if (!this.s3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.s3 = true;
                    }
                } else {
                    this.s3 = false;
                }
                float f4 = max;
                bw1Var.Bc(f4);
                t87 p72 = bw1Var.p7();
                if (p72 != null && (p72.g4() || t87.K4(p72.k))) {
                    bw1Var.vd(false, false);
                }
                View view = bw1Var.x9;
                if (view instanceof ld2) {
                    K1((ld2) view, f4);
                }
                invalidate();
            }
        } else if (bw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.o3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = bw1Var.x9;
                if (view2 instanceof ld2) {
                    f2 = ((ld2) view2).U1(false);
                } else if (view2 instanceof em1) {
                    f2 = ((em1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= ol.M(50.0f)) {
                    t87 p73 = bw1Var.p7();
                    boolean O42 = bw1Var.O4(p73);
                    rs1 rs1Var = bw1Var.d1;
                    if ((rs1Var != null && rs1Var.getVisibility() == 0 && ((!bw1Var.X0 || !O42) && !p73.X1)) || ((chat = bw1Var.e) != null && ((ne2.r0(chat) && !bw1Var.j8()) || ((ne2.T(bw1Var.e) && !ne2.w(5, bw1Var.e) && !bw1Var.e.megagroup) || !ne2.n(bw1Var.e))))) {
                        if (p73.c1() != 0 && (T6 = bw1Var.T6(p73.c1())) != null && (t87Var = T6.h) != null) {
                            p73 = t87Var;
                        }
                        bw1Var.F5 = p73;
                        Bundle j = jg4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        bw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        rl3 rl3Var = new rl3(j);
                        rl3Var.E2 = bw1Var;
                        bw1Var.presentFragment(rl3Var);
                    } else {
                        bw1Var.dc(bw1Var.p7());
                    }
                }
            }
            View view3 = bw1Var.x9;
            if (view3 instanceof ld2) {
                f = ((ld2) view3).getSlidingOffsetX();
            } else if (view3 instanceof em1) {
                f = ((em1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.r3 = f;
            if (f == 0.0f) {
                bw1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            bw1Var.y9 = false;
            bw1Var.E9 = false;
            bw1Var.C0.R = true;
        }
    }

    public final void K1(ld2 ld2Var, float f) {
        o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != ld2Var && (childAt instanceof ld2)) {
                ld2 ld2Var2 = (ld2) childAt;
                if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    ld2Var2.setSlidingOffset(f);
                    ld2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bw1 bw1Var = this.G3;
        bw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (bw1Var.ma != 0.0f) {
            int save = canvas.save();
            if (bw1Var.ta != 0.0f) {
                f = (bw1Var.A0.getMeasuredHeight() - bw1Var.ma) * bw1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-bw1Var.ma) - f;
            bw1Var.Ya = f2;
            canvas.translate(0.0f, f2);
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.G3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t69 t69Var;
        a aVar;
        bw1 bw1Var = this.G3;
        qu1 qu1Var = bw1Var.w9;
        qu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(qu1Var.f0);
            qu1Var.z = false;
        }
        if (!this.W1 && ((t69Var = bw1Var.wa) == null || !t69Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) bw1Var).actionBar;
            if (!aVar.B() && !bw1Var.b8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || bw1Var.A9) {
                    return true;
                }
            } else {
                return onInterceptTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wr1 wr1Var;
        ku1 ku1Var;
        View view;
        t87 messageObject;
        int i5;
        float f;
        bw1 bw1Var = this.G3;
        if (bw1Var.xb && bw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
        if (bw1Var.xb && bw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && bw1Var.D0 != null) {
            bw1Var.xb = false;
            bw1Var.C0.G = false;
            t87 t87Var = (t87) bw1Var.G6[0].get(bw1Var.yb);
            if (t87Var != null) {
                i5 = bw1Var.M6.indexOf(t87Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                zr1 zr1Var = bw1Var.C0;
                int i6 = bw1Var.D0.K + i5;
                int M = ol.M(50.0f) + bw1Var.g7(t87Var);
                if (bw1Var.Bb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                zr1Var.h1(i6, Math.max(M, ol.M(f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (bw1Var.yb != 0 && (wr1Var = bw1Var.A0) != null && (ku1Var = bw1Var.D0) != null && !ku1Var.O && !wr1Var.W1) {
            int childCount = wr1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = bw1Var.A0.getChildAt(i7);
                    if ((view instanceof ld2) && (messageObject = ((ld2) view).getMessageObject()) != null && messageObject.e1() == bw1Var.yb && t87.B0(messageObject.k) == bw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = bw1Var.zb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    bw1Var.Ya();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (bw1Var.A0.getPaddingTop() > 0 && !bw1Var.xb) {
                    bw1Var.zb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    bw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.g3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                bw1Var.G7(false);
            }
            this.g3 = i10;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            yr1 yr1Var = bw1Var.B0;
            if (yr1Var != null) {
                yr1Var.g();
            }
            bw1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        bw1Var.j6 = false;
        qu1 qu1Var = bw1Var.w9;
        if (qu1Var != null && qu1Var.w()) {
            bw1Var.w9.v();
        }
        bw1Var.O7();
        bw1Var.g8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        qe2 qe2Var;
        bw1 bw1Var = this.G3;
        cn0 cn0Var = bw1Var.ud;
        qu1 qu1Var = bw1Var.w9;
        qu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(qu1Var.f0);
            qu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            bw1Var.Ra = true;
        }
        if (bw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, bw1Var.ma / ol.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (qe2Var = bw1Var.oa) != null && !qe2Var.S) {
                if (qe2Var.L != 1.0f) {
                    float f = bw1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, ol.M(8.0f) + f);
                    bw1Var.pa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final wr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            wr1 wr1Var = this.b;
                            switch (b) {
                                case 0:
                                    bw1 bw1Var2 = wr1Var.G3;
                                    bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    bw1 bw1Var3 = wr1Var.G3;
                                    bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    bw1 bw1Var4 = wr1Var.G3;
                                    bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bw1Var4.A0.invalidate();
                                    return;
                                default:
                                    bw1 bw1Var5 = wr1Var.G3;
                                    bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    j63 j63Var = j63.f;
                    ofFloat.setInterpolator(j63Var);
                    ofFloat.start();
                    final qe2 qe2Var2 = bw1Var.oa;
                    ap1 ap1Var = new ap1(this, (byte) 6);
                    AnimatorSet animatorSet = qe2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        qe2Var2.K.cancel();
                    }
                    qe2Var2.Z = ap1Var;
                    qe2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(qe2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            qe2 qe2Var3 = qe2Var2;
                            qe2Var3.getClass();
                            switch (b) {
                                case 0:
                                    qe2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    qe2Var3.U.invalidate();
                                    wr1 wr1Var = qe2Var3.b0;
                                    if (wr1Var != null) {
                                        wr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    qe2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wr1 wr1Var2 = qe2Var3.b0;
                                    if (wr1Var2 != null) {
                                        wr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(qe2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            qe2 qe2Var3 = qe2Var2;
                            qe2Var3.getClass();
                            switch (b) {
                                case 0:
                                    qe2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    qe2Var3.U.invalidate();
                                    wr1 wr1Var = qe2Var3.b0;
                                    if (wr1Var != null) {
                                        wr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    qe2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wr1 wr1Var2 = qe2Var3.b0;
                                    if (wr1Var2 != null) {
                                        wr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    qe2Var2.K.addListener(new z81(qe2Var2, (byte) 24));
                    qe2Var2.K.playTogether(ofFloat2, ofFloat3);
                    qe2Var2.K.setDuration(120L);
                    qe2Var2.K.setInterpolator(j63Var);
                    qe2Var2.K.start();
                } else {
                    bw1Var.G4();
                }
            } else {
                qe2 qe2Var3 = bw1Var.oa;
                if (qe2Var3 != null && qe2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    qe2 qe2Var4 = bw1Var.oa;
                    if (currentTimeMillis - qe2Var4.V < 500 && qe2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        bw1Var.pa = animatorSet2;
                        if (bw1Var.oa != null) {
                            cn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(bw1Var.ma, ol.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final wr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                wr1 wr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        bw1 bw1Var2 = wr1Var.G3;
                                        bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        bw1 bw1Var3 = wr1Var.G3;
                                        bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        bw1 bw1Var4 = wr1Var.G3;
                                        bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        bw1 bw1Var5 = wr1Var.G3;
                                        bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(j63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ol.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final wr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                wr1 wr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        bw1 bw1Var2 = wr1Var.G3;
                                        bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        bw1 bw1Var3 = wr1Var.G3;
                                        bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        bw1 bw1Var4 = wr1Var.G3;
                                        bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        bw1 bw1Var5 = wr1Var.G3;
                                        bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(pc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(bw1Var.ma, 0.0f);
                bw1Var.pa = ofFloat6;
                if (bw1Var.oa != null) {
                    cn0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final wr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        wr1 wr1Var = this.b;
                        switch (b) {
                            case 0:
                                bw1 bw1Var2 = wr1Var.G3;
                                bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var2.A0.invalidate();
                                return;
                            case 1:
                                bw1 bw1Var3 = wr1Var.G3;
                                bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var3.A0.invalidate();
                                return;
                            case 2:
                                bw1 bw1Var4 = wr1Var.G3;
                                bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var4.A0.invalidate();
                                return;
                            default:
                                bw1 bw1Var5 = wr1Var.G3;
                                bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(pc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) bw1Var).actionBar;
            if (!aVar.B() && !bw1Var.b8()) {
                J1(motionEvent);
                if (bw1Var.E9 || bw1Var.A9 || onTouchEvent) {
                    return true;
                }
            } else {
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        o87 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            t87 messageObject = ld2Var.getMessageObject();
            if (!messageObject.I3() && !messageObject.U2() && (currentMessagesGroup = ld2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof ld2)) {
                        ld2 ld2Var2 = (ld2) childAt;
                        if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            ld2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        xr9 g4;
        o7d o7dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof ld2) && (g4 = ((ld2) view).g4()) != null && (o7dVar = g4.g0) != null && g4.h0 && o7dVar.w && !o7dVar.E) {
                if (o7dVar.x) {
                    if (!o7dVar.y && (o7dVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        kw1 kw1Var = this.G3.Jc;
        if (kw1Var.b != 0) {
            int childCount = kw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                kw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(xc9 xc9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(xc9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            bw1 bw1Var = this.G3;
            bw1Var.N7();
            bw1Var.P7();
        }
    }
}
