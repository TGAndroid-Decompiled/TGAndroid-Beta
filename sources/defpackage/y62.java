package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y62 extends sh9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public y62(rrf rrfVar) {
        this.a = (byte) 1;
        this.c = rrfVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    vd5 vd5Var = chatAttachAlertPhotoLayout.d1;
                    if (vd5Var == null || (vd5Var.e == 0 && (b = vd5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((rrf) obj).g();
                    return;
                }
                return;
            default:
                sjb sjbVar = (sjb) obj;
                ch9 ch9Var = sjbVar.f;
                if (i == 1) {
                    xjb xjbVar = sjbVar.d0;
                    int i2 = xjb.W1;
                    if (xjbVar.d && sjbVar.y != null) {
                        xjbVar.B0();
                    }
                }
                if (i == 0) {
                    sjbVar.W = !ch9Var.canScrollVertically(-1);
                    ch9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                sjbVar.Q = z;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                r62 r62Var = chatAttachAlertPhotoLayout.T;
                if (r62Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    w22Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = w22Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            }
                            chatAttachAlertPhotoLayout.g0(f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        r62Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.m0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    return;
                }
                return;
            default:
                sjb sjbVar = (sjb) obj;
                xjb xjbVar = sjbVar.d0;
                ch9 ch9Var = sjbVar.f;
                boolean canScrollVertically = ch9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    sjbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                sjbVar.e.invalidate();
                int i3 = xjb.W1;
                xjbVar.b.invalidate();
                if (sjbVar.a == 6 && ch9Var.getChildCount() > 0 && RecyclerView.U(ch9Var.getChildAt(0)) >= mk7.w1(xjbVar.a).S1().L.size()) {
                    mk7.w1(xjbVar.a).S1().R();
                    return;
                }
                return;
        }
    }

    public y62(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
