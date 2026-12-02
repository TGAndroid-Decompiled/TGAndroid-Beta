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
        wr1 wr1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            wr1Var = bw1Var.A0;
        } else {
            wr1Var = null;
        }
        if (wr1Var != null && wr1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(wr1Var.getX(), wr1Var.getY());
            wr1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        vx1 vx1Var = chatActivityEnterView.R0;
        if (vx1Var != null) {
            vx1Var.invalidate();
        }
        chatActivityEnterView.z2(chatActivityEnterView.m7);
        cp3 cp3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (cp3Var != null && cp3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        vy1 vy1Var = chatActivityEnterView.F0;
        if (vy1Var == null) {
            text = null;
        } else {
            text = vy1Var.getText();
        }
        vy1 vy1Var2 = chatActivityEnterView.F0;
        if (vy1Var2 == null || vy1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.k2(z2);
        chatActivityEnterView.x6 = z;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            bw1Var.dd();
            wkb wkbVar = bw1Var.s1;
            if (wkbVar != null) {
                wkbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        vx1 vx1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = xtb.Nl;
        int i3 = ChatActivityEnterView.Y7;
        int J0 = chatActivityEnterView.J0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                vx1Var.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = lo2.f(Math.min(1.0f, f), J0, i | (-16777216)) & (-117901064);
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
        vx1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            vy1 vy1Var = chatActivityEnterView.F0;
            if (vy1Var != null) {
                vy1Var.r(null);
            }
            chatActivityEnterView.W1(null, true);
            return;
        }
        chatActivityEnterView.W1("", true);
        vy1 vy1Var2 = chatActivityEnterView.F0;
        if (vy1Var2 != null) {
            vy1Var2.r(str);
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
            chatActivityEnterView.d2(z);
        }
        chatActivityEnterView.x2();
        lub lubVar = chatActivityEnterView.e2;
        if (lubVar != null) {
            lubVar.invalidate();
        }
        xx1 xx1Var = chatActivityEnterView.g2;
        if (xx1Var != null) {
            xx1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
