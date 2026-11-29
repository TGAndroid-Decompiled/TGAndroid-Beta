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
public final class wr1 extends ru1 {
    public final bm4 A3;
    public final qsa B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final zv1 G3;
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
    public final bm4 w3;
    public final qsa x3;
    public final bm4 y3;
    public final qsa z3;

    public wr1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(zv1Var, context, xv1Var);
        this.G3 = zv1Var;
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
        bm4 bm4Var = new bm4(0.0f);
        this.w3 = bm4Var;
        qsa qsaVar = new qsa(bm4Var);
        qsaVar.h = 0.0f;
        qsaVar.g = 2000.0f;
        qsaVar.m = bq1.j(0.0f, 1500.0f, 1.0f);
        qsaVar.b(new zt3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(qsa qsaVar2, float f, float f2) {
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
        this.x3 = qsaVar;
        bm4 bm4Var2 = new bm4(0.0f);
        this.y3 = bm4Var2;
        qsa qsaVar2 = new qsa(bm4Var2);
        qsaVar2.h = 0.0f;
        qsaVar2.m = bq1.j(0.0f, 400.0f, 0.5f);
        qsaVar2.b(new zt3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(qsa qsaVar22, float f, float f2) {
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
        this.z3 = qsaVar2;
        bm4 bm4Var3 = new bm4(0.0f);
        this.A3 = bm4Var3;
        qsa qsaVar3 = new qsa(bm4Var3);
        qsaVar3.h = 0.0f;
        qsaVar3.m = bq1.j(0.0f, 200.0f, 1.0f);
        qsaVar3.b(new zt3(this) {
            public final wr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(qsa qsaVar22, float f, float f2) {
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
        this.B3 = qsaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hm.L(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hm.L(2.0f));
    }

    public final void B1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.B1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void C1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr1.C1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void D1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        zv1 zv1Var = this.G3;
        if (z && (velocityTracker = zv1Var.C9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = zv1Var.C9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = zv1Var.C9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zv1Var.C9 = null;
        }
        zv1Var.z9 = false;
        zv1Var.C0.R = true;
        o3c o3cVar = zv1Var.n0;
        if (o3cVar != null) {
            o3cVar.settle(f);
        }
    }

    public final void E1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        n67 T6;
        s67 s67Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        zv1 zv1Var = this.G3;
        if (motionEvent != null) {
            zv1Var.R4 = true;
        }
        if (zv1Var.l8() && zv1Var.w9 == null) {
            if (motionEvent == null) {
                if (zv1Var.z9) {
                    D1(false);
                }
                zv1Var.y9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zv1Var).inPreviewMode;
                    if (!z2 && !zv1Var.B7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zv1Var.y9 = z3;
                    if (!z3) {
                        zv1Var.z9 = false;
                    } else {
                        zv1Var.z9 = false;
                        zv1Var.A9 = motionEvent.getX();
                        zv1Var.B9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zv1Var.C9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zv1Var.C9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (zv1Var.y9 || zv1Var.z9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = zv1Var.C9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - zv1Var.A9;
                        float abs = Math.abs(motionEvent.getY() - zv1Var.B9);
                        if (zv1Var.y9 && !zv1Var.z9 && getScrollState() == 0 && x <= (-hm.Z0(true, 0.4f)) && Math.abs(x) / 3.0f > abs && zv1Var.C6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            zv1Var.C0.R = false;
                            zv1Var.y9 = false;
                            zv1Var.z9 = true;
                            zv1Var.A9 = motionEvent.getX();
                            o3c o3cVar = zv1Var.n0;
                            ValueAnimator valueAnimator = o3cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                o3cVar.K = null;
                            }
                            hm.t1(zv1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (zv1Var.z9) {
                            zv1Var.n0.setProgress((-(motionEvent.getX() - zv1Var.A9)) / zv1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (zv1Var.z9) {
                            VelocityTracker velocityTracker3 = zv1Var.C9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            D1(z4);
                        }
                        zv1Var.y9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zv1Var.D9 && !zv1Var.x9 && zv1Var.w9 == null) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof bd2)) {
                    if (pressedChildView instanceof dm1) {
                        dm1 dm1Var = (dm1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (dm1Var.U()) {
                            dsc dscVar = dm1Var.J0;
                            float f3 = (x2 - dm1Var.L0) - (dm1Var.k0 / 2.0f);
                            float paddingTop = (y - dm1Var.M0) - dm1Var.getPaddingTop();
                            csc cscVar = dscVar.m;
                            if (cscVar != null && cscVar.n && dscVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (zv1Var.w9 != null) {
                    zv1Var.Cc(0.0f);
                }
                zv1Var.w9 = pressedChildView;
                s67 q7 = zv1Var.q7();
                boolean O4 = zv1Var.O4(q7);
                int i = zv1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && zv1Var.s4 == zv1Var.getUserConfig().e())) && (((arrayList = zv1Var.p4) == null || !arrayList.contains(q7)) && ((zv1Var.Z6(q7) != 1 || (s67.B0(q7.k) != zv1Var.d7 && !q7.l5())) && ((zv1Var.h != null || q7.e1() >= 0) && (((chat2 = zv1Var.e) == null || !de2.c0(chat2) || O4) && !zv1Var.B7() && (!s67.c3(q7.k) || !q7.N3())))))) {
                    this.o3 = motionEvent.getPointerId(0);
                    zv1Var.x9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
                zv1Var.Cc(0.0f);
                zv1Var.w9 = null;
                return;
            }
        }
        if (zv1Var.w9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(hm.L(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && zv1Var.x9 && !zv1Var.D9 && max <= (-hm.Z0(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zv1Var.w9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zv1Var.C0.R = false;
                zv1Var.x9 = false;
                zv1Var.D9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (zv1Var.D9) {
                if (Math.abs(max) >= hm.L(50.0f)) {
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
                zv1Var.Cc(f4);
                s67 q72 = zv1Var.q7();
                if (q72 != null && (q72.g4() || s67.K4(q72.k))) {
                    zv1Var.wd(false, false);
                }
                View view = zv1Var.w9;
                if (view instanceof bd2) {
                    F1((bd2) view, f4);
                }
                invalidate();
            }
        } else if (zv1Var.w9 != null) {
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
                View view2 = zv1Var.w9;
                if (view2 instanceof bd2) {
                    f2 = ((bd2) view2).U1(false);
                } else if (view2 instanceof dm1) {
                    f2 = ((dm1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= hm.L(50.0f)) {
                    s67 q73 = zv1Var.q7();
                    boolean O42 = zv1Var.O4(q73);
                    rs1 rs1Var = zv1Var.d1;
                    if ((rs1Var != null && rs1Var.getVisibility() == 0 && ((!zv1Var.X0 || !O42) && !q73.X1)) || ((chat = zv1Var.e) != null && ((de2.r0(chat) && !zv1Var.k8()) || ((de2.T(zv1Var.e) && !de2.w(5, zv1Var.e) && !zv1Var.e.megagroup) || !de2.n(zv1Var.e))))) {
                        if (q73.c1() != 0 && (T6 = zv1Var.T6(q73.c1())) != null && (s67Var = T6.h) != null) {
                            q73 = s67Var;
                        }
                        zv1Var.F5 = q73;
                        Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        zv1Var.Xa(j, q73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        bl3 bl3Var = new bl3(j);
                        bl3Var.E2 = zv1Var;
                        zv1Var.presentFragment(bl3Var);
                    } else {
                        zv1Var.ec(zv1Var.q7());
                    }
                }
            }
            View view3 = zv1Var.w9;
            if (view3 instanceof bd2) {
                f = ((bd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof dm1) {
                f = ((dm1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.r3 = f;
            if (f == 0.0f) {
                zv1Var.w9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            zv1Var.x9 = false;
            zv1Var.D9 = false;
            zv1Var.C0.R = true;
        }
    }

    public final void F1(bd2 bd2Var, float f) {
        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != bd2Var && (childAt instanceof bd2)) {
                bd2 bd2Var2 = (bd2) childAt;
                if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    bd2Var2.setSlidingOffset(f);
                    bd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean H0(View view) {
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
        zv1 zv1Var = this.G3;
        zv1Var.K8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (zv1Var.la != 0.0f) {
            int save = canvas.save();
            if (zv1Var.sa != 0.0f) {
                f = (zv1Var.A0.getMeasuredHeight() - zv1Var.la) * zv1Var.sa;
            } else {
                f = 0.0f;
            }
            float f2 = (-zv1Var.la) - f;
            zv1Var.Xa = f2;
            canvas.translate(0.0f, f2);
            B1(canvas, null);
            super.dispatchDraw(canvas);
            C1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            B1(canvas, null);
            super.dispatchDraw(canvas);
            C1(canvas, null);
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
    public final void m1(View view, float f, float f2, boolean z) {
        n67 currentMessagesGroup;
        super.m1(view, f, f2, z);
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            s67 messageObject = bd2Var.getMessageObject();
            if (!messageObject.I3() && !messageObject.U2() && (currentMessagesGroup = bd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof bd2)) {
                        bd2 bd2Var2 = (bd2) childAt;
                        if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            bd2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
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
        y39 y39Var;
        a aVar;
        zv1 zv1Var = this.G3;
        ou1 ou1Var = zv1Var.v9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (!this.W1 && ((y39Var = zv1Var.va) == null || !y39Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.z() && !zv1Var.c8()) {
                E1(motionEvent);
                if (onInterceptTouchEvent || zv1Var.z9) {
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
        iu1 iu1Var;
        View view;
        s67 messageObject;
        int i5;
        zv1 zv1Var = this.G3;
        if (zv1Var.wb && zv1Var.vb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zv1Var.D0 != null) {
            zv1Var.wb = false;
            zv1Var.C0.G = false;
            s67 s67Var = (s67) zv1Var.G6[0].get(zv1Var.xb);
            if (s67Var != null) {
                i5 = zv1Var.M6.indexOf(s67Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                zv1Var.C0.h1(zv1Var.D0.K + i5, Math.max(hm.L(50.0f) + zv1Var.h7(s67Var), hm.L(102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zv1Var.xb != 0 && (wr1Var = zv1Var.A0) != null && (iu1Var = zv1Var.D0) != null && !iu1Var.O && !wr1Var.W1) {
            int childCount = wr1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 < childCount) {
                    view = zv1Var.A0.getChildAt(i6);
                    if ((view instanceof bd2) && (messageObject = ((bd2) view).getMessageObject()) != null && messageObject.e1() == zv1Var.xb && s67.B0(messageObject.k) == zv1Var.l6) {
                        break;
                    }
                    i6++;
                } else {
                    view = null;
                    break;
                }
            }
            int i7 = zv1Var.yb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    zv1Var.xb = 0;
                    zv1Var.yb = Integer.MIN_VALUE;
                }
            } else if (i7 == Integer.MIN_VALUE) {
                if (zv1Var.A0.getPaddingTop() > 0 && !zv1Var.wb) {
                    zv1Var.yb = view.getTop();
                }
            } else {
                int top = view.getTop() - i7;
                if (top != 0) {
                    zv1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i8 = this.g3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                zv1Var.H7(false);
            }
            this.g3 = i9;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            yr1 yr1Var = zv1Var.B0;
            if (yr1Var != null) {
                yr1Var.g();
            }
            zv1Var.p9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        zv1Var.j6 = false;
        ou1 ou1Var = zv1Var.v9;
        if (ou1Var != null && ou1Var.w()) {
            zv1Var.v9.v();
        }
        zv1Var.P7();
        zv1Var.h8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ge2 ge2Var;
        zv1 zv1Var = this.G3;
        fn0 fn0Var = zv1Var.td;
        ou1 ou1Var = zv1Var.v9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zv1Var.Qa = true;
        }
        if (zv1Var.la != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zv1Var.la / hm.L(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (ge2Var = zv1Var.na) != null && !ge2Var.S) {
                if (ge2Var.L != 1.0f) {
                    float f = zv1Var.la;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, hm.L(8.0f) + f);
                    zv1Var.oa = ofFloat;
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
                                    zv1 zv1Var2 = wr1Var.G3;
                                    zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    zv1 zv1Var3 = wr1Var.G3;
                                    zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    zv1 zv1Var4 = wr1Var.G3;
                                    zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var4.A0.invalidate();
                                    return;
                                default:
                                    zv1 zv1Var5 = wr1Var.G3;
                                    zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    r53 r53Var = r53.f;
                    ofFloat.setInterpolator(r53Var);
                    ofFloat.start();
                    final ge2 ge2Var2 = zv1Var.na;
                    zo1 zo1Var = new zo1(this, (byte) 6);
                    AnimatorSet animatorSet = ge2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        ge2Var2.K.cancel();
                    }
                    ge2Var2.Z = zo1Var;
                    ge2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ge2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ge2 ge2Var3 = ge2Var2;
                            ge2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ge2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ge2Var3.U.invalidate();
                                    wr1 wr1Var = ge2Var3.b0;
                                    if (wr1Var != null) {
                                        wr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ge2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wr1 wr1Var2 = ge2Var3.b0;
                                    if (wr1Var2 != null) {
                                        wr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ge2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ge2 ge2Var3 = ge2Var2;
                            ge2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ge2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ge2Var3.U.invalidate();
                                    wr1 wr1Var = ge2Var3.b0;
                                    if (wr1Var != null) {
                                        wr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ge2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wr1 wr1Var2 = ge2Var3.b0;
                                    if (wr1Var2 != null) {
                                        wr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ge2Var2.K.addListener(new c91(ge2Var2, (byte) 24));
                    ge2Var2.K.playTogether(ofFloat2, ofFloat3);
                    ge2Var2.K.setDuration(120L);
                    ge2Var2.K.setInterpolator(r53Var);
                    ge2Var2.K.start();
                } else {
                    zv1Var.G4();
                }
            } else {
                ge2 ge2Var3 = zv1Var.na;
                if (ge2Var3 != null && ge2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ge2 ge2Var4 = zv1Var.na;
                    if (currentTimeMillis - ge2Var4.V < 500 && ge2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        zv1Var.oa = animatorSet2;
                        if (zv1Var.na != null) {
                            fn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(zv1Var.la, hm.L(111.0f));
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
                                        zv1 zv1Var2 = wr1Var.G3;
                                        zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        zv1 zv1Var3 = wr1Var.G3;
                                        zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        zv1 zv1Var4 = wr1Var.G3;
                                        zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.A0.invalidate();
                                        return;
                                    default:
                                        zv1 zv1Var5 = wr1Var.G3;
                                        zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(r53.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(hm.L(111.0f), 0.0f);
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
                                        zv1 zv1Var2 = wr1Var.G3;
                                        zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        zv1 zv1Var3 = wr1Var.G3;
                                        zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        zv1 zv1Var4 = wr1Var.G3;
                                        zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.A0.invalidate();
                                        return;
                                    default:
                                        zv1 zv1Var5 = wr1Var.G3;
                                        zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(fc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(zv1Var.la, 0.0f);
                zv1Var.oa = ofFloat6;
                if (zv1Var.na != null) {
                    fn0Var.a(false, true);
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
                                zv1 zv1Var2 = wr1Var.G3;
                                zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.A0.invalidate();
                                return;
                            case 1:
                                zv1 zv1Var3 = wr1Var.G3;
                                zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.A0.invalidate();
                                return;
                            case 2:
                                zv1 zv1Var4 = wr1Var.G3;
                                zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.A0.invalidate();
                                return;
                            default:
                                zv1 zv1Var5 = wr1Var.G3;
                                zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(fc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.z() && !zv1Var.c8()) {
                E1(motionEvent);
                if (zv1Var.D9 || zv1Var.z9 || onTouchEvent) {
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
        if (this.G3.h9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        fp9 f4;
        d4d d4dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.w9;
        if (view != null) {
            if ((view instanceof bd2) && (f4 = ((bd2) view).f4()) != null && (d4dVar = f4.e0) != null && f4.f0 && d4dVar.w && !d4dVar.E) {
                if (d4dVar.x) {
                    if (!d4dVar.y && (d4dVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            E1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        iw1 iw1Var = this.G3.Ic;
        if (iw1Var.b != 0) {
            int childCount = iw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                iw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(fa9 fa9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(fa9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zv1 zv1Var = this.G3;
            zv1Var.O7();
            zv1Var.Q7();
        }
    }
}
