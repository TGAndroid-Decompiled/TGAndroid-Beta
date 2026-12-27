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
        pt1 pt1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.e2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null) {
            pt1Var = rx1Var.E0;
        } else {
            pt1Var = null;
        }
        if (pt1Var != null && pt1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(pt1Var.getX(), pt1Var.getY());
            pt1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        oz1 oz1Var = chatActivityEnterView.U0;
        if (oz1Var != null) {
            oz1Var.invalidate();
        }
        chatActivityEnterView.G2(chatActivityEnterView.t7);
        nt3 nt3Var = chatActivityEnterView.m1;
        boolean z2 = true;
        if (nt3Var != null && nt3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        p02 p02Var = chatActivityEnterView.I0;
        if (p02Var == null) {
            text = null;
        } else {
            text = p02Var.getText();
        }
        p02 p02Var2 = chatActivityEnterView.I0;
        if (p02Var2 == null || p02Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.q2(z2);
        chatActivityEnterView.y6 = z;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null) {
            rx1Var.wd();
            czb czbVar = rx1Var.w1;
            if (czbVar != null) {
                czbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        oz1 oz1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = ord.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                oz1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = gr2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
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
        oz1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            p02 p02Var = chatActivityEnterView.I0;
            if (p02Var != null) {
                p02Var.r(null);
            }
            chatActivityEnterView.c2(null, true);
            return;
        }
        chatActivityEnterView.c2("", true);
        p02 p02Var2 = chatActivityEnterView.I0;
        if (p02Var2 != null) {
            p02Var2.r(str);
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
        csd csdVar = chatActivityEnterView.h2;
        if (csdVar != null) {
            csdVar.invalidate();
        }
        qz1 qz1Var = chatActivityEnterView.j2;
        if (qz1Var != null) {
            qz1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
