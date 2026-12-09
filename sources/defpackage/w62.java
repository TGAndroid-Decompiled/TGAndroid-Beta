package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class w62 implements glc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final k72 e;

    public w62(c72 c72Var, boolean z, boolean z2, int i) {
        this.e = c72Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        k72 k72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                f32 f32Var = ((e72) k72Var).b.d;
                if (f32Var != null) {
                    f32Var.M2 = true;
                }
                f32Var.d3.x0(7, true, this.b, this.d, 0, 0L, f32Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((c72) k72Var).c;
                f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                f32Var2.u4 = true;
                f32Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                z22 z22Var = f32Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                z22Var.x0(i, true, this.c, this.d, 0, 0L, f32Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                f32Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public w62(e72 e72Var, boolean z, int i, boolean z2) {
        this.e = e72Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
