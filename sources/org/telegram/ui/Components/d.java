package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
public final class d {
    public final ChatActivityEnterView a;

    public d(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(Canvas canvas) {
        fs1 fs1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        hw1 hw1Var = chatActivityEnterView.E3;
        if (hw1Var != null) {
            fs1Var = hw1Var.A0;
        } else {
            fs1Var = null;
        }
        if (fs1Var != null && fs1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(fs1Var.getX(), fs1Var.getY());
            fs1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        by1 by1Var = chatActivityEnterView.R0;
        if (by1Var != null) {
            by1Var.invalidate();
        }
        chatActivityEnterView.x2(chatActivityEnterView.k7);
        kp3 kp3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (kp3Var != null && kp3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var == null) {
            text = null;
        } else {
            text = az1Var.getText();
        }
        az1 az1Var2 = chatActivityEnterView.F0;
        if (az1Var2 == null || az1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.j2(z2);
        chatActivityEnterView.v6 = z;
        hw1 hw1Var = chatActivityEnterView.E3;
        if (hw1Var != null) {
            hw1Var.gd();
            jnb jnbVar = hw1Var.s1;
            if (jnbVar != null) {
                jnbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        by1 by1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = jwb.Ll;
        int i3 = ChatActivityEnterView.W7;
        int I0 = chatActivityEnterView.I0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                by1Var.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = vo2.f(Math.min(1.0f, f), I0, i | (-16777216)) & (-117901064);
        if (f2 == chatActivityEnterView.B1) {
            return;
        }
        chatActivityEnterView.B1 = f2;
        ColorFilter colorFilter = (ColorFilter) sparseArray.get(f2);
        if (colorFilter == null) {
            colorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
            if (sparseArray.size() > 512) {
                sparseArray.clear();
            }
            sparseArray.put(f2, colorFilter);
        }
        by1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null) {
                az1Var.r(null);
            }
            chatActivityEnterView.V1(null, true);
            return;
        }
        chatActivityEnterView.V1("", true);
        az1 az1Var2 = chatActivityEnterView.F0;
        if (az1Var2 != null) {
            az1Var2.r(str);
        }
    }

    public final void e(float f) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.y1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.F0.getText();
            if (chatActivityEnterView.F0.getLineCount() > 2 && text != null && !TextUtils.isEmpty(text.toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.c2(z);
        }
        chatActivityEnterView.v2();
        xwb xwbVar = chatActivityEnterView.e2;
        if (xwbVar != null) {
            xwbVar.invalidate();
        }
        dy1 dy1Var = chatActivityEnterView.g2;
        if (dy1Var != null) {
            dy1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
