package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
public final class e {
    public final ChatActivityEnterView a;

    public e(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(Canvas canvas) {
        vt1 vt1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.e2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            vt1Var = yx1Var.E0;
        } else {
            vt1Var = null;
        }
        if (vt1Var != null && vt1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(vt1Var.getX(), vt1Var.getY());
            vt1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        vz1 vz1Var = chatActivityEnterView.U0;
        if (vz1Var != null) {
            vz1Var.invalidate();
        }
        chatActivityEnterView.G2(chatActivityEnterView.t7);
        ut3 ut3Var = chatActivityEnterView.m1;
        boolean z2 = true;
        if (ut3Var != null && ut3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        w02 w02Var = chatActivityEnterView.I0;
        if (w02Var == null) {
            text = null;
        } else {
            text = w02Var.getText();
        }
        w02 w02Var2 = chatActivityEnterView.I0;
        if (w02Var2 == null || w02Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.q2(z2);
        chatActivityEnterView.y6 = z;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            yx1Var.rd();
            izb izbVar = yx1Var.w1;
            if (izbVar != null) {
                izbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        vz1 vz1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = l8c.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                vz1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = or2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
        if (f3 == chatActivityEnterView.E1) {
            return;
        }
        chatActivityEnterView.E1 = f3;
        ColorFilter colorFilter = (ColorFilter) sparseArray.get(f3);
        if (colorFilter == null) {
            colorFilter = new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN);
            if (sparseArray.size() > 512) {
                sparseArray.clear();
            }
            sparseArray.put(f3, colorFilter);
        }
        vz1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            w02 w02Var = chatActivityEnterView.I0;
            if (w02Var != null) {
                w02Var.r(null);
            }
            chatActivityEnterView.c2(null, true);
            return;
        }
        chatActivityEnterView.c2("", true);
        w02 w02Var2 = chatActivityEnterView.I0;
        if (w02Var2 != null) {
            w02Var2.r(str);
        }
    }

    public final void e(float f) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.B1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.I0.getText();
            if (chatActivityEnterView.I0.getLineCount() > 2 && text != null && !TextUtils.isEmpty(text.toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.j2(z);
        }
        chatActivityEnterView.E2();
        z8c z8cVar = chatActivityEnterView.h2;
        if (z8cVar != null) {
            z8cVar.invalidate();
        }
        xz1 xz1Var = chatActivityEnterView.j2;
        if (xz1Var != null) {
            xz1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
