package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x62 extends s7 {
    public final byte C0;
    public final nt7 D0;

    public x62(FrameLayout frameLayout, Context context, r6 r6Var, hvb hvbVar, byte b) {
        super(context, r6Var, 0, 0, false, hvbVar);
        this.C0 = b;
        this.D0 = (nt7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        nt7 nt7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) nt7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((cx4) nt7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((cyb) nt7Var).h.getText());
                return;
        }
    }

    public x62(cyb cybVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = cybVar;
    }
}
