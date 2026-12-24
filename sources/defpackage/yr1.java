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
public final class yr1 extends ru1 {
    public final to4 A3;
    public final l1b B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final zv1 G3;
    public final wja g3;
    public int h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public int n3;
    public int o3;
    public int p3;
    public long q3;
    public float r3;
    public float s3;
    public boolean t3;
    public final float u3;
    public final Paint v3;
    public final to4 w3;
    public final l1b x3;
    public final to4 y3;
    public final l1b z3;

    public yr1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(zv1Var, context, xv1Var);
        this.G3 = zv1Var;
        this.g3 = new wja(zv1Var.Ia);
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
        this.u3 = 2000.0f;
        Paint paint = new Paint(1);
        this.v3 = paint;
        to4 to4Var = new to4(0.0f);
        this.w3 = to4Var;
        l1b l1bVar = new l1b(to4Var);
        l1bVar.h = 0.0f;
        l1bVar.g = 2000.0f;
        l1bVar.m = xr1.n(0.0f, 1500.0f, 1.0f);
        l1bVar.b(new sv3(this) {
            public final yr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(l1b l1bVar2, float f, float f2) {
                byte b = r2;
                yr1 yr1Var = this.b;
                switch (b) {
                    case 0:
                        yr1Var.invalidate();
                        return;
                    case 1:
                        yr1Var.invalidate();
                        return;
                    default:
                        yr1Var.invalidate();
                        return;
                }
            }
        });
        this.x3 = l1bVar;
        to4 to4Var2 = new to4(0.0f);
        this.y3 = to4Var2;
        l1b l1bVar2 = new l1b(to4Var2);
        l1bVar2.h = 0.0f;
        l1bVar2.m = xr1.n(0.0f, 400.0f, 0.5f);
        l1bVar2.b(new sv3(this) {
            public final yr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(l1b l1bVar22, float f, float f2) {
                byte b = r2;
                yr1 yr1Var = this.b;
                switch (b) {
                    case 0:
                        yr1Var.invalidate();
                        return;
                    case 1:
                        yr1Var.invalidate();
                        return;
                    default:
                        yr1Var.invalidate();
                        return;
                }
            }
        });
        this.z3 = l1bVar2;
        to4 to4Var3 = new to4(0.0f);
        this.A3 = to4Var3;
        l1b l1bVar3 = new l1b(to4Var3);
        l1bVar3.h = 0.0f;
        l1bVar3.m = xr1.n(0.0f, 200.0f, 1.0f);
        l1bVar3.b(new sv3(this) {
            public final yr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(l1b l1bVar22, float f, float f2) {
                byte b = r2;
                yr1 yr1Var = this.b;
                switch (b) {
                    case 0:
                        yr1Var.invalidate();
                        return;
                    case 1:
                        yr1Var.invalidate();
                        return;
                    default:
                        yr1Var.invalidate();
                        return;
                }
            }
        });
        this.B3 = l1bVar3;
        this.D3 = new Path();
        this.F3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    public final void H1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        zv1 zv1Var = this.G3;
        if (z && (velocityTracker = zv1Var.F9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = zv1Var.F9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = zv1Var.F9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zv1Var.F9 = null;
        }
        zv1Var.C9 = false;
        zv1Var.D0.R = true;
        ldc ldcVar = zv1Var.o0;
        if (ldcVar != null) {
            ldcVar.settle(f);
        }
    }

