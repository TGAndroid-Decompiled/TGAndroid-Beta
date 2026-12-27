package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x82 extends fp9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public x82(kxe kxeVar) {
        this.a = (byte) 1;
        this.c = kxeVar;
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
                    xh5 xh5Var = chatAttachAlertPhotoLayout.d1;
                    if (xh5Var == null || (xh5Var.e == 0 && (b = xh5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((kxe) obj).g();
                    return;
                }
                return;
            default:
                ktb ktbVar = (ktb) obj;
                oo9 oo9Var = ktbVar.f;
                if (i == 1) {
                    ptb ptbVar = ktbVar.d0;
                    int i2 = ptb.W1;
                    if (ptbVar.d && ktbVar.y != null) {
                        ptbVar.B0();
                    }
                }
                if (i == 0) {
                    ktbVar.W = !oo9Var.canScrollVertically(-1);
                    oo9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                ktbVar.Q = z;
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
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                q82 q82Var = chatAttachAlertPhotoLayout.T;
                if (q82Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    t42Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = t42Var.V0;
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
                        q82Var.getFastScroll().setAlpha(0.0f);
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
                ktb ktbVar = (ktb) obj;
                ptb ptbVar = ktbVar.d0;
                oo9 oo9Var = ktbVar.f;
                boolean canScrollVertically = oo9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    ktbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                ktbVar.e.invalidate();
                int i3 = ptb.W1;
                ptbVar.b.invalidate();
                if (ktbVar.a == 6 && oo9Var.getChildCount() > 0 && RecyclerView.U(oo9Var.getChildAt(0)) >= kq7.w1(ptbVar.a).S1().L.size()) {
                    kq7.w1(ptbVar.a).S1().R();
                    return;
                }
                return;
        }
    }

    public x82(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
