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
public final class z1c extends pb9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final c2c r;

    public z1c(c2c c2cVar) {
        this.r = c2cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.b() >= this.f && vc9Var.b() < this.h) {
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
    public final void t(vc9 vc9Var, int i) {
        View view = vc9Var.a;
        int i2 = this.e;
        c2c c2cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(c2cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            ag5 ag5Var = (ag5) view;
            TLRPC.Chat chat = (TLRPC.Chat) c2cVar.f.get(i - this.f);
            String str = (String) c2cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            ag5Var.e(chat, str2, str, z);
            ag5Var.c(c2cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        String M0;
        ag5 ag5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        ag5Var = new ag5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        ag5Var = new b44(viewGroup.getContext(), gl.M(12.0f));
                    }
                } else {
                    li5 li5Var = new li5(viewGroup.getContext(), zsb.L6, 21, 8, false, null);
                    li5Var.setHeight(54);
                    li5Var.setText(ue6.M0(2131748956, null));
                    ag5Var = li5Var;
                }
            } else {
                View lhaVar = new lha(viewGroup.getContext(), (jm9) null);
                Drawable W0 = zsb.W0(viewGroup.getContext(), 2131231235, zsb.b7);
                int i2 = zsb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(zsb.w0(null, i2, false));
                co2 co2Var = new co2(colorDrawable, W0);
                co2Var.x = true;
                lhaVar.setBackground(co2Var);
                xtb.x(lhaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                ag5Var = lhaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = zsb.m9;
            xtb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            nf4.x(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, rxe.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            xtb.X(textView2, zsb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, rxe.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            o81 o81Var = new o81(context, new Paint(1), textPaint);
            o81Var.setWillNotDraw(false);
            o81Var.addView(imageView, rxe.e(-2, -2, 1));
            frameLayout.addView(o81Var, rxe.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ue6.M0(2131743686, null));
            imageView.setImageResource(2131231240);
            c2c c2cVar = this.r;
            c2cVar.y = frameLayout;
            int i4 = c2cVar.H;
            if (i4 == 0) {
                M0 = ue6.M0(2131743683, null);
            } else if (i4 == 1) {
                M0 = ue6.M0(2131743684, null);
            } else {
                M0 = ue6.M0(2131743685, null);
            }
            c2cVar.y.setMessageText(M0);
            hc9 hc9Var = new hc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) hc9Var).bottomMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) hc9Var).topMargin = gl.M(23.0f);
            c2cVar.y.setLayoutParams(hc9Var);
            ag5Var = frameLayout;
        }
        return new vc9(ag5Var);
    }
}
