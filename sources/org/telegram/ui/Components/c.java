package org.telegram.ui.Components;

import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c {
    public final ChatActivityEnterView a;

    public c(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final View a() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
        while (chatActivityEnterView2 != 0 && chatActivityEnterView2.getParent() != chatActivityEnterView.b2) {
            if (chatActivityEnterView2.getParent() instanceof View) {
                chatActivityEnterView2 = (View) chatActivityEnterView2.getParent();
            } else {
                chatActivityEnterView2 = 0;
            }
        }
        return chatActivityEnterView2;
    }

    public final boolean b(float[] fArr) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.a;
        af9 af9Var = chatActivityEnterView.i1;
        boolean z = false;
        if (af9Var != null && chatActivityEnterView.Q3 != null && af9Var.getVisibility() == 0) {
            fArr[0] = chatActivityEnterView.i1.getAudioLeft();
            z = true;
            fArr[1] = chatActivityEnterView.i1.getAudioRight();
            if (chatActivityEnterView.i1.p0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fArr[2] = f;
        }
        return z;
    }

    public final boolean c() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.u3 && chatActivityEnterView.Q3 == null && !MediaController.y().I()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        int i = ChatActivityEnterView.U7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.u3 && !chatActivityEnterView.N2 && !chatActivityEnterView.Y2) {
            if ((!chatActivityEnterView.T2 || !chatActivityEnterView.d1) && chatActivityEnterView.z0 && !chatActivityEnterView.l1 && chatActivityEnterView.E3 != null && chatActivityEnterView.F0 != null && !MediaController.y().J()) {
                zp3 zp3Var = chatActivityEnterView.j1;
                if ((zp3Var == null || !zp3Var.q()) && !chatActivityEnterView.T1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void e() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.u3 && !MediaController.y().J()) {
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && ChatActivityEnterView.this.j5) {
                chatActivityEnterView.x4 = true;
            }
            MediaController.y().B0(chatActivityEnterView.P);
            chatActivityEnterView.O3.m0(0);
            ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.Z1;
            if (slideTextView != null) {
                slideTextView.setEnabled(false);
            }
        }
    }

    public final void f(Object obj, String str, cnc cncVar) {
        if (!(obj instanceof uo3)) {
            cncVar.a(null);
            return;
        }
        int i = ChatActivityEnterView.U7;
        zp3 C0 = this.a.C0();
        C0.n();
        long uptimeMillis = SystemClock.uptimeMillis();
        C0.H.a((uo3) obj, str, new m12(C0, uptimeMillis, cncVar));
    }

    public final void g(float f, float f2) {
        float f3;
        float f4;
        float f5;
        int[] iArr;
        int[] iArr2;
        int i = ChatActivityEnterView.U7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        pwa pwaVar = chatActivityEnterView.b2;
        RectF rectF = chatActivityEnterView.G4;
        if (chatActivityEnterView.D2 != null) {
            boolean z = true;
            if (!Float.isNaN(f) && !rectF.isEmpty() && pwaVar != null) {
                chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                pwaVar.getLocationInWindow(new int[2]);
                f3 = Math.min(0.0f, f - (rectF.centerY() + (((iArr[1] - iArr2[1]) - chatActivityEnterView.D2.getTranslationY()) + chatActivityEnterView.c6)));
                float i2 = Utilities.i(f2, 1.0f, 0.0f);
                if (f3 > -1.0f) {
                    f3 = 0.0f;
                } else if (f3 > (-bm.M(90.0f))) {
                    f3 *= (3.0f - (i2 * 2.0f)) * i2 * i2;
                } else {
                    if (i2 < 0.42f) {
                        float f6 = i2 / 0.42f;
                        float f7 = 1.0f - f6;
                        f4 = 1.0f - (f6 * 0.25f);
                        f5 = f7;
                        f3 = 0.0f;
                    } else {
                        float f8 = (i2 - 0.42f) / 0.58000004f;
                        float f9 = 1.0f - f8;
                        float i3 = (ds1.i(f9, f9, f9, 1.0f) * 0.25f) + 0.75f;
                        f5 = Math.min(1.0f, f8 * 1.4f);
                        f4 = i3;
                    }
                    chatActivityEnterView.D2.setPivotX(rectF.centerX());
                    chatActivityEnterView.D2.setPivotY(rectF.centerY());
                }
                f4 = 1.0f;
                f5 = 1.0f;
                chatActivityEnterView.D2.setPivotX(rectF.centerX());
                chatActivityEnterView.D2.setPivotY(rectF.centerY());
            } else {
                f3 = 0.0f;
                f4 = 1.0f;
                f5 = 1.0f;
            }
            if (Float.isNaN(f)) {
                chatActivityEnterView.e6 = 1.0f;
            }
            if (f5 >= 1.0f && (!chatActivityEnterView.h6 || !Float.isNaN(f))) {
                z = false;
            }
            chatActivityEnterView.h6 = z;
            if (Math.abs(f3 - chatActivityEnterView.d6) >= 0.5f || (f3 == 0.0f && chatActivityEnterView.d6 != 0.0f)) {
                chatActivityEnterView.d6 = f3;
                chatActivityEnterView.D2.setTranslationY(chatActivityEnterView.c6 + f3 + chatActivityEnterView.N7);
            }
            if (Math.abs(f4 - chatActivityEnterView.f6) <= 0.001f && Math.abs(f5 - chatActivityEnterView.g6) <= 0.001f) {
                return;
            }
            chatActivityEnterView.f6 = f4;
            chatActivityEnterView.g6 = f5;
            chatActivityEnterView.D2.setScaleX(f4);
            chatActivityEnterView.D2.setScaleY(f4);
            chatActivityEnterView.D2.setAlpha(f5 * chatActivityEnterView.e6);
        }
    }
}
