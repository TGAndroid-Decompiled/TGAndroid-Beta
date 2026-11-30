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
        yq1 yq1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            yq1Var = cv1Var.A0;
        } else {
            yq1Var = null;
        }
        if (yq1Var != null && yq1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(yq1Var.getX(), yq1Var.getY());
            yq1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ww1 ww1Var = chatActivityEnterView.R0;
        if (ww1Var != null) {
            ww1Var.invalidate();
        }
        chatActivityEnterView.z2(chatActivityEnterView.l7);
        on3 on3Var = chatActivityEnterView.j1;
        boolean z2 = true;
        if (on3Var != null && on3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        wx1 wx1Var = chatActivityEnterView.F0;
        if (wx1Var == null) {
            text = null;
        } else {
            text = wx1Var.getText();
        }
        wx1 wx1Var2 = chatActivityEnterView.F0;
        if (wx1Var2 == null || wx1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.k2(z2);
        chatActivityEnterView.w6 = z;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            cv1Var.cd();
            xib xibVar = cv1Var.s1;
            if (xibVar != null) {
                xibVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ww1 ww1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = xrb.Nl;
        int i3 = ChatActivityEnterView.X7;
        int J0 = chatActivityEnterView.J0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                ww1Var.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = fn2.f(Math.min(1.0f, f), J0, i | (-16777216)) & (-117901064);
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
        ww1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        qx qxVar;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.F0;
        if (wx1Var != null && (qxVar = wx1Var.n1) != null) {
            qxVar.i(null, true);
        }
        chatActivityEnterView.W1(str, true);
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
        lsb lsbVar = chatActivityEnterView.e2;
        if (lsbVar != null) {
            lsbVar.invalidate();
        }
        yw1 yw1Var = chatActivityEnterView.g2;
        if (yw1Var != null) {
            yw1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
