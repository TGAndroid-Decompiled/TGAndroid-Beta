package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z9c extends ai9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final cac r;

    public z9c(cac cacVar) {
        this.r = cacVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.b() >= this.f && cj9Var.b() < this.h) {
            return true;
        }
        return false;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (!arrayList.isEmpty()) {
            int i = this.c;
            int i2 = i + 1;
            this.e = i;
            int i3 = i + 2;
            this.c = i3;
            this.f = i2;
            int size = (arrayList.size() - 1) + i3;
            this.h = size;
            this.c = size + 1;
            this.n = size;
        }
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        if (i == this.n) {
            return 5;
        }
        return 4;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        int i2 = this.e;
        cac cacVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(cacVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            xj5 xj5Var = (xj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) cacVar.f.get(i - this.f);
            String str = (String) cacVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            xj5Var.e(chat, str2, str, z);
            xj5Var.c(cacVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        String M0;
        xj5 xj5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        xj5Var = new xj5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        xj5Var = new s54(viewGroup.getContext(), bm.M(12.0f));
                    }
                } else {
                    jm5 jm5Var = new jm5(viewGroup.getContext(), p0c.F6, 21, 8, false, null);
                    jm5Var.setHeight(54);
                    jm5Var.setText(wi6.M0(2131748882, null));
                    xj5Var = jm5Var;
                }
            } else {
                View aoaVar = new aoa(viewGroup.getContext(), (nu9) null);
                Drawable X0 = p0c.X0(viewGroup.getContext(), 2131231237, p0c.V6);
                int i2 = p0c.U6;
                ColorDrawable colorDrawable = new ColorDrawable(p0c.v0(null, i2, false));
                jp2 jp2Var = new jp2(colorDrawable, X0);
                jp2Var.x = true;
                aoaVar.setBackground(jp2Var);
                r1c.x(aoaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                xj5Var = aoaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = p0c.g9;
            r1c.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            xu2.s(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, o6f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            r1c.X(textView2, p0c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, o6f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, o6f.e(-2, -2, 1));
            frameLayout.addView(m91Var, o6f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(wi6.M0(2131743516, null));
            imageView.setImageResource(2131231242);
            cac cacVar = this.r;
            cacVar.y = frameLayout;
            int i4 = cacVar.H;
            if (i4 == 0) {
                M0 = wi6.M0(2131743513, null);
            } else if (i4 == 1) {
                M0 = wi6.M0(2131743514, null);
            } else {
                M0 = wi6.M0(2131743515, null);
            }
            cacVar.y.setMessageText(M0);
            oi9 oi9Var = new oi9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oi9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) oi9Var).topMargin = bm.M(23.0f);
            cacVar.y.setLayoutParams(oi9Var);
            xj5Var = frameLayout;
        }
        return new cj9(xj5Var);
    }
}
