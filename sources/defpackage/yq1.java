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
public final class yq1 extends ut1 {
    public final yl4 A3;
    public final pta B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final cv1 G3;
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
    public final yl4 w3;
    public final pta x3;
    public final yl4 y3;
    public final pta z3;

    public yq1(cv1 cv1Var, Context context, av1 av1Var) {
        super(cv1Var, context, av1Var);
        this.G3 = cv1Var;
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
        yl4 yl4Var = new yl4(0.0f);
        this.w3 = yl4Var;
        pta ptaVar = new pta(yl4Var);
        ptaVar.h = 0.0f;
        ptaVar.g = 2000.0f;
        ptaVar.m = dp1.j(0.0f, 1500.0f, 1.0f);
        ptaVar.b(new et3(this) {
            public final yq1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(pta ptaVar2, float f, float f2) {
                byte b = r2;
                yq1 yq1Var = this.b;
                switch (b) {
                    case 0:
                        yq1Var.invalidate();
                        return;
                    case 1:
                        yq1Var.invalidate();
                        return;
                    default:
                        yq1Var.invalidate();
                        return;
                }
            }
        });
        this.x3 = ptaVar;
        yl4 yl4Var2 = new yl4(0.0f);
        this.y3 = yl4Var2;
        pta ptaVar2 = new pta(yl4Var2);
        ptaVar2.h = 0.0f;
        ptaVar2.m = dp1.j(0.0f, 400.0f, 0.5f);
        ptaVar2.b(new et3(this) {
            public final yq1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(pta ptaVar22, float f, float f2) {
                byte b = r2;
                yq1 yq1Var = this.b;
                switch (b) {
                    case 0:
                        yq1Var.invalidate();
                        return;
                    case 1:
                        yq1Var.invalidate();
                        return;
                    default:
                        yq1Var.invalidate();
                        return;
                }
            }
        });
        this.z3 = ptaVar2;
        yl4 yl4Var3 = new yl4(0.0f);
        this.A3 = yl4Var3;
        pta ptaVar3 = new pta(yl4Var3);
        ptaVar3.h = 0.0f;
        ptaVar3.m = dp1.j(0.0f, 200.0f, 1.0f);
        ptaVar3.b(new et3(this) {
            public final yq1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(pta ptaVar22, float f, float f2) {
                byte b = r2;
                yq1 yq1Var = this.b;
                switch (b) {
                    case 0:
                        yq1Var.invalidate();
                        return;
                    case 1:
                        yq1Var.invalidate();
                        return;
                    default:
                        yq1Var.invalidate();
                        return;
                }
            }
        });
        this.B3 = ptaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hl.M(2.0f));
    }

    public final void C1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq1.C1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void D1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq1.D1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void E1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        cv1 cv1Var = this.G3;
        if (z && (velocityTracker = cv1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = cv1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = cv1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            cv1Var.D9 = null;
        }
        cv1Var.A9 = false;
        cv1Var.C0.R = true;
        l4c l4cVar = cv1Var.n0;
        if (l4cVar != null) {
            l4cVar.settle(f);
        }
    }

    public final void F1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        v67 S6;
        a77 a77Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        cv1 cv1Var = this.G3;
        if (motionEvent != null) {
            cv1Var.R4 = true;
        }
        if (cv1Var.j8() && cv1Var.x9 == null) {
            if (motionEvent == null) {
                if (cv1Var.A9) {
                    E1(false);
                }
                cv1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) cv1Var).inPreviewMode;
                    if (!z2 && !cv1Var.z7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cv1Var.z9 = z3;
                    if (!z3) {
                        cv1Var.A9 = false;
                    } else {
                        cv1Var.A9 = false;
                        cv1Var.B9 = motionEvent.getX();
                        cv1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = cv1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        cv1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (cv1Var.z9 || cv1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = cv1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - cv1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - cv1Var.C9);
                        if (cv1Var.z9 && !cv1Var.A9 && getScrollState() == 0 && x <= (-hl.a1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && cv1Var.B6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            cv1Var.C0.R = false;
                            cv1Var.z9 = false;
                            cv1Var.A9 = true;
                            cv1Var.B9 = motionEvent.getX();
                            l4c l4cVar = cv1Var.n0;
                            ValueAnimator valueAnimator = l4cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                l4cVar.K = null;
                            }
                            hl.u1(cv1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (cv1Var.A9) {
                            cv1Var.n0.setProgress((-(motionEvent.getX() - cv1Var.B9)) / cv1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (cv1Var.A9) {
                            VelocityTracker velocityTracker3 = cv1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            E1(z4);
                        }
                        cv1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !cv1Var.E9 && !cv1Var.y9 && cv1Var.x9 == null) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof fc2)) {
                    if (pressedChildView instanceof fl1) {
                        fl1 fl1Var = (fl1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (fl1Var.U()) {
                            dtc dtcVar = fl1Var.J0;
                            float f3 = (x2 - fl1Var.L0) - (fl1Var.k0 / 2.0f);
                            float paddingTop = (y - fl1Var.M0) - fl1Var.getPaddingTop();
                            ctc ctcVar = dtcVar.m;
                            if (ctcVar != null && ctcVar.n && dtcVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (cv1Var.x9 != null) {
                    cv1Var.Ac(0.0f);
                }
                cv1Var.x9 = pressedChildView;
                a77 o7 = cv1Var.o7();
                boolean N4 = cv1Var.N4(o7);
                int i = cv1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && cv1Var.s4 == cv1Var.getUserConfig().e())) && (((arrayList = cv1Var.p4) == null || !arrayList.contains(o7)) && ((cv1Var.Y6(o7) != 1 || (a77.B0(o7.k) != cv1Var.d7 && !o7.l5())) && ((cv1Var.h != null || o7.e1() >= 0) && (((chat2 = cv1Var.e) == null || !gd2.c0(chat2) || N4) && !cv1Var.z7() && (!a77.c3(o7.k) || !o7.N3())))))) {
                    this.o3 = motionEvent.getPointerId(0);
                    cv1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
                cv1Var.Ac(0.0f);
                cv1Var.x9 = null;
                return;
            }
        }
        if (cv1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(hl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && cv1Var.y9 && !cv1Var.E9 && max <= (-hl.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                cv1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                cv1Var.C0.R = false;
                cv1Var.y9 = false;
                cv1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (cv1Var.E9) {
                if (Math.abs(max) >= hl.M(50.0f)) {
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
                cv1Var.Ac(f4);
                a77 o72 = cv1Var.o7();
                if (o72 != null && (o72.g4() || a77.K4(o72.k))) {
                    cv1Var.ud(false, false);
                }
                View view = cv1Var.x9;
                if (view instanceof fc2) {
                    G1((fc2) view, f4);
                }
                invalidate();
            }
        } else if (cv1Var.x9 != null) {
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
                View view2 = cv1Var.x9;
                if (view2 instanceof fc2) {
                    f2 = ((fc2) view2).U1(false);
                } else if (view2 instanceof fl1) {
                    f2 = ((fl1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= hl.M(50.0f)) {
                    a77 o73 = cv1Var.o7();
                    boolean N42 = cv1Var.N4(o73);
                    tr1 tr1Var = cv1Var.d1;
                    if ((tr1Var != null && tr1Var.getVisibility() == 0 && ((!cv1Var.X0 || !N42) && !o73.X1)) || ((chat = cv1Var.e) != null && ((gd2.r0(chat) && !cv1Var.i8()) || ((gd2.T(cv1Var.e) && !gd2.w(5, cv1Var.e) && !cv1Var.e.megagroup) || !gd2.n(cv1Var.e))))) {
                        if (o73.c1() != 0 && (S6 = cv1Var.S6(o73.c1())) != null && (a77Var = S6.h) != null) {
                            o73 = a77Var;
                        }
                        cv1Var.F5 = o73;
                        Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        cv1Var.Va(j, o73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        gk3 gk3Var = new gk3(j);
                        gk3Var.E2 = cv1Var;
                        cv1Var.presentFragment(gk3Var);
                    } else {
                        cv1Var.cc(cv1Var.o7());
                    }
                }
            }
            View view3 = cv1Var.x9;
            if (view3 instanceof fc2) {
                f = ((fc2) view3).getSlidingOffsetX();
            } else if (view3 instanceof fl1) {
                f = ((fl1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.r3 = f;
            if (f == 0.0f) {
                cv1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            cv1Var.y9 = false;
            cv1Var.E9 = false;
            cv1Var.C0.R = true;
        }
    }

    public final void G1(fc2 fc2Var, float f) {
        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != fc2Var && (childAt instanceof fc2)) {
                fc2 fc2Var2 = (fc2) childAt;
                if (fc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    fc2Var2.setSlidingOffset(f);
                    fc2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean I0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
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
        cv1 cv1Var = this.G3;
        cv1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (cv1Var.ma != 0.0f) {
            int save = canvas.save();
            if (cv1Var.ta != 0.0f) {
                f = (cv1Var.A0.getMeasuredHeight() - cv1Var.ma) * cv1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-cv1Var.ma) - f;
            cv1Var.Ya = f2;
            canvas.translate(0.0f, f2);
            C1(canvas, null);
            super.dispatchDraw(canvas);
            D1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            C1(canvas, null);
            super.dispatchDraw(canvas);
            D1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void n1(View view, float f, float f2, boolean z) {
        v67 currentMessagesGroup;
        super.n1(view, f, f2, z);
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            a77 messageObject = fc2Var.getMessageObject();
            if (!messageObject.I3() && !messageObject.U2() && (currentMessagesGroup = fc2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof fc2)) {
                        fc2 fc2Var2 = (fc2) childAt;
                        if (fc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            fc2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq1.onDraw(android.graphics.Canvas):void");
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
        x49 x49Var;
        a aVar;
        cv1 cv1Var = this.G3;
        rt1 rt1Var = cv1Var.w9;
        rt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hl.r(rt1Var.f0);
            rt1Var.z = false;
        }
        if (!this.W1 && ((x49Var = cv1Var.wa) == null || !x49Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.y() && !cv1Var.a8()) {
                F1(motionEvent);
                if (onInterceptTouchEvent || cv1Var.A9) {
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
        yq1 yq1Var;
        lt1 lt1Var;
        View view;
        a77 messageObject;
        int i5;
        float f;
        cv1 cv1Var = this.G3;
        if (cv1Var.xb && cv1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            cv1Var.ca = true;
            cv1Var.Qc();
        }
        if (cv1Var.xb && cv1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && cv1Var.D0 != null) {
            cv1Var.xb = false;
            cv1Var.C0.G = false;
            a77 a77Var = (a77) cv1Var.G6[0].get(cv1Var.yb);
            if (a77Var != null) {
                i5 = cv1Var.M6.indexOf(a77Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                br1 br1Var = cv1Var.C0;
                int i6 = cv1Var.D0.K + i5;
                int M = hl.M(50.0f) + cv1Var.f7(a77Var);
                if (cv1Var.Bb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                br1Var.h1(i6, Math.max(M, hl.M(f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (cv1Var.yb != 0 && (yq1Var = cv1Var.A0) != null && (lt1Var = cv1Var.D0) != null && !lt1Var.O && !yq1Var.W1) {
            int childCount = yq1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = cv1Var.A0.getChildAt(i7);
                    if ((view instanceof fc2) && (messageObject = ((fc2) view).getMessageObject()) != null && messageObject.e1() == cv1Var.yb && a77.B0(messageObject.k) == cv1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = cv1Var.zb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    cv1Var.Xa();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (cv1Var.A0.getPaddingTop() > 0 && !cv1Var.xb) {
                    cv1Var.zb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    cv1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.g3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                cv1Var.F7(false);
            }
            this.g3 = i10;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            ar1 ar1Var = cv1Var.B0;
            if (ar1Var != null) {
                ar1Var.g();
            }
            cv1Var.q9.e();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        cv1Var.j6 = false;
        rt1 rt1Var = cv1Var.w9;
        if (rt1Var != null && rt1Var.w()) {
            cv1Var.w9.v();
        }
        cv1Var.N7();
        cv1Var.f8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        jd2 jd2Var;
        cv1 cv1Var = this.G3;
        fm0 fm0Var = cv1Var.ud;
        rt1 rt1Var = cv1Var.w9;
        rt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hl.r(rt1Var.f0);
            rt1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            cv1Var.Ra = true;
        }
        if (cv1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, cv1Var.ma / hl.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (jd2Var = cv1Var.oa) != null && !jd2Var.S) {
                if (jd2Var.L != 1.0f) {
                    float f = cv1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, hl.M(8.0f) + f);
                    cv1Var.pa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yq1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yq1 yq1Var = this.b;
                            switch (b) {
                                case 0:
                                    cv1 cv1Var2 = yq1Var.G3;
                                    cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cv1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    cv1 cv1Var3 = yq1Var.G3;
                                    cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cv1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    cv1 cv1Var4 = yq1Var.G3;
                                    cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cv1Var4.A0.invalidate();
                                    return;
                                default:
                                    cv1 cv1Var5 = yq1Var.G3;
                                    cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cv1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    v43 v43Var = v43.f;
                    ofFloat.setInterpolator(v43Var);
                    ofFloat.start();
                    final jd2 jd2Var2 = cv1Var.oa;
                    io1 io1Var = new io1(this, (byte) 4);
                    AnimatorSet animatorSet = jd2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        jd2Var2.K.cancel();
                    }
                    jd2Var2.Z = io1Var;
                    jd2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jd2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jd2 jd2Var3 = jd2Var2;
                            jd2Var3.getClass();
                            switch (b) {
                                case 0:
                                    jd2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jd2Var3.U.invalidate();
                                    yq1 yq1Var = jd2Var3.b0;
                                    if (yq1Var != null) {
                                        yq1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    jd2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yq1 yq1Var2 = jd2Var3.b0;
                                    if (yq1Var2 != null) {
                                        yq1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jd2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jd2 jd2Var3 = jd2Var2;
                            jd2Var3.getClass();
                            switch (b) {
                                case 0:
                                    jd2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jd2Var3.U.invalidate();
                                    yq1 yq1Var = jd2Var3.b0;
                                    if (yq1Var != null) {
                                        yq1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    jd2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yq1 yq1Var2 = jd2Var3.b0;
                                    if (yq1Var2 != null) {
                                        yq1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    jd2Var2.K.addListener(new lb1(jd2Var2, (byte) 22));
                    jd2Var2.K.playTogether(ofFloat2, ofFloat3);
                    jd2Var2.K.setDuration(120L);
                    jd2Var2.K.setInterpolator(v43Var);
                    jd2Var2.K.start();
                } else {
                    cv1Var.F4();
                }
            } else {
                jd2 jd2Var3 = cv1Var.oa;
                if (jd2Var3 != null && jd2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jd2 jd2Var4 = cv1Var.oa;
                    if (currentTimeMillis - jd2Var4.V < 500 && jd2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        cv1Var.pa = animatorSet2;
                        if (cv1Var.oa != null) {
                            fm0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(cv1Var.ma, hl.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yq1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yq1 yq1Var = this.b;
                                switch (b) {
                                    case 0:
                                        cv1 cv1Var2 = yq1Var.G3;
                                        cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        cv1 cv1Var3 = yq1Var.G3;
                                        cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        cv1 cv1Var4 = yq1Var.G3;
                                        cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var4.A0.invalidate();
                                        return;
                                    default:
                                        cv1 cv1Var5 = yq1Var.G3;
                                        cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(v43.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(hl.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yq1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yq1 yq1Var = this.b;
                                switch (b) {
                                    case 0:
                                        cv1 cv1Var2 = yq1Var.G3;
                                        cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        cv1 cv1Var3 = yq1Var.G3;
                                        cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        cv1 cv1Var4 = yq1Var.G3;
                                        cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var4.A0.invalidate();
                                        return;
                                    default:
                                        cv1 cv1Var5 = yq1Var.G3;
                                        cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(jb2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(cv1Var.ma, 0.0f);
                cv1Var.pa = ofFloat6;
                if (cv1Var.oa != null) {
                    fm0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final yq1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        yq1 yq1Var = this.b;
                        switch (b) {
                            case 0:
                                cv1 cv1Var2 = yq1Var.G3;
                                cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var2.A0.invalidate();
                                return;
                            case 1:
                                cv1 cv1Var3 = yq1Var.G3;
                                cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var3.A0.invalidate();
                                return;
                            case 2:
                                cv1 cv1Var4 = yq1Var.G3;
                                cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var4.A0.invalidate();
                                return;
                            default:
                                cv1 cv1Var5 = yq1Var.G3;
                                cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(jb2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.y() && !cv1Var.a8()) {
                F1(motionEvent);
                if (cv1Var.E9 || cv1Var.A9 || onTouchEvent) {
                    return true;
                }
            } else {
                return onTouchEvent;
            }
        }
        return false;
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
        dq9 f4;
        k5d k5dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof fc2) && (f4 = ((fc2) view).f4()) != null && (k5dVar = f4.g0) != null && f4.h0 && k5dVar.w && !k5dVar.E) {
                if (k5dVar.x) {
                    if (!k5dVar.y && (k5dVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            F1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        lv1 lv1Var = this.G3.Jc;
        if (lv1Var.b != 0) {
            int childCount = lv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                lv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(cb9 cb9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(cb9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            cv1 cv1Var = this.G3;
            cv1Var.M7();
            cv1Var.O7();
        }
    }
}
