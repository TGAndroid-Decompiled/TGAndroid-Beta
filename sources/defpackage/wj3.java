package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class wj3 extends bz1 {
    public final byte C0 = 4;
    public final Object D0;

    public wj3(tm9 tm9Var, Context context, wue wueVar) {
        super(2131232725, wueVar, context, true);
        this.D0 = tm9Var;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((zk9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((zk9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((tm9) obj).d0 && this.w <= 0) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    @Override
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = ave.ig;
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((PhotoViewer) obj).x0(i);
            case 4:
                return ave.u0(ave.M5, ((bia) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override
    public final boolean j() {
        switch (this.C0) {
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
        switch (this.C0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(rf6.G(((jl3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public wj3(zk9 zk9Var, Context context, int i, wue wueVar) {
        super(i, wueVar, context, true);
        this.D0 = zk9Var;
    }

    public wj3(bia biaVar, Context context, wue wueVar) {
        super(2131232725, wueVar, context, false);
        this.D0 = biaVar;
    }

    public wj3(jl3 jl3Var, Context context, wue wueVar) {
        super(2131232725, wueVar, context, false);
        this.D0 = jl3Var;
    }

    public wj3(PhotoViewer photoViewer, Context context, wue wueVar) {
        super(2131232725, wueVar, context, false);
        this.D0 = photoViewer;
    }
}
