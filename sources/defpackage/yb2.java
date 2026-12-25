package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class yb2 extends yg0 {
    public final xb2 K;
    public final e L;
    public final boolean M;
    public final z6c N;
    public final cc2 O;

    public yb2(cc2 cc2Var, Context context, e eVar, boolean z, z6c z6cVar) {
        super(context);
        this.O = cc2Var;
        this.L = eVar;
        this.M = z;
        this.N = z6cVar;
        this.K = new xb2(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        cc2 cc2Var = this.O;
        if (cc2Var.b && this.e == null) {
            xb2 xb2Var = this.K;
            xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            xb2Var.a = true;
            xb2Var.v = true;
            xb2Var.J = this.N;
            Integer num = cc2Var.c;
            if (num != null) {
                xb2Var.z = num.intValue();
            }
            wx1 wx1Var = cc2Var.K;
            if (wx1Var != null) {
                j = wx1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof gjc) {
                    j = -((gjc) eVar).a;
                } else {
                    j = 0;
                }
            }
            lpb.h(j, canvas, this.a, xb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(uo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0(2131747382, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O.b && this.K.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
