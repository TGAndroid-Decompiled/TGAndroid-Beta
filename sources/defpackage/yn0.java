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
public final class yn0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public yn0(Object obj, byte b) {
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
                ((eo0) this.b).getOutline(outline);
                return;
            case 1:
                pga pgaVar = (pga) this.b;
                iu0 iu0Var = (iu0) pgaVar.c;
                RectF rectF = (RectF) pgaVar.b;
                d93 d93Var = iu0.I;
                iu0Var.q0(rectF);
                dr drVar = iu0Var.s;
                if (drVar != null) {
                    float height = ((RectF) drVar.a).height() / 2.0f;
                    float u0 = iu0Var.u0();
                    f2 = Math.min(an.V1(height, u0, iu0Var.x), Math.max(height, u0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((mc1) this.b).d);
                return;
            case 3:
                rx1 rx1Var = (rx1) this.b;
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
                outline.setOval(0, 0, an.g3(rx1Var.p8(), pxa.B0), an.g3(rx1Var.p8(), pxa.B0));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                float f3 = t42Var.S1[1];
                je1 je1Var = t42Var.J4;
                if (je1Var != null) {
                    f = je1Var.d() + an.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((t42Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = an.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = an.P;
                    rectF2.set(kl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.u0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = an.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = an.M(16.0f);
                g92 g92Var = (g92) this.b;
                if ((view.getTag() instanceof Integer) && g92Var.O(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                if (((s) this.b).Y1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    return;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    return;
                }
            case 7:
                outline.setRoundRect(0, ((ri7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), an.M(8.0f));
                return;
            case 8:
                int M3 = an.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, an.M(12.0f) + aVar.getBottom(), view.getWidth() - an.M(12.0f), an.M(16.0f) + view.getMeasuredHeight(), an.M(16.0f));
                return;
            case 9:
                gqe gqeVar = (gqe) this.b;
                float f4 = gqeVar.U;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), gqeVar.U);
                        return;
                    }
                } else if (!gqeVar.Q) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (gqeVar.Q) {
                        f2 = an.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                xse xseVar = (xse) this.b;
                int i3 = (xseVar.b > 1.0f ? 1 : (xseVar.b == 1.0f ? 0 : -1));
                float f5 = xseVar.S;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) xseVar.R, (int) (view.getMeasuredWidth() - xseVar.S), (int) (view.getMeasuredHeight() - xseVar.R));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) xseVar.R, (int) (view.getMeasuredWidth() - xseVar.S), (int) (view.getMeasuredHeight() - xseVar.R), xseVar.b);
                    return;
                }
        }
    }
}
