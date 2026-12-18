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
        xs1 xs1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.e2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            xs1Var = zw1Var.D0;
        } else {
            xs1Var = null;
        }
        if (xs1Var != null && xs1Var.getWidth() > 0) {
            canvas.save();
            canvas.translate(xs1Var.getX(), xs1Var.getY());
            xs1Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void b() {
        boolean z;
        Editable text;
        ChatActivityEnterView chatActivityEnterView = this.a;
        xy1 xy1Var = chatActivityEnterView.U0;
        if (xy1Var != null) {
            xy1Var.invalidate();
        }
        chatActivityEnterView.A2(chatActivityEnterView.l7);
        ns3 ns3Var = chatActivityEnterView.m1;
        boolean z2 = true;
        if (ns3Var != null && ns3Var.q()) {
            z = true;
        } else {
            z = false;
        }
        yz1 yz1Var = chatActivityEnterView.I0;
        if (yz1Var == null) {
            text = null;
        } else {
            text = yz1Var.getText();
        }
        yz1 yz1Var2 = chatActivityEnterView.I0;
        if (yz1Var2 == null || yz1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) {
            z2 = false;
        }
        chatActivityEnterView.m2(z2);
        chatActivityEnterView.y6 = z;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            zw1Var.ld();
            gxb gxbVar = zw1Var.v1;
            if (gxbVar != null) {
                gxbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        xy1 xy1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = j6c.Fl;
        float f2 = ChatActivityEnterView.j9;
        int L0 = chatActivityEnterView.L0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                xy1Var.setColorFilter(new PorterDuffColorFilter(L0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = lq2.f(Math.min(1.0f, f), L0, i | (-16777216)) & (-117901064);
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
        xy1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            yz1 yz1Var = chatActivityEnterView.I0;
            if (yz1Var != null) {
                yz1Var.r(null);
            }
            chatActivityEnterView.Y1(null, true);
            return;
        }
        chatActivityEnterView.Y1("", true);
        yz1 yz1Var2 = chatActivityEnterView.I0;
        if (yz1Var2 != null) {
            yz1Var2.r(str);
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
            chatActivityEnterView.f2(z);
        }
        chatActivityEnterView.y2();
        y6c y6cVar = chatActivityEnterView.h2;
        if (y6cVar != null) {
            y6cVar.invalidate();
        }
        zy1 zy1Var = chatActivityEnterView.j2;
        if (zy1Var != null) {
            zy1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
