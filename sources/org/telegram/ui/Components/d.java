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
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            wr1Var = zv1Var.A0;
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
        ux1 ux1Var = chatActivityEnterView.R0;
        if (ux1Var != null) {
            ux1Var.invalidate();
        }
        chatActivityEnterView.D2(chatActivityEnterView.t7);
        io3 io3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (io3Var != null && io3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var == null) {
            text = null;
        } else {
            text = ty1Var.getText();
        }
        ty1 ty1Var2 = chatActivityEnterView.F0;
        if (ty1Var2 == null || ty1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.m2(z2);
        chatActivityEnterView.w6 = z;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            zv1Var.ed();
            aib aibVar = zv1Var.s1;
            if (aibVar != null) {
                aibVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ux1 ux1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = brb.Nl;
        int i3 = ChatActivityEnterView.f8;
        int J0 = chatActivityEnterView.J0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                ux1Var.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = co2.f(Math.min(1.0f, f), J0, i | (-16777216)) & (-117901064);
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
        ux1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ry ryVar;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null && (ryVar = ty1Var.n1) != null) {
            ryVar.i(null, true);
        }
        chatActivityEnterView.Y1(str, true);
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
            chatActivityEnterView.f2(z);
        }
        chatActivityEnterView.B2();
        qrb qrbVar = chatActivityEnterView.e2;
        if (qrbVar != null) {
            qrbVar.invalidate();
        }
        wx1 wx1Var = chatActivityEnterView.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
