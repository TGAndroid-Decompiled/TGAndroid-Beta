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
        xr1 xr1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            xr1Var = cw1Var.A0;
        } else {
            xr1Var = null;
        }
        if (xr1Var != null && xr1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(xr1Var.getX(), xr1Var.getY());
            xr1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.R0;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        chatActivityEnterView.y2(chatActivityEnterView.m7);
        dp3 dp3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (dp3Var != null && dp3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        wy1 wy1Var = chatActivityEnterView.F0;
        if (wy1Var == null) {
            text = null;
        } else {
            text = wy1Var.getText();
        }
        wy1 wy1Var2 = chatActivityEnterView.F0;
        if (wy1Var2 == null || wy1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.j2(z2);
        chatActivityEnterView.x6 = z;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            cw1Var.dd();
            wkb wkbVar = cw1Var.s1;
            if (wkbVar != null) {
                wkbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = wtb.Nl;
        int i3 = ChatActivityEnterView.Y7;
        int I0 = chatActivityEnterView.I0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                wx1Var.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = mo2.f(Math.min(1.0f, f), I0, i | (-16777216)) & (-117901064);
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
        wx1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            wy1 wy1Var = chatActivityEnterView.F0;
            if (wy1Var != null) {
                wy1Var.r(null);
            }
            chatActivityEnterView.V1(null, true);
            return;
        }
        chatActivityEnterView.V1("", true);
        wy1 wy1Var2 = chatActivityEnterView.F0;
        if (wy1Var2 != null) {
            wy1Var2.r(str);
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
        chatActivityEnterView.w2();
        kub kubVar = chatActivityEnterView.e2;
        if (kubVar != null) {
            kubVar.invalidate();
        }
        yx1 yx1Var = chatActivityEnterView.g2;
        if (yx1Var != null) {
            yx1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
