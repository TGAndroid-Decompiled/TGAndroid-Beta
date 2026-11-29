package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w52 implements hk, k99, z6d {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t62 t62Var = chatAttachAlertPhotoLayout.Q;
        if (t62Var != null) {
            chatAttachAlertPhotoLayout.C0 = f;
            t62Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.x0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (!o22Var.Q2) {
            if (i == 0 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                m22 m22Var = o22Var.W3;
                if (m22Var != null) {
                    m22Var.H0(0, false, true, 0, 0, 0L, o22Var.b1(), false, 0L);
                }
                return true;
            } else if (view instanceof ma8) {
                bb9 bb9Var = chatAttachAlertPhotoLayout.J;
                boolean z2 = !((ma8) view).a();
                chatAttachAlertPhotoLayout.L = z2;
                bb9Var.d(i, view, z2);
            }
        }
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                o22Var.F0();
                o22Var.W3.H0(7, false, z, i, 0, 0L, o22Var.b1(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                o22Var2.F0();
                o22Var2.W3.H0(4, true, z, i, 0, 0L, o22Var2.b1(), false, 0L);
                return;
        }
    }
}
