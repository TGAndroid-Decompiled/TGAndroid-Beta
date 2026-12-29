package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w62 extends r7 {
    public final byte F0;
    public final ax7 G0;

    public w62(FrameLayout frameLayout, Context context, r6 r6Var, ule uleVar, byte b) {
        super(context, r6Var, 0, 0, false, uleVar);
        this.F0 = b;
        this.G0 = (ax7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        ax7 ax7Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) ax7Var).R.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((dz4) ax7Var).H.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ooe) ax7Var).h.getText());
                return;
        }
    }

    public w62(ooe ooeVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = ooeVar;
    }
}
