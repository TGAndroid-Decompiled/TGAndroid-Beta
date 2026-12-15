package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class x20 extends gg9 {
    public final byte g3 = 1;
    public boolean h3;
    public final Object i3;

    public x20(p30 p30Var, Activity activity) {
        super(activity, null);
        this.i3 = p30Var;
    }

    public final void G1(android.graphics.Canvas r34, android.graphics.RectF r35, long r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x20.G1(android.graphics.Canvas, android.graphics.RectF, long):void");
    }

    @Override
    public final boolean K0(float f) {
        switch (this.g3) {
            case 0:
                p30 p30Var = (p30) this.i3;
                if (f < p30Var.t1.getY() - p30Var.n1.getTop()) {
                    return true;
                }
                return false;
            default:
                return super.K0(f);
        }
    }

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        switch (this.g3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (!((ChatAttachAlertPhotoLayout) this.i3).D0()) {
                    super.P0(canvas, rectF, j);
                    return;
                }
                int itemDecorationCount = getItemDecorationCount();
                for (int i = 0; i < itemDecorationCount; i++) {
                    rg9 a0 = a0(i);
                    if (a0 instanceof kp5) {
                        ((kp5) a0).e(canvas, rectF);
                    }
                }
                G1(canvas, rectF, j);
                return;
            default:
                super.P0(canvas, rectF, j);
                return;
        }
    }

    @Override
    public final void a(xob xobVar, RectF rectF) {
        switch (this.g3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (((ChatAttachAlertPhotoLayout) this.i3).D0()) {
                    xobVar.b = true;
                    return;
                } else {
                    super.a(xobVar, rectF);
                    return;
                }
            default:
                super.a(xobVar, rectF);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 1:
                super.dispatchDraw(canvas);
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (((ChatAttachAlertPhotoLayout) this.i3).D0()) {
                    G1(canvas, null, getDrawingTime());
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 1:
                if (!this.h3) {
                    boolean z = ChatAttachAlertPhotoLayout.W1;
                    if (((ChatAttachAlertPhotoLayout) this.i3).D0() && (view.getLayoutParams() instanceof tg9)) {
                        return false;
                    }
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((ChatAttachAlertPhotoLayout) this.i3).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        boolean z2 = true;
        Object obj = this.i3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                p30 p30Var = (p30) obj;
                int i5 = p30Var.h2;
                if (i5 != -1 && !p30Var.i1.o0) {
                    this.h3 = true;
                    p30Var.o1.g1(i5, p30Var.i2 - p30Var.n1.getPaddingTop());
                    super.onLayout(false, i, i2, i3, i4);
                    this.h3 = false;
                    p30Var.h2 = -1;
                    return;
                } else if (p30Var.g2) {
                    p30Var.g2 = false;
                    this.h3 = true;
                    if (p30Var.H0(true)) {
                        super.onLayout(false, i, i2, i3, i4);
                    }
                    this.h3 = false;
                    return;
                } else {
                    return;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                ic5 ic5Var = chatAttachAlertPhotoLayout.a1;
                if (ic5Var != null) {
                    ic5Var.h = false;
                    if (ic5Var.e == 3) {
                        ic5Var.e = (byte) 0;
                        ic5Var.i();
                        ekd ekdVar = ic5Var.b;
                        int i6 = ic5Var.j;
                        if (i6 == ic5Var.f) {
                            z2 = false;
                        }
                        ekdVar.L2(i6, z2);
                    }
                }
                chatAttachAlertPhotoLayout.X0();
                PhotoViewer.r0().r();
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((ChatAttachAlertPhotoLayout) this.i3).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.g3) {
            case 0:
                if (!this.h3) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public x20(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, cyb cybVar) {
        super(context, cybVar);
        this.i3 = chatAttachAlertPhotoLayout;
    }
}
