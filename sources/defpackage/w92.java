package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class w92 extends lf0 {
    public final v92 H;
    public final e I;
    public final boolean J;
    public final ewb K;
    public final aa2 L;

    public w92(aa2 aa2Var, Context context, e eVar, boolean z, ewb ewbVar) {
        super(context);
        this.L = aa2Var;
        this.I = eVar;
        this.J = z;
        this.K = ewbVar;
        this.H = new v92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        aa2 aa2Var = this.L;
        if (aa2Var.b && this.e == null) {
            v92 v92Var = this.H;
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            v92Var.a = true;
            v92Var.v = true;
            v92Var.J = this.K;
            Integer num = aa2Var.c;
            if (num != null) {
                v92Var.z = num.intValue();
            }
            hw1 hw1Var = aa2Var.H;
            if (hw1Var != null) {
                j = hw1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof z7c) {
                    j = -((z7c) eVar).a;
                } else {
                    j = 0;
                }
            }
            cfb.h(j, canvas, this.a, v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(jh6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0(2131747475, null)));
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
