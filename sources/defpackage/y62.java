package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y62 extends ed9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public y62(twc twcVar) {
        this.a = (byte) 1;
        this.c = twcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i2 = w22Var.s;
                    if (((w22Var.f3.b[0] - i2) - q0) + i2 < w22Var.N0() && (vb9Var = (vb9) s62Var.L(0)) != null) {
                        View view = vb9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            s62Var.A0(0, top2 - topScrollOffset2, null);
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
                    ((twc) obj).g();
                    return;
                }
                return;
            default:
                mfb mfbVar = (mfb) obj;
                lc9 lc9Var = mfbVar.f;
                if (i == 1) {
                    rfb rfbVar = mfbVar.a0;
                    int i3 = rfb.T1;
                    if (rfbVar.d && mfbVar.y != null) {
                        rfbVar.A0();
                    }
                }
                if (i == 0) {
                    mfbVar.T = !lc9Var.canScrollVertically(-1);
                    lc9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                mfbVar.N = z;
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
                h72 h72Var = chatAttachAlertPhotoLayout.S;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                if (s62Var.getChildCount() > 0) {
                    w22Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (h72Var.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = w22Var.S0;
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
                            sb9 fastScroll = s62Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(h72Var.E(s62Var));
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
                        s62Var.getFastScroll().setAlpha(0.0f);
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
                mfb mfbVar = (mfb) obj;
                rfb rfbVar = mfbVar.a0;
                lc9 lc9Var = mfbVar.f;
                boolean canScrollVertically = lc9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    mfbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                mfbVar.e.invalidate();
                int i3 = rfb.T1;
                rfbVar.b.invalidate();
                if (mfbVar.a == 6 && lc9Var.getChildCount() > 0 && RecyclerView.S(lc9Var.getChildAt(0)) >= yg7.s1(rfbVar.a).O1().L.size()) {
                    yg7.s1(rfbVar.a).O1().R();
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