    public final void K1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        ac7 S6;
        fc7 fc7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        zv1 zv1Var = this.G3;
        if (motionEvent != null) {
            zv1Var.S4 = true;
        }
        if (zv1Var.j8() && zv1Var.z9 == null) {
            if (motionEvent == null) {
                if (zv1Var.C9) {
                    J1(false);
                }
                zv1Var.B9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zv1Var).inPreviewMode;
                    if (!z2 && !zv1Var.y7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zv1Var.B9 = z3;
                    if (!z3) {
                        zv1Var.C9 = false;
                    } else {
                        zv1Var.C9 = false;
                        zv1Var.D9 = motionEvent.getX();
                        zv1Var.E9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zv1Var.F9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zv1Var.F9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (zv1Var.B9 || zv1Var.C9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = zv1Var.F9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - zv1Var.D9;
                        float abs = Math.abs(motionEvent.getY() - zv1Var.E9);
                        if (zv1Var.B9 && !zv1Var.C9 && getScrollState() == 0 && x <= (-bm.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && zv1Var.B6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            zv1Var.D0.R = false;
                            zv1Var.B9 = false;
                            zv1Var.C9 = true;
                            zv1Var.D9 = motionEvent.getX();
                            ldc ldcVar = zv1Var.o0;
                            ValueAnimator valueAnimator = ldcVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ldcVar.K = null;
                            }
                            bm.x1(zv1Var.n1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (zv1Var.C9) {
                            zv1Var.o0.setProgress((-(motionEvent.getX() - zv1Var.D9)) / zv1Var.o0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (zv1Var.C9) {
                            VelocityTracker velocityTracker3 = zv1Var.F9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            J1(z4);
                        }
                        zv1Var.B9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zv1Var.G9 && !zv1Var.A9 && zv1Var.z9 == null) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof yd2)) {
                    if (pressedChildView instanceof li2) {
                        li2 li2Var = (li2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (li2Var.l0()) {
                            x2d x2dVar = li2Var.E0;
                            float f3 = (x2 - li2Var.z0) - (li2Var.J / 2.0f);
                            float paddingTop = (y - li2Var.A0) - li2Var.getPaddingTop();
                            w2d w2dVar = x2dVar.m;
                            if (w2dVar != null && w2dVar.n && x2dVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (zv1Var.z9 != null) {
                    zv1Var.Dc(0.0f);
                }
                zv1Var.z9 = pressedChildView;
                fc7 a = hae.a(pressedChildView);
                boolean N4 = zv1Var.N4(a);
                int i = zv1Var.h4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && zv1Var.t4 == zv1Var.getUserConfig().e())) && (((arrayList = zv1Var.q4) == null || !arrayList.contains(a)) && ((zv1Var.Y6(a) != 1 || (fc7.E0(a.k) != zv1Var.e7 && !a.y5())) && ((zv1Var.h != null || a.i1() >= 0) && (((chat2 = zv1Var.e) == null || !bf2.c0(chat2) || N4) && !zv1Var.y7() && (!fc7.m3(a.k) || !a.X3())))))) {
                    this.p3 = motionEvent.getPointerId(0);
                    zv1Var.A9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
                zv1Var.Dc(0.0f);
                zv1Var.z9 = null;
                return;
            }
        }
        if (zv1Var.z9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && zv1Var.A9 && !zv1Var.G9 && max <= (-bm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zv1Var.z9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zv1Var.D0.R = false;
                zv1Var.A9 = false;
                zv1Var.G9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (zv1Var.G9) {
                if (Math.abs(max) >= bm.M(50.0f)) {
                    if (!this.t3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.t3 = true;
                    }
                } else {
                    this.t3 = false;
                }
                float f4 = max;
                zv1Var.Dc(f4);
                fc7 a2 = hae.a(zv1Var.z9);
                if (a2 != null && (a2.q4() || fc7.V4(a2.k))) {
                    zv1Var.Ad(false, false);
                }
                View view = zv1Var.z9;
                if (view instanceof yd2) {
                    L1((yd2) view, f4);
                }
                invalidate();
            }
        } else if (zv1Var.z9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.p3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = zv1Var.z9;
                if (view2 instanceof yd2) {
                    f2 = ((yd2) view2).W1(false);
                } else if (view2 instanceof li2) {
                    f2 = ((li2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= bm.M(50.0f)) {
                    fc7 a3 = hae.a(zv1Var.z9);
                    boolean N42 = zv1Var.N4(a3);
                    ts1 ts1Var = zv1Var.e1;
                    if ((ts1Var != null && ts1Var.getVisibility() == 0 && ((!zv1Var.Y0 || !N42) && !a3.Y1)) || ((chat = zv1Var.e) != null && ((bf2.r0(chat) && !zv1Var.i8()) || ((bf2.T(zv1Var.e) && !bf2.w(5, zv1Var.e) && !zv1Var.e.megagroup) || !bf2.n(zv1Var.e))))) {
                        if (a3.g1() != 0 && (S6 = zv1Var.S6(a3.g1())) != null && (fc7Var = S6.h) != null) {
                            a3 = fc7Var;
                        }
                        zv1Var.G5 = a3;
                        Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        zv1Var.Va(j, a3);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        om3 om3Var = new om3(j);
                        om3Var.E2 = zv1Var;
                        zv1Var.presentFragment(om3Var);
                    } else {
                        zv1Var.fc(hae.a(zv1Var.z9));
                    }
                }
            }
            View view3 = zv1Var.z9;
            if (view3 instanceof yd2) {
                f = ((yd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof li2) {
                f = ((li2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.s3 = f;
            if (f == 0.0f) {
                zv1Var.z9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            zv1Var.A9 = false;
            zv1Var.G9 = false;
            zv1Var.D0.R = true;
        }
    }

    public final void L1(yd2 yd2Var, float f) {
        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yd2Var && (childAt instanceof yd2)) {
                yd2 yd2Var2 = (yd2) childAt;
                if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yd2Var2.setSlidingOffset(f);
                    yd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean M0(View view) {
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
        zv1Var.N8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (zv1Var.ra != 0.0f) {
            int save = canvas.save();
            if (zv1Var.ya != 0.0f) {
                f = (zv1Var.B0.getMeasuredHeight() - zv1Var.ra) * zv1Var.ya;
            } else {
                f = 0.0f;
            }
            float f2 = (-zv1Var.ra) - f;
            zv1Var.db = f2;
            canvas.translate(0.0f, f2);
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr1.onDraw(android.graphics.Canvas):void");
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
        jc9 jc9Var;
        a aVar;
        zv1 zv1Var = this.G3;
        ou1 ou1Var = zv1Var.y9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (!this.W1 && ((jc9Var = zv1Var.Ba) == null || !jc9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
                K1(motionEvent);
                if (onInterceptTouchEvent || zv1Var.C9) {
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
        yr1 yr1Var;
        iu1 iu1Var;
        View view;
        fc7 messageObject;
        int i5;
        float f;
        zv1 zv1Var = this.G3;
        if (zv1Var.Hb && zv1Var.Gb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            zv1Var.ha = true;
            zv1Var.Uc();
        }
        if (zv1Var.Hb && zv1Var.Gb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zv1Var.E0 != null) {
            zv1Var.Hb = false;
            zv1Var.D0.G = false;
            fc7 fc7Var = (fc7) zv1Var.H6[0].get(zv1Var.Ib);
            if (fc7Var != null) {
                i5 = zv1Var.N6.indexOf(fc7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = zv1Var.E0.K + i5;
                if (zv1Var.Lb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = bm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) zv1Var.T9)) - M;
                int U6 = zv1Var.U6(fc7Var, false);
                bs1 bs1Var = zv1Var.D0;
                if (U6 <= measuredHeight) {
                    bs1Var.h1(i6, 0, true);
                } else {
                    bs1Var.h1(i6, Math.max(bm.M(50.0f) + zv1Var.f7(fc7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zv1Var.Ib != 0 && (yr1Var = zv1Var.B0) != null && (iu1Var = zv1Var.E0) != null && !iu1Var.O && !yr1Var.W1) {
            int childCount = yr1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = zv1Var.B0.getChildAt(i7);
                    if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null && messageObject.i1() == zv1Var.Ib && fc7.E0(messageObject.k) == zv1Var.m6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = zv1Var.Jb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    zv1Var.Xa();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (zv1Var.B0.getPaddingTop() > 0 && !zv1Var.Hb) {
                    zv1Var.Jb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    zv1Var.B0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.h3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                zv1Var.E7(false);
            }
            this.h3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.F3 != measuredHeight2) {
            this.E3 = true;
            as1 as1Var = zv1Var.C0;
            if (as1Var != null) {
                as1Var.g();
            }
            zv1Var.s9.a();
            this.E3 = false;
            this.F3 = measuredHeight2;
        }
        zv1Var.k6 = false;
        ou1 ou1Var = zv1Var.y9;
        if (ou1Var != null && ou1Var.w()) {
            zv1Var.y9.v();
        }
        zv1Var.M7();
        zv1Var.f8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        hf2 hf2Var;
        zv1 zv1Var = this.G3;
        mn0 mn0Var = zv1Var.Fd;
        ou1 ou1Var = zv1Var.y9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zv1Var.Wa = true;
        }
        if (zv1Var.ra != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zv1Var.ra / bm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (hf2Var = zv1Var.ta) != null && !hf2Var.S) {
                if (hf2Var.L != 1.0f) {
                    float f = zv1Var.ra;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                    zv1Var.ua = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final yr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            yr1 yr1Var = this.b;
                            switch (b) {
                                case 0:
                                    zv1 zv1Var2 = yr1Var.G3;
                                    zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var2.B0.invalidate();
                                    return;
                                case 1:
                                    zv1 zv1Var3 = yr1Var.G3;
                                    zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var3.B0.invalidate();
                                    return;
                                case 2:
                                    zv1 zv1Var4 = yr1Var.G3;
                                    zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var4.B0.invalidate();
                                    return;
                                default:
                                    zv1 zv1Var5 = yr1Var.G3;
                                    zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zv1Var5.B0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    a73 a73Var = a73.f;
                    ofFloat.setInterpolator(a73Var);
                    ofFloat.start();
                    final hf2 hf2Var2 = zv1Var.ta;
                    ep1 ep1Var = new ep1(this, (byte) 6);
                    AnimatorSet animatorSet = hf2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        hf2Var2.K.cancel();
                    }
                    hf2Var2.Z = ep1Var;
                    hf2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hf2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hf2 hf2Var3 = hf2Var2;
                            hf2Var3.getClass();
                            switch (b) {
                                case 0:
                                    hf2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hf2Var3.U.invalidate();
                                    yr1 yr1Var = hf2Var3.b0;
                                    if (yr1Var != null) {
                                        yr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    hf2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yr1 yr1Var2 = hf2Var3.b0;
                                    if (yr1Var2 != null) {
                                        yr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hf2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hf2 hf2Var3 = hf2Var2;
                            hf2Var3.getClass();
                            switch (b) {
                                case 0:
                                    hf2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hf2Var3.U.invalidate();
                                    yr1 yr1Var = hf2Var3.b0;
                                    if (yr1Var != null) {
                                        yr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    hf2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yr1 yr1Var2 = hf2Var3.b0;
                                    if (yr1Var2 != null) {
                                        yr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    hf2Var2.K.addListener(new l91(hf2Var2, (byte) 24));
                    hf2Var2.K.playTogether(ofFloat2, ofFloat3);
                    hf2Var2.K.setDuration(120L);
                    hf2Var2.K.setInterpolator(a73Var);
                    hf2Var2.K.start();
                } else {
                    zv1Var.F4();
                }
            } else {
                hf2 hf2Var3 = zv1Var.ta;
                if (hf2Var3 != null && hf2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hf2 hf2Var4 = zv1Var.ta;
                    if (currentTimeMillis - hf2Var4.V < 500 && hf2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        zv1Var.ua = animatorSet2;
                        if (zv1Var.ta != null) {
                            mn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(zv1Var.ra, bm.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yr1 yr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        zv1 zv1Var2 = yr1Var.G3;
                                        zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.B0.invalidate();
                                        return;
                                    case 1:
                                        zv1 zv1Var3 = yr1Var.G3;
                                        zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.B0.invalidate();
                                        return;
                                    case 2:
                                        zv1 zv1Var4 = yr1Var.G3;
                                        zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.B0.invalidate();
                                        return;
                                    default:
                                        zv1 zv1Var5 = yr1Var.G3;
                                        zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.B0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(a73.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final yr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                yr1 yr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        zv1 zv1Var2 = yr1Var.G3;
                                        zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.B0.invalidate();
                                        return;
                                    case 1:
                                        zv1 zv1Var3 = yr1Var.G3;
                                        zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.B0.invalidate();
                                        return;
                                    case 2:
                                        zv1 zv1Var4 = yr1Var.G3;
                                        zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.B0.invalidate();
                                        return;
                                    default:
                                        zv1 zv1Var5 = yr1Var.G3;
                                        zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.B0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(bd2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(zv1Var.ra, 0.0f);
                zv1Var.ua = ofFloat6;
                if (zv1Var.ta != null) {
                    mn0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final yr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        yr1 yr1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1 zv1Var2 = yr1Var.G3;
                                zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.B0.invalidate();
                                return;
                            case 1:
                                zv1 zv1Var3 = yr1Var.G3;
                                zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.B0.invalidate();
                                return;
                            case 2:
                                zv1 zv1Var4 = yr1Var.G3;
                                zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.B0.invalidate();
                                return;
                            default:
                                zv1 zv1Var5 = yr1Var.G3;
                                zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.B0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(bd2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
                K1(motionEvent);
                if (zv1Var.G9 || zv1Var.C9 || onTouchEvent) {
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
        if (this.G3.k9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        hx9 u4;
        kfd kfdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.z9;
        if (view != null) {
            if ((view instanceof yd2) && (u4 = ((yd2) view).u4()) != null && (kfdVar = u4.g0) != null && u4.h0 && kfdVar.w && !kfdVar.E) {
                if (kfdVar.x) {
                    if (!kfdVar.y && (kfdVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            K1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        jw1 jw1Var = this.G3.Uc;
        if (jw1Var.b != 0) {
            int childCount = jw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                jw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        ac7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            fc7 messageObject = yd2Var.getMessageObject();
            if (!messageObject.S3() && !messageObject.e3() && (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof yd2)) {
                        yd2 yd2Var2 = (yd2) childAt;
                        if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            yd2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(li9 li9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(li9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zv1 zv1Var = this.G3;
            zv1Var.L7();
            zv1Var.N7();
        }
    }
}
