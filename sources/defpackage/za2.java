package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class za2 extends xf0 {
    public final ya2 K;
    public final e L;
    public final boolean M;
    public final f6c N;
    public final db2 O;

    public za2(db2 db2Var, Context context, e eVar, boolean z, f6c f6cVar) {
        super(context);
        this.O = db2Var;
        this.L = eVar;
        this.M = z;
        this.N = f6cVar;
        this.K = new ya2(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        db2 db2Var = this.O;
        if (db2Var.b && this.e == null) {
            ya2 ya2Var = this.K;
            ya2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ya2Var.a = true;
            ya2Var.v = true;
            ya2Var.J = this.N;
            Integer num = db2Var.c;
            if (num != null) {
                ya2Var.z = num.intValue();
            }
            zw1 zw1Var = db2Var.K;
            if (zw1Var != null) {
                j = zw1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof lic) {
                    j = -((lic) eVar).a;
                } else {
                    j = 0;
                }
            }
            mob.h(j, canvas, this.a, ya2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(on6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131747423, null)));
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
