package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class xk3 extends i02 {
    public final Object A0;
    public final byte z0 = 3;

    public xk3(lr9 lr9Var, Context context, rxb rxbVar) {
        super(2131232720, rxbVar, context, true);
        this.A0 = lr9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((pp9) this.A0).j0();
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
                if (!((pp9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((lr9) obj).a0 && this.w <= 0) {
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
                int i = vxb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return vxb.u0(vxb.M5, ((qna) obj).H0);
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
                accessibilityNodeInfo.setText(fi6.G(((nm3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public xk3(pp9 pp9Var, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context, true);
        this.A0 = pp9Var;
    }

    public xk3(qna qnaVar, Context context, rxb rxbVar) {
        super(2131232720, rxbVar, context, false);
        this.A0 = qnaVar;
    }

    public xk3(nm3 nm3Var, Context context, rxb rxbVar) {
        super(2131232720, rxbVar, context, false);
        this.A0 = nm3Var;
    }

    public xk3(PhotoViewer photoViewer, Context context, rxb rxbVar) {
        super(2131232720, rxbVar, context, false);
        this.A0 = photoViewer;
    }
}
