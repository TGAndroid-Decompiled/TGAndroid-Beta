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
public final class xr1 extends uu1 {
    public final qn4 A3;
    public final nva B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final cw1 G3;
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
    public final qn4 w3;
    public final nva x3;
    public final qn4 y3;
    public final nva z3;

    public xr1(cw1 cw1Var, Context context, aw1 aw1Var) {
        super(cw1Var, context, aw1Var);
        this.G3 = cw1Var;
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
        qn4 qn4Var = new qn4(0.0f);
        this.w3 = qn4Var;
        nva nvaVar = new nva(qn4Var);
        nvaVar.h = 0.0f;
        nvaVar.g = 2000.0f;
        nvaVar.m = dq1.k(0.0f, 1500.0f, 1.0f);
        nvaVar.b(new tu3(this) {
            public final xr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar2, float f, float f2) {
                byte b = r2;
                xr1 xr1Var = this.b;
                switch (b) {
                    case 0:
                        xr1Var.invalidate();
                        return;
                    case 1:
                        xr1Var.invalidate();
                        return;
                    default:
                        xr1Var.invalidate();
                        return;
                }
            }
        });
        this.x3 = nvaVar;
        qn4 qn4Var2 = new qn4(0.0f);
        this.y3 = qn4Var2;
        nva nvaVar2 = new nva(qn4Var2);
        nvaVar2.h = 0.0f;
        nvaVar2.m = dq1.k(0.0f, 400.0f, 0.5f);
        nvaVar2.b(new tu3(this) {
            public final xr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar22, float f, float f2) {
                byte b = r2;
                xr1 xr1Var = this.b;
                switch (b) {
                    case 0:
                        xr1Var.invalidate();
                        return;
                    case 1:
                        xr1Var.invalidate();
                        return;
                    default:
                        xr1Var.invalidate();
                        return;
                }
            }
        });
        this.z3 = nvaVar2;
        qn4 qn4Var3 = new qn4(0.0f);
        this.A3 = qn4Var3;
        nva nvaVar3 = new nva(qn4Var3);
        nvaVar3.h = 0.0f;
        nvaVar3.m = dq1.k(0.0f, 200.0f, 1.0f);
        nvaVar3.b(new tu3(this) {
            public final xr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar22, float f, float f2) {
                byte b = r2;
                xr1 xr1Var = this.b;
                switch (b) {
                    case 0:
                        xr1Var.invalidate();
                        return;
                    case 1:
                        xr1Var.invalidate();
                        return;
                    default:
                        xr1Var.invalidate();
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
        paint.setStrokeWidth(pl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pl.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        cw1 cw1Var = this.G3;
        if (z && (velocityTracker = cw1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = cw1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = cw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            cw1Var.D9 = null;
        }
        cw1Var.A9 = false;
        cw1Var.C0.R = true;
        l6c l6cVar = cw1Var.n0;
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
        p87 T6;
        u87 u87Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        cw1 cw1Var = this.G3;
        if (motionEvent != null) {
            cw1Var.R4 = true;
        }
        if (cw1Var.k8() && cw1Var.x9 == null) {
            if (motionEvent == null) {
                if (cw1Var.A9) {
                    I1(false);
                }
                cw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) cw1Var).inPreviewMode;
                    if (!z2 && !cw1Var.A7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cw1Var.z9 = z3;
                    if (!z3) {
                        cw1Var.A9 = false;
                    } else {
                        cw1Var.A9 = false;
                        cw1Var.B9 = motionEvent.getX();
                        cw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = cw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        cw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (cw1Var.z9 || cw1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = cw1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - cw1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - cw1Var.C9);
                        if (cw1Var.z9 && !cw1Var.A9 && getScrollState() == 0 && x <= (-pl.b1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && cw1Var.C6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            cw1Var.C0.R = false;
                            cw1Var.z9 = false;
                            cw1Var.A9 = true;
                            cw1Var.B9 = motionEvent.getX();
                            l6c l6cVar = cw1Var.n0;
                            ValueAnimator valueAnimator = l6cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                l6cVar.K = null;
                            }
                            pl.v1(cw1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (cw1Var.A9) {
                            cw1Var.n0.setProgress((-(motionEvent.getX() - cw1Var.B9)) / cw1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (cw1Var.A9) {
                            VelocityTracker velocityTracker3 = cw1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        cw1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !cw1Var.E9 && !cw1Var.y9 && cw1Var.x9 == null) {
            z = ((e) cw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof md2)) {
                    if (pressedChildView instanceof fm1) {
                        fm1 fm1Var = (fm1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (fm1Var.V()) {
                            dvc dvcVar = fm1Var.J0;
                            float f3 = (x2 - fm1Var.L0) - (fm1Var.k0 / 2.0f);
                            float paddingTop = (y - fm1Var.M0) - fm1Var.getPaddingTop();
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
                if (cw1Var.x9 != null) {
                    cw1Var.Ac(0.0f);
                }
                cw1Var.x9 = pressedChildView;
                u87 p7 = cw1Var.p7();
                boolean O4 = cw1Var.O4(p7);
                int i = cw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && cw1Var.s4 == cw1Var.getUserConfig().e())) && (((arrayList = cw1Var.p4) == null || !arrayList.contains(p7)) && ((cw1Var.Z6(p7) != 1 || (u87.B0(p7.k) != cw1Var.d7 && !p7.n5())) && ((cw1Var.h != null || p7.f1() >= 0) && (((chat2 = cw1Var.e) == null || !oe2.c0(chat2) || O4) && !cw1Var.A7() && (!u87.d3(p7.k) || !p7.O3())))))) {
                    this.o3 = motionEvent.getPointerId(0);
                    cw1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
                cw1Var.Ac(0.0f);
                cw1Var.x9 = null;
                return;
            }
        }
        if (cw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(pl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && cw1Var.y9 && !cw1Var.E9 && max <= (-pl.b1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                cw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                cw1Var.C0.R = false;
                cw1Var.y9 = false;
                cw1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (cw1Var.E9) {
                if (Math.abs(max) >= pl.M(50.0f)) {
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
                cw1Var.Ac(f4);
                u87 p72 = cw1Var.p7();
                if (p72 != null && (p72.h4() || u87.L4(p72.k))) {
                    cw1Var.vd(false, false);
                }
                View view = cw1Var.x9;
                if (view instanceof md2) {
                    K1((md2) view, f4);
                }
                invalidate();
            }
        } else if (cw1Var.x9 != null) {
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
                View view2 = cw1Var.x9;
                if (view2 instanceof md2) {
                    f2 = ((md2) view2).U1(false);
                } else if (view2 instanceof fm1) {
                    f2 = ((fm1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= pl.M(50.0f)) {
                    u87 p73 = cw1Var.p7();
                    boolean O42 = cw1Var.O4(p73);
                    ss1 ss1Var = cw1Var.d1;
                    if ((ss1Var != null && ss1Var.getVisibility() == 0 && ((!cw1Var.X0 || !O42) && !p73.X1)) || ((chat = cw1Var.e) != null && ((oe2.r0(chat) && !cw1Var.j8()) || ((oe2.T(cw1Var.e) && !oe2.w(5, cw1Var.e) && !cw1Var.e.megagroup) || !oe2.n(cw1Var.e))))) {
                        if (p73.d1() != 0 && (T6 = cw1Var.T6(p73.d1())) != null && (u87Var = T6.h) != null) {
                            p73 = u87Var;
                        }
                        cw1Var.F5 = p73;
                        Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        cw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        sl3 sl3Var = new sl3(j);
                        sl3Var.E2 = cw1Var;
                        cw1Var.presentFragment(sl3Var);
                    } else {
                        cw1Var.cc(cw1Var.p7());
                    }
                }
            }
            View view3 = cw1Var.x9;
            if (view3 instanceof md2) {
                f = ((md2) view3).getSlidingOffsetX();
            } else if (view3 instanceof fm1) {
                f = ((fm1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.r3 = f;
            if (f == 0.0f) {
                cw1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            cw1Var.y9 = false;
            cw1Var.E9 = false;
            cw1Var.C0.R = true;
        }
    }

    public final void K1(md2 md2Var, float f) {
        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != md2Var && (childAt instanceof md2)) {
                md2 md2Var2 = (md2) childAt;
                if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    md2Var2.setSlidingOffset(f);
                    md2Var2.invalidate();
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
        cw1 cw1Var = this.G3;
        cw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (cw1Var.ma != 0.0f) {
            int save = canvas.save();
            if (cw1Var.ta != 0.0f) {
                f = (cw1Var.A0.getMeasuredHeight() - cw1Var.ma) * cw1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-cw1Var.ma) - f;
            cw1Var.Ya = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.onDraw(android.graphics.Canvas):void");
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
        cw1 cw1Var = this.G3;
        ru1 ru1Var = cw1Var.w9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (!this.W1 && ((t69Var = cw1Var.wa) == null || !t69Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || cw1Var.A9) {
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
        xr1 xr1Var;
        lu1 lu1Var;
        View view;
        u87 messageObject;
        int i5;
        float f;
        cw1 cw1Var = this.G3;
        if (cw1Var.xb && cw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            cw1Var.ca = true;
            cw1Var.Qc();
        }
        if (cw1Var.xb && cw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && cw1Var.D0 != null) {
            cw1Var.xb = false;
            cw1Var.C0.G = false;
            u87 u87Var = (u87) cw1Var.G6[0].get(cw1Var.yb);
            if (u87Var != null) {
                i5 = cw1Var.M6.indexOf(u87Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                as1 as1Var = cw1Var.C0;
                int i6 = cw1Var.D0.K + i5;
                int M = pl.M(50.0f) + cw1Var.g7(u87Var);
                if (cw1Var.Bb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                as1Var.h1(i6, Math.max(M, pl.M(f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (cw1Var.yb != 0 && (xr1Var = cw1Var.A0) != null && (lu1Var = cw1Var.D0) != null && !lu1Var.O && !xr1Var.W1) {
            int childCount = xr1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = cw1Var.A0.getChildAt(i7);
                    if ((view instanceof md2) && (messageObject = ((md2) view).getMessageObject()) != null && messageObject.f1() == cw1Var.yb && u87.B0(messageObject.k) == cw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = cw1Var.zb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    cw1Var.Ya();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (cw1Var.A0.getPaddingTop() > 0 && !cw1Var.xb) {
                    cw1Var.zb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    cw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.g3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                cw1Var.G7(false);
            }
            this.g3 = i10;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            zr1 zr1Var = cw1Var.B0;
            if (zr1Var != null) {
                zr1Var.g();
            }
            cw1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        cw1Var.j6 = false;
        ru1 ru1Var = cw1Var.w9;
        if (ru1Var != null && ru1Var.w()) {
            cw1Var.w9.v();
        }
        cw1Var.O7();
        cw1Var.g8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        re2 re2Var;
        cw1 cw1Var = this.G3;
        dn0 dn0Var = cw1Var.ud;
        ru1 ru1Var = cw1Var.w9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            cw1Var.Ra = true;
        }
        if (cw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, cw1Var.ma / pl.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (re2Var = cw1Var.oa) != null && !re2Var.S) {
                if (re2Var.L != 1.0f) {
                    float f = cw1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, pl.M(8.0f) + f);
                    cw1Var.pa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final xr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xr1 xr1Var = this.b;
                            switch (b) {
                                case 0:
                                    cw1 cw1Var2 = xr1Var.G3;
                                    cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    cw1 cw1Var3 = xr1Var.G3;
                                    cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    cw1 cw1Var4 = xr1Var.G3;
                                    cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cw1Var4.A0.invalidate();
                                    return;
                                default:
                                    cw1 cw1Var5 = xr1Var.G3;
                                    cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    k63 k63Var = k63.f;
                    ofFloat.setInterpolator(k63Var);
                    ofFloat.start();
                    final re2 re2Var2 = cw1Var.oa;
                    cp1 cp1Var = new cp1(this, (byte) 6);
                    AnimatorSet animatorSet = re2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        re2Var2.K.cancel();
                    }
                    re2Var2.Z = cp1Var;
                    re2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(re2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            re2 re2Var3 = re2Var2;
                            re2Var3.getClass();
                            switch (b) {
                                case 0:
                                    re2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    re2Var3.U.invalidate();
                                    xr1 xr1Var = re2Var3.b0;
                                    if (xr1Var != null) {
                                        xr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    re2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xr1 xr1Var2 = re2Var3.b0;
                                    if (xr1Var2 != null) {
                                        xr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(re2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            re2 re2Var3 = re2Var2;
                            re2Var3.getClass();
                            switch (b) {
                                case 0:
                                    re2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    re2Var3.U.invalidate();
                                    xr1 xr1Var = re2Var3.b0;
                                    if (xr1Var != null) {
                                        xr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    re2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xr1 xr1Var2 = re2Var3.b0;
                                    if (xr1Var2 != null) {
                                        xr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    re2Var2.K.addListener(new a91(re2Var2, (byte) 24));
                    re2Var2.K.playTogether(ofFloat2, ofFloat3);
                    re2Var2.K.setDuration(120L);
                    re2Var2.K.setInterpolator(k63Var);
                    re2Var2.K.start();
                } else {
                    cw1Var.G4();
                }
            } else {
                re2 re2Var3 = cw1Var.oa;
                if (re2Var3 != null && re2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    re2 re2Var4 = cw1Var.oa;
                    if (currentTimeMillis - re2Var4.V < 500 && re2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        cw1Var.pa = animatorSet2;
                        if (cw1Var.oa != null) {
                            dn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(cw1Var.ma, pl.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xr1 xr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        cw1 cw1Var2 = xr1Var.G3;
                                        cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        cw1 cw1Var3 = xr1Var.G3;
                                        cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        cw1 cw1Var4 = xr1Var.G3;
                                        cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        cw1 cw1Var5 = xr1Var.G3;
                                        cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(k63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(pl.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xr1 xr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        cw1 cw1Var2 = xr1Var.G3;
                                        cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        cw1 cw1Var3 = xr1Var.G3;
                                        cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        cw1 cw1Var4 = xr1Var.G3;
                                        cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        cw1 cw1Var5 = xr1Var.G3;
                                        cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(qc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(cw1Var.ma, 0.0f);
                cw1Var.pa = ofFloat6;
                if (cw1Var.oa != null) {
                    dn0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final xr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        xr1 xr1Var = this.b;
                        switch (b) {
                            case 0:
                                cw1 cw1Var2 = xr1Var.G3;
                                cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var2.A0.invalidate();
                                return;
                            case 1:
                                cw1 cw1Var3 = xr1Var.G3;
                                cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var3.A0.invalidate();
                                return;
                            case 2:
                                cw1 cw1Var4 = xr1Var.G3;
                                cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var4.A0.invalidate();
                                return;
                            default:
                                cw1 cw1Var5 = xr1Var.G3;
                                cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(qc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
                J1(motionEvent);
                if (cw1Var.E9 || cw1Var.A9 || onTouchEvent) {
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
        p87 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            u87 messageObject = md2Var.getMessageObject();
            if (!messageObject.J3() && !messageObject.V2() && (currentMessagesGroup = md2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof md2)) {
                        md2 md2Var2 = (md2) childAt;
                        if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            md2Var2.setPressed(z);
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
            if ((view instanceof md2) && (g4 = ((md2) view).g4()) != null && (o7dVar = g4.g0) != null && g4.h0 && o7dVar.w && !o7dVar.E) {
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
        lw1 lw1Var = this.G3.Jc;
        if (lw1Var.b != 0) {
            int childCount = lw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                lw1Var.a.getChildAt(i).forceLayout();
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
            cw1 cw1Var = this.G3;
            cw1Var.N7();
            cw1Var.P7();
        }
    }
}
