package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.PremiumPreviewFragment;
public final class wm0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public wm0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float f;
        a aVar;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                ((cn0) this.b).getOutline(outline);
                return;
            case 1:
                o2a o2aVar = (o2a) this.b;
                zs0 zs0Var = (zs0) o2aVar.c;
                RectF rectF = (RectF) o2aVar.b;
                t43 t43Var = zs0.I;
                zs0Var.p0(rectF);
                sq sqVar = zs0Var.s;
                if (sqVar != null) {
                    float height = ((RectF) sqVar.a).height() / 2.0f;
                    float t0 = zs0Var.t0();
                    f2 = Math.min(pm.V1(height, t0, zs0Var.x), Math.max(height, t0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qa1) this.b).d);
                return;
            case 3:
                wu1 wu1Var = (wu1) this.b;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(2131296593);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.a1;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    return;
                }
                outline.setOval(0, 0, pm.g3(wu1Var.p8(), oia.B0), pm.g3(wu1Var.p8(), oia.B0));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                s12 s12Var = chatAttachAlertPhotoLayout.d;
                float f3 = s12Var.S1[1];
                mc1 mc1Var = s12Var.J4;
                if (mc1Var != null) {
                    f = mc1Var.d() + pm.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((s12Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = pm.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = pm.P;
                    rectF2.set(of4.A(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.u0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.t0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = pm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = pm.M(16.0f);
                c62 c62Var = (c62) this.b;
                if ((view.getTag() instanceof Integer) && c62Var.O(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                if (((s) this.b).Z1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    return;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    return;
                }
            case 7:
                outline.setRoundRect(0, ((s87) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), pm.M(8.0f));
                return;
            case 8:
                int M3 = pm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, pm.M(12.0f) + aVar.getBottom(), view.getWidth() - pm.M(12.0f), pm.M(16.0f) + view.getMeasuredHeight(), pm.M(16.0f));
                return;
            case 9:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - ((ev9) this.b).X) * pm.M(12.0f));
                return;
            case 10:
                wsf wsfVar = (wsf) this.b;
                float f4 = wsfVar.U;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), wsfVar.U);
                        return;
                    }
                } else if (!wsfVar.Q) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (wsfVar.Q) {
                        f2 = pm.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                hvf hvfVar = (hvf) this.b;
                int i3 = (hvfVar.b > 1.0f ? 1 : (hvfVar.b == 1.0f ? 0 : -1));
                float f5 = hvfVar.S;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) hvfVar.R, (int) (view.getMeasuredWidth() - hvfVar.S), (int) (view.getMeasuredHeight() - hvfVar.R));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) hvfVar.R, (int) (view.getMeasuredWidth() - hvfVar.S), (int) (view.getMeasuredHeight() - hvfVar.R), hvfVar.b);
                    return;
                }
        }
    }
}
