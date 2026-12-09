package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class y92 extends lf0 {
    public final x92 H;
    public final e I;
    public final boolean J;
    public final iwb K;
    public final ca2 L;

    public y92(ca2 ca2Var, Context context, e eVar, boolean z, iwb iwbVar) {
        super(context);
        this.L = ca2Var;
        this.I = eVar;
        this.J = z;
        this.K = iwbVar;
        this.H = new x92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        ca2 ca2Var = this.L;
        if (ca2Var.b && this.e == null) {
            x92 x92Var = this.H;
            x92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            x92Var.a = true;
            x92Var.v = true;
            x92Var.J = this.K;
            Integer num = ca2Var.c;
            if (num != null) {
                x92Var.z = num.intValue();
            }
            kw1 kw1Var = ca2Var.H;
            if (kw1Var != null) {
                j = kw1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof f8c) {
                    j = -((f8c) eVar).a;
                } else {
                    j = 0;
                }
            }
            hfb.h(j, canvas, this.a, x92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(kh6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131747483, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
