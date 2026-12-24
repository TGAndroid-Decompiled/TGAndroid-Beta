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
        yr1 yr1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            yr1Var = zv1Var.B0;
        } else {
            yr1Var = null;
        }
        if (yr1Var != null && yr1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(yr1Var.getX(), yr1Var.getY());
            yr1Var.draw(canvas);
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
        chatActivityEnterView.y2(chatActivityEnterView.i7);
        cq3 cq3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (cq3Var != null && cq3Var.q()) {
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
        chatActivityEnterView.k2(z2);
        chatActivityEnterView.v6 = z;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            zv1Var.id();
            nrb nrbVar = zv1Var.t1;
            if (nrbVar != null) {
                nrbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ux1 ux1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = p0c.Fl;
        int i3 = ChatActivityEnterView.V7;
        int J0 = chatActivityEnterView.J0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                ux1Var.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = fp2.f(Math.min(1.0f, f), J0, i | (-16777216)) & (-117901064);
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
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            ty1 ty1Var = chatActivityEnterView.F0;
            if (ty1Var != null) {
                ty1Var.r(null);
            }
            chatActivityEnterView.W1(null, true);
            return;
        }
        chatActivityEnterView.W1("", true);
        ty1 ty1Var2 = chatActivityEnterView.F0;
        if (ty1Var2 != null) {
            ty1Var2.r(str);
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
        chatActivityEnterView.w2();
        d1c d1cVar = chatActivityEnterView.e2;
        if (d1cVar != null) {
            d1cVar.invalidate();
        }
        wx1 wx1Var = chatActivityEnterView.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
