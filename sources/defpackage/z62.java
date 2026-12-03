package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z62 extends fd9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public z62(uwc uwcVar) {
        this.a = (byte) 1;
        this.c = uwcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                t62 t62Var = chatAttachAlertPhotoLayout.Q;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = x22Var.q0();
                    int i2 = x22Var.s;
                    if (((x22Var.f3.b[0] - i2) - q0) + i2 < x22Var.N0() && (wb9Var = (wb9) t62Var.L(0)) != null) {
                        View view = wb9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            t62Var.A0(0, top2 - topScrollOffset2, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((uwc) obj).g();
                    return;
                }
                return;
            default:
                nfb nfbVar = (nfb) obj;
                mc9 mc9Var = nfbVar.f;
                if (i == 1) {
                    sfb sfbVar = nfbVar.a0;
                    int i3 = sfb.T1;
                    if (sfbVar.d && nfbVar.y != null) {
                        sfbVar.A0();
                    }
                }
                if (i == 0) {
                    nfbVar.T = !mc9Var.canScrollVertically(-1);
                    mc9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                nfbVar.N = z;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                i72 i72Var = chatAttachAlertPhotoLayout.S;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                t62 t62Var = chatAttachAlertPhotoLayout.Q;
                if (t62Var.getChildCount() > 0) {
                    x22Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (i72Var.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = x22Var.S0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.A1;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                            }
                            tb9 fastScroll = t62Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(i72Var.E(t62Var));
                            }
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
                            chatAttachAlertPhotoLayout.A1 = ofFloat;
                            ofFloat.setDuration(100L);
                            chatAttachAlertPhotoLayout.A1.start();
                        }
                    } else {
                        ObjectAnimator objectAnimator2 = chatAttachAlertPhotoLayout.A1;
                        if (objectAnimator2 != null) {
                            objectAnimator2.cancel();
                        }
                        t62Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.k0();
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
                nfb nfbVar = (nfb) obj;
                sfb sfbVar = nfbVar.a0;
                mc9 mc9Var = nfbVar.f;
                boolean canScrollVertically = mc9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    nfbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                nfbVar.e.invalidate();
                int i3 = sfb.T1;
                sfbVar.b.invalidate();
                if (nfbVar.a == 6 && mc9Var.getChildCount() > 0 && RecyclerView.S(mc9Var.getChildAt(0)) >= ah7.s1(sfbVar.a).O1().L.size()) {
                    ah7.s1(sfbVar.a).O1().R();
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
