package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class yk3 extends i02 {
    public final Object A0;
    public final byte z0 = 0;

    public yk3(rr9 rr9Var, Context context, cyb cybVar) {
        super(2131232720, cybVar, context, true);
        this.A0 = rr9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((wp9) this.A0).j0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean f() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((wp9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((rr9) obj).a0 && this.w <= 0) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    @Override
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = gyb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return gyb.u0(gyb.M5, ((wna) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override
    public final boolean j() {
        switch (this.z0) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            default:
                return super.j();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.z0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ki6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public yk3(wp9 wp9Var, Context context, int i, cyb cybVar) {
        super(i, cybVar, context, true);
        this.A0 = wp9Var;
    }

    public yk3(wna wnaVar, Context context, cyb cybVar) {
        super(2131232720, cybVar, context, false);
        this.A0 = wnaVar;
    }

    public yk3(om3 om3Var, Context context, cyb cybVar) {
        super(2131232720, cybVar, context, false);
        this.A0 = om3Var;
    }

    public yk3(PhotoViewer photoViewer, Context context, cyb cybVar) {
        super(2131232720, cybVar, context, false);
        this.A0 = photoViewer;
    }
}
