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
public final class xs1 extends rv1 {
    public final ns4 A3;
    public final j7b B3;
    public final ns4 C3;
    public final j7b D3;
    public final ns4 E3;
    public final j7b F3;
    public boolean G3;
    private Path H3;
    public boolean I3;
    public int J3;
    public final zw1 K3;
    public final xpa k3;
    public int l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final ArrayList q3;
    public int r3;
    public int s3;
    public int t3;
    public long u3;
    public float v3;
    public float w3;
    public boolean x3;
    public final float y3;
    public final Paint z3;

    public xs1(zw1 zw1Var, Context context, xw1 xw1Var) {
        super(zw1Var, context, xw1Var);
        this.K3 = zw1Var;
        this.k3 = new xpa(zw1Var.Ka);
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList();
        this.q3 = new ArrayList(10);
        this.y3 = 2000.0f;
        Paint paint = new Paint(1);
        this.z3 = paint;
        ns4 ns4Var = new ns4(0.0f);
        this.A3 = ns4Var;
        j7b j7bVar = new j7b(ns4Var);
        j7bVar.h = 0.0f;
        j7bVar.g = 2000.0f;
        j7bVar.m = fr1.k(0.0f, 1500.0f, 1.0f);
        j7bVar.b(new ey3(this) {
            public final xs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(j7b j7bVar2, float f, float f2) {
                byte b = r2;
                xs1 xs1Var = this.b;
                switch (b) {
                    case 0:
                        xs1Var.invalidate();
                        return;
                    case 1:
                        xs1Var.invalidate();
                        return;
                    default:
                        xs1Var.invalidate();
                        return;
                }
            }
        });
        this.B3 = j7bVar;
        ns4 ns4Var2 = new ns4(0.0f);
        this.C3 = ns4Var2;
        j7b j7bVar2 = new j7b(ns4Var2);
        j7bVar2.h = 0.0f;
        j7bVar2.m = fr1.k(0.0f, 400.0f, 0.5f);
        j7bVar2.b(new ey3(this) {
            public final xs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(j7b j7bVar22, float f, float f2) {
                byte b = r2;
                xs1 xs1Var = this.b;
                switch (b) {
                    case 0:
                        xs1Var.invalidate();
                        return;
                    case 1:
                        xs1Var.invalidate();
                        return;
                    default:
                        xs1Var.invalidate();
                        return;
                }
            }
        });
        this.D3 = j7bVar2;
        ns4 ns4Var3 = new ns4(0.0f);
        this.E3 = ns4Var3;
        j7b j7bVar3 = new j7b(ns4Var3);
        j7bVar3.h = 0.0f;
        j7bVar3.m = fr1.k(0.0f, 200.0f, 1.0f);
        j7bVar3.b(new ey3(this) {
            public final xs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(j7b j7bVar22, float f, float f2) {
                byte b = r2;
                xs1 xs1Var = this.b;
                switch (b) {
                    case 0:
                        xs1Var.invalidate();
                        return;
                    case 1:
                        xs1Var.invalidate();
                        return;
                    default:
                        xs1Var.invalidate();
                        return;
                }
            }
        });
        this.F3 = j7bVar3;
        this.H3 = new Path();
        this.J3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        zw1 zw1Var = this.K3;
        if (z && (velocityTracker = zw1Var.H9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = zw1Var.H9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = zw1Var.H9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zw1Var.H9 = null;
        }
        zw1Var.E9 = false;
        zw1Var.F0.R = true;
        fjc fjcVar = zw1Var.q0;
        if (fjcVar != null) {
            fjcVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        pg7 Z6;
        ug7 ug7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        zw1 zw1Var = this.K3;
        if (motionEvent != null) {
            zw1Var.U4 = true;
        }
        if (zw1Var.o8() && zw1Var.B9 == null) {
            if (motionEvent == null) {
                if (zw1Var.E9) {
                    I1(false);
                }
                zw1Var.D9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zw1Var).inPreviewMode;
                    if (!z2 && !zw1Var.E7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zw1Var.D9 = z3;
                    if (!z3) {
                        zw1Var.E9 = false;
                    } else {
                        zw1Var.E9 = false;
                        zw1Var.F9 = motionEvent.getX();
                        zw1Var.G9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zw1Var.H9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zw1Var.H9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (zw1Var.D9 || zw1Var.E9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = zw1Var.H9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - zw1Var.F9;
                        float abs = Math.abs(motionEvent.getY() - zw1Var.G9);
                        if (zw1Var.D9 && !zw1Var.E9 && getScrollState() == 0 && x <= (-cm.c1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && zw1Var.I6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            zw1Var.F0.R = false;
                            zw1Var.D9 = false;
                            zw1Var.E9 = true;
                            zw1Var.F9 = motionEvent.getX();
                            fjc fjcVar = zw1Var.q0;
                            ValueAnimator valueAnimator = fjcVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                fjcVar.N = null;
                            }
                            cm.w1(zw1Var.p1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (zw1Var.E9) {
                            zw1Var.q0.setProgress((-(motionEvent.getX() - zw1Var.F9)) / zw1Var.q0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (zw1Var.E9) {
                            VelocityTracker velocityTracker3 = zw1Var.H9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        zw1Var.D9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zw1Var.I9 && !zw1Var.C9 && zw1Var.B9 == null) {
            z = ((e) zw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof bf2)) {
                    if (pressedChildView instanceof oj2) {
                        oj2 oj2Var = (oj2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (oj2Var.l0()) {
                            aad aadVar = oj2Var.H0;
                            float f3 = (x2 - oj2Var.C0) - (oj2Var.M / 2.0f);
                            float paddingTop = (y - oj2Var.D0) - oj2Var.getPaddingTop();
                            z9d z9dVar = aadVar.m;
                            if (z9dVar != null && z9dVar.n && aadVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (zw1Var.B9 != null) {
                    zw1Var.Hc(0.0f);
                }
                zw1Var.B9 = pressedChildView;
                ug7 a = bie.a(pressedChildView);
                boolean U4 = zw1Var.U4(a);
                int i = zw1Var.j4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && zw1Var.v4 == zw1Var.getUserConfig().e())) && (((arrayList = zw1Var.s4) == null || !arrayList.contains(a)) && ((zw1Var.f7(a) != 1 || (ug7.B0(a.k) != zw1Var.g7 && !a.t5())) && ((zw1Var.h != null || a.f1() >= 0) && (((chat2 = zw1Var.e) == null || !dg2.c0(chat2) || U4) && !zw1Var.E7() && (!ug7.h3(a.k) || !a.S3())))))) {
                    this.t3 = motionEvent.getPointerId(0);
                    zw1Var.C9 = true;
                    this.r3 = (int) motionEvent.getX();
                    this.s3 = (int) motionEvent.getY();
                    return;
                }
                zw1Var.Hc(0.0f);
                zw1Var.B9 = null;
                return;
            }
        }
        if (zw1Var.B9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.t3) {
            int max = Math.max(cm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.r3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.s3);
            if (getScrollState() == 0 && zw1Var.C9 && !zw1Var.I9 && max <= (-cm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zw1Var.B9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zw1Var.F0.R = false;
                zw1Var.C9 = false;
                zw1Var.I9 = true;
                this.r3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (zw1Var.I9) {
                if (Math.abs(max) >= cm.M(50.0f)) {
                    if (!this.x3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.x3 = true;
                    }
                } else {
                    this.x3 = false;
                }
                float f4 = max;
                zw1Var.Hc(f4);
                ug7 a2 = bie.a(zw1Var.B9);
                if (a2 != null && (a2.l4() || ug7.Q4(a2.k))) {
                    zw1Var.Dd(false, false);
                }
                View view = zw1Var.B9;
                if (view instanceof bf2) {
                    K1((bf2) view, f4);
                }
                invalidate();
            }
        } else if (zw1Var.B9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.t3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = zw1Var.B9;
                if (view2 instanceof bf2) {
                    f2 = ((bf2) view2).U1(false);
                } else if (view2 instanceof oj2) {
                    f2 = ((oj2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= cm.M(50.0f)) {
                    ug7 a3 = bie.a(zw1Var.B9);
                    boolean U42 = zw1Var.U4(a3);
                    st1 st1Var = zw1Var.g1;
                    if ((st1Var != null && st1Var.getVisibility() == 0 && ((!zw1Var.a1 || !U42) && !a3.X1)) || ((chat = zw1Var.e) != null && ((dg2.r0(chat) && !zw1Var.n8()) || ((dg2.T(zw1Var.e) && !dg2.w(5, zw1Var.e) && !zw1Var.e.megagroup) || !dg2.n(zw1Var.e))))) {
                        if (a3.d1() != 0 && (Z6 = zw1Var.Z6(a3.d1())) != null && (ug7Var = Z6.h) != null) {
                            a3 = ug7Var;
                        }
                        zw1Var.I5 = a3;
                        Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        zw1Var.ab(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        bp3 bp3Var = new bp3(k);
                        bp3Var.H2 = zw1Var;
                        zw1Var.presentFragment(bp3Var);
                    } else {
                        zw1Var.jc(bie.a(zw1Var.B9));
                    }
                }
            }
            View view3 = zw1Var.B9;
            if (view3 instanceof bf2) {
                f = ((bf2) view3).getSlidingOffsetX();
            } else if (view3 instanceof oj2) {
                f = ((oj2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.w3 = f;
            if (f == 0.0f) {
                zw1Var.B9 = null;
            }
            this.u3 = System.currentTimeMillis();
            this.v3 = 0.0f;
            invalidate();
            zw1Var.C9 = false;
            zw1Var.I9 = false;
            zw1Var.F0.R = true;
        }
    }

    public final void K1(bf2 bf2Var, float f) {
        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != bf2Var && (childAt instanceof bf2)) {
                bf2 bf2Var2 = (bf2) childAt;
                if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    bf2Var2.setSlidingOffset(f);
                    bf2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean L0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.K3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zw1 zw1Var = this.K3;
        zw1Var.O8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (zw1Var.ta != 0.0f) {
            int save = canvas.save();
            if (zw1Var.Aa != 0.0f) {
                f = (zw1Var.D0.getMeasuredHeight() - zw1Var.ta) * zw1Var.Aa;
            } else {
                f = 0.0f;
            }
            float f2 = (-zw1Var.ta) - f;
            zw1Var.fb = f2;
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
    public final void draw(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.K3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jh9 jh9Var;
        a aVar;
        zw1 zw1Var = this.K3;
        ov1 ov1Var = zw1Var.A9;
        ov1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cm.r(ov1Var.f0);
            ov1Var.z = false;
        }
        if (!this.Z1 && ((jh9Var = zw1Var.Da) == null || !jh9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || zw1Var.E9) {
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
        xs1 xs1Var;
        iv1 iv1Var;
        View view;
        ug7 messageObject;
        int i5;
        float f;
        zw1 zw1Var = this.K3;
        if (zw1Var.Jb && zw1Var.Ib && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            zw1Var.ja = true;
            zw1Var.Xc();
        }
        if (zw1Var.Jb && zw1Var.Ib && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zw1Var.G0 != null) {
            zw1Var.Jb = false;
            zw1Var.F0.G = false;
            ug7 ug7Var = (ug7) zw1Var.J6[0].get(zw1Var.Kb);
            if (ug7Var != null) {
                i5 = zw1Var.P6.indexOf(ug7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = zw1Var.G0.N + i5;
                if (zw1Var.Nb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = cm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) zw1Var.V9)) - M;
                int b7 = zw1Var.b7(ug7Var, false);
                at1 at1Var = zw1Var.F0;
                if (b7 <= measuredHeight) {
                    at1Var.h1(i6, 0, true);
                } else {
                    at1Var.h1(i6, Math.max(cm.M(50.0f) + zw1Var.m7(ug7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zw1Var.Kb != 0 && (xs1Var = zw1Var.D0) != null && (iv1Var = zw1Var.G0) != null && !iv1Var.R && !xs1Var.Z1) {
            int childCount = xs1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = zw1Var.D0.getChildAt(i7);
                    if ((view instanceof bf2) && (messageObject = ((bf2) view).getMessageObject()) != null && messageObject.f1() == zw1Var.Kb && ug7.B0(messageObject.k) == zw1Var.o6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = zw1Var.Lb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    zw1Var.cb();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (zw1Var.D0.getPaddingTop() > 0 && !zw1Var.Jb) {
                    zw1Var.Lb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    zw1Var.D0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.l3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                zw1Var.K7(false);
            }
            this.l3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.J3 != measuredHeight2) {
            this.I3 = true;
            zs1 zs1Var = zw1Var.E0;
            if (zs1Var != null) {
                zs1Var.g();
            }
            zw1Var.u9.a();
            this.I3 = false;
            this.J3 = measuredHeight2;
        }
        zw1Var.m6 = false;
        ov1 ov1Var = zw1Var.A9;
        if (ov1Var != null && ov1Var.w()) {
            zw1Var.A9.v();
        }
        zw1Var.S7();
        zw1Var.k8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        jg2 jg2Var;
        zw1 zw1Var = this.K3;
        fo0 fo0Var = zw1Var.Gd;
        ov1 ov1Var = zw1Var.A9;
        ov1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cm.r(ov1Var.f0);
            ov1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zw1Var.Ya = true;
        }
        if (zw1Var.ta != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zw1Var.ta / cm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (jg2Var = zw1Var.va) != null && !jg2Var.V) {
                if (jg2Var.O != 1.0f) {
                    float f = zw1Var.ta;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, cm.M(8.0f) + f);
                    zw1Var.wa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final xs1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            xs1 xs1Var = this.b;
                            switch (b) {
                                case 0:
                                    zw1 zw1Var2 = xs1Var.K3;
                                    zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zw1Var2.D0.invalidate();
                                    return;
                                case 1:
                                    zw1 zw1Var3 = xs1Var.K3;
                                    zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zw1Var3.D0.invalidate();
                                    return;
                                case 2:
                                    zw1 zw1Var4 = xs1Var.K3;
                                    zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zw1Var4.D0.invalidate();
                                    return;
                                default:
                                    zw1 zw1Var5 = xs1Var.K3;
                                    zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zw1Var5.D0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    i83 i83Var = i83.f;
                    ofFloat.setInterpolator(i83Var);
                    ofFloat.start();
                    final jg2 jg2Var2 = zw1Var.va;
                    fq1 fq1Var = new fq1(this, (byte) 5);
                    AnimatorSet animatorSet = jg2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        jg2Var2.N.cancel();
                    }
                    jg2Var2.c0 = fq1Var;
                    jg2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jg2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jg2 jg2Var3 = jg2Var2;
                            jg2Var3.getClass();
                            switch (b) {
                                case 0:
                                    jg2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jg2Var3.X.invalidate();
                                    xs1 xs1Var = jg2Var3.e0;
                                    if (xs1Var != null) {
                                        xs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    jg2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xs1 xs1Var2 = jg2Var3.e0;
                                    if (xs1Var2 != null) {
                                        xs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jg2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jg2 jg2Var3 = jg2Var2;
                            jg2Var3.getClass();
                            switch (b) {
                                case 0:
                                    jg2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jg2Var3.X.invalidate();
                                    xs1 xs1Var = jg2Var3.e0;
                                    if (xs1Var != null) {
                                        xs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    jg2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xs1 xs1Var2 = jg2Var3.e0;
                                    if (xs1Var2 != null) {
                                        xs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    jg2Var2.N.addListener(new fa1(jg2Var2, (byte) 25));
                    jg2Var2.N.playTogether(ofFloat2, ofFloat3);
                    jg2Var2.N.setDuration(120L);
                    jg2Var2.N.setInterpolator(i83Var);
                    jg2Var2.N.start();
                } else {
                    zw1Var.M4();
                }
            } else {
                jg2 jg2Var3 = zw1Var.va;
                if (jg2Var3 != null && jg2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jg2 jg2Var4 = zw1Var.va;
                    if (currentTimeMillis - jg2Var4.Y < 500 && jg2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        zw1Var.wa = animatorSet2;
                        if (zw1Var.va != null) {
                            fo0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(zw1Var.ta, cm.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xs1 xs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        zw1 zw1Var2 = xs1Var.K3;
                                        zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var2.D0.invalidate();
                                        return;
                                    case 1:
                                        zw1 zw1Var3 = xs1Var.K3;
                                        zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var3.D0.invalidate();
                                        return;
                                    case 2:
                                        zw1 zw1Var4 = xs1Var.K3;
                                        zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var4.D0.invalidate();
                                        return;
                                    default:
                                        zw1 zw1Var5 = xs1Var.K3;
                                        zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var5.D0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(i83.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(cm.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final xs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                xs1 xs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        zw1 zw1Var2 = xs1Var.K3;
                                        zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var2.D0.invalidate();
                                        return;
                                    case 1:
                                        zw1 zw1Var3 = xs1Var.K3;
                                        zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var3.D0.invalidate();
                                        return;
                                    case 2:
                                        zw1 zw1Var4 = xs1Var.K3;
                                        zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var4.D0.invalidate();
                                        return;
                                    default:
                                        zw1 zw1Var5 = xs1Var.K3;
                                        zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var5.D0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(fe2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(zw1Var.ta, 0.0f);
                zw1Var.wa = ofFloat6;
                if (zw1Var.va != null) {
                    fo0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final xs1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        xs1 xs1Var = this.b;
                        switch (b) {
                            case 0:
                                zw1 zw1Var2 = xs1Var.K3;
                                zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var2.D0.invalidate();
                                return;
                            case 1:
                                zw1 zw1Var3 = xs1Var.K3;
                                zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var3.D0.invalidate();
                                return;
                            case 2:
                                zw1 zw1Var4 = xs1Var.K3;
                                zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var4.D0.invalidate();
                                return;
                            default:
                                zw1 zw1Var5 = xs1Var.K3;
                                zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var5.D0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(fe2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
                J1(motionEvent);
                if (zw1Var.I9 || zw1Var.E9 || onTouchEvent) {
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
        pg7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            ug7 messageObject = bf2Var.getMessageObject();
            if (!messageObject.N3() && !messageObject.Z2() && (currentMessagesGroup = bf2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof bf2)) {
                        bf2 bf2Var2 = (bf2) childAt;
                        if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            bf2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.K3.m9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        j2a n4;
        mmd mmdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.K3.B9;
        if (view != null) {
            if ((view instanceof bf2) && (n4 = ((bf2) view).n4()) != null && (mmdVar = n4.j0) != null && n4.k0 && mmdVar.w && !mmdVar.E) {
                if (mmdVar.x) {
                    if (!mmdVar.y && (mmdVar.L & 3) != 1) {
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
        if (this.I3) {
            return;
        }
        jx1 jx1Var = this.K3.Vc;
        if (jx1Var.b != 0) {
            int childCount = jx1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                jx1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(ln9 ln9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ln9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zw1 zw1Var = this.K3;
            zw1Var.R7();
            zw1Var.T7();
        }
    }
}
