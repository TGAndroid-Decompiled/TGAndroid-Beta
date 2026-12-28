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
        cs1 cs1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.e2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            cs1Var = yv1Var.E0;
        } else {
            cs1Var = null;
        }
        if (cs1Var != null && cs1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(cs1Var.getX(), cs1Var.getY());
            cs1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ux1 ux1Var = chatActivityEnterView.U0;
        if (ux1Var != null) {
            ux1Var.invalidate();
        }
        chatActivityEnterView.G2(chatActivityEnterView.t7);
        mq3 mq3Var = chatActivityEnterView.m1;
        boolean z2 = true;
        if (mq3Var != null && mq3Var.o()) {
            z = true;
        } else {
            z = false;
        }
        uy1 uy1Var = chatActivityEnterView.I0;
        if (uy1Var == null) {
            text = null;
        } else {
            text = uy1Var.getText();
        }
        uy1 uy1Var2 = chatActivityEnterView.I0;
        if (uy1Var2 == null || uy1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.q2(z2);
        chatActivityEnterView.y6 = z;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            yv1Var.wd();
            enb enbVar = yv1Var.w1;
            if (enbVar != null) {
                enbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ux1 ux1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = aje.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                ux1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = ro2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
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
        ux1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            uy1 uy1Var = chatActivityEnterView.I0;
            if (uy1Var != null) {
                uy1Var.r(null);
            }
            chatActivityEnterView.c2(null, true);
            return;
        }
        chatActivityEnterView.c2("", true);
        uy1 uy1Var2 = chatActivityEnterView.I0;
        if (uy1Var2 != null) {
            uy1Var2.r(str);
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
        oje ojeVar = chatActivityEnterView.h2;
        if (ojeVar != null) {
            ojeVar.invalidate();
        }
        vx1 vx1Var = chatActivityEnterView.j2;
        if (vx1Var != null) {
            vx1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
