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
        hs1 hs1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            hs1Var = kw1Var.A0;
        } else {
            hs1Var = null;
        }
        if (hs1Var != null && hs1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(hs1Var.getX(), hs1Var.getY());
            hs1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        fy1 fy1Var = chatActivityEnterView.R0;
        if (fy1Var != null) {
            fy1Var.invalidate();
        }
        chatActivityEnterView.x2(chatActivityEnterView.k7);
        lp3 lp3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (lp3Var != null && lp3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        ez1 ez1Var = chatActivityEnterView.F0;
        if (ez1Var == null) {
            text = null;
        } else {
            text = ez1Var.getText();
        }
        ez1 ez1Var2 = chatActivityEnterView.F0;
        if (ez1Var2 == null || ez1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.j2(z2);
        chatActivityEnterView.v6 = z;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            kw1Var.fd();
            nnb nnbVar = kw1Var.s1;
            if (nnbVar != null) {
                nnbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        fy1 fy1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = nwb.Ll;
        int i3 = ChatActivityEnterView.W7;
        int I0 = chatActivityEnterView.I0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                fy1Var.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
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
        fy1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            ez1 ez1Var = chatActivityEnterView.F0;
            if (ez1Var != null) {
                ez1Var.r(null);
            }
            chatActivityEnterView.V1(null, true);
            return;
        }
        chatActivityEnterView.V1("", true);
        ez1 ez1Var2 = chatActivityEnterView.F0;
        if (ez1Var2 != null) {
            ez1Var2.r(str);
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
        bxb bxbVar = chatActivityEnterView.e2;
        if (bxbVar != null) {
            bxbVar.invalidate();
        }
        hy1 hy1Var = chatActivityEnterView.g2;
        if (hy1Var != null) {
            hy1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
