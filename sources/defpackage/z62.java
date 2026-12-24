package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z62 extends si9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public z62(o4d o4dVar) {
        this.a = (byte) 1;
        this.c = o4dVar;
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
                    pc5 pc5Var = chatAttachAlertPhotoLayout.a1;
                    if (pc5Var == null || (pc5Var.e == 0 && (b = pc5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((o4d) obj).g();
                    return;
                }
                return;
            default:
                vlb vlbVar = (vlb) obj;
                bi9 bi9Var = vlbVar.f;
                if (i == 1) {
                    bmb bmbVar = vlbVar.a0;
                    int i2 = bmb.T1;
                    if (bmbVar.d && vlbVar.y != null) {
                        bmbVar.B0();
                    }
                }
                if (i == 0) {
                    vlbVar.T = !bi9Var.canScrollVertically(-1);
                    bi9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                vlbVar.N = z;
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
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                if (s62Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    u22Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.S.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = u22Var.S0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            }
                            chatAttachAlertPhotoLayout.f0(f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.G1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        s62Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.l0();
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
                vlb vlbVar = (vlb) obj;
                bmb bmbVar = vlbVar.a0;
                bi9 bi9Var = vlbVar.f;
                boolean canScrollVertically = bi9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    vlbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                vlbVar.e.invalidate();
                int i3 = bmb.T1;
                bmbVar.b.invalidate();
                if (vlbVar.a == 6 && bi9Var.getChildCount() > 0 && RecyclerView.U(bi9Var.getChildAt(0)) >= pk7.u1(bmbVar.a).Q1().L.size()) {
                    pk7.u1(bmbVar.a).Q1().R();
                    return;
                }
                return;
        }
    }

    public z62(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
