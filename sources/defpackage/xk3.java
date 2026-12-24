package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class xk3 extends b02 {
    public final Object A0;
    public final byte z0 = 3;

    public xk3(mt9 mt9Var, Context context, k0c k0cVar) {
        super(2131232724, k0cVar, context, true);
        this.A0 = mt9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((sr9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((sr9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((mt9) obj).a0 && this.w <= 0) {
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
                int i = p0c.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return p0c.u0(p0c.M5, ((tpa) obj).H0);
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
                accessibilityNodeInfo.setText(wi6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public xk3(sr9 sr9Var, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context, true);
        this.A0 = sr9Var;
    }

    public xk3(tpa tpaVar, Context context, k0c k0cVar) {
        super(2131232724, k0cVar, context, false);
        this.A0 = tpaVar;
    }

    public xk3(om3 om3Var, Context context, k0c k0cVar) {
        super(2131232724, k0cVar, context, false);
        this.A0 = om3Var;
    }

    public xk3(PhotoViewer photoViewer, Context context, k0c k0cVar) {
        super(2131232724, k0cVar, context, false);
        this.A0 = photoViewer;
    }
}
