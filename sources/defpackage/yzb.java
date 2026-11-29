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
public final class yzb extends t99 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final b0c r;

    public yzb(b0c b0cVar) {
        this.r = b0cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.b() >= this.f && xa9Var.b() < this.h) {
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
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        int i2 = this.e;
        b0c b0cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(b0cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            ue5 ue5Var = (ue5) view;
            TLRPC.Chat chat = (TLRPC.Chat) b0cVar.f.get(i - this.f);
            String str = (String) b0cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            ue5Var.e(chat, str2, str, z);
            ue5Var.c(b0cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        String M0;
        ue5 ue5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        ue5Var = new ue5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        ue5Var = new y34(viewGroup.getContext(), hm.L(12.0f));
                    }
                } else {
                    fh5 fh5Var = new fh5(viewGroup.getContext(), brb.L6, 21, 8, false, null);
                    fh5Var.setHeight(54);
                    fh5Var.setText(nd6.M0(2131748932, null));
                    ue5Var = fh5Var;
                }
            } else {
                View kfaVar = new kfa(viewGroup.getContext(), (mk9) null);
                Drawable W0 = brb.W0(viewGroup.getContext(), 2131231233, brb.b7);
                int i2 = brb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(brb.w0(null, i2, false));
                go2 go2Var = new go2(colorDrawable, W0);
                go2Var.x = true;
                kfaVar.setBackground(go2Var);
                asb.x(kfaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                ue5Var = kfaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = brb.m9;
            asb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            te4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, dve.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            asb.X(textView2, brb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, dve.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(hm.L(12.0f));
            textPaint.setTypeface(hm.o());
            d91 d91Var = new d91(context, new Paint(1), textPaint);
            d91Var.setWillNotDraw(false);
            d91Var.addView(imageView, dve.e(-2, -2, 1));
            frameLayout.addView(d91Var, dve.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(nd6.M0(2131743662, null));
            imageView.setImageResource(2131231238);
            b0c b0cVar = this.r;
            b0cVar.y = frameLayout;
            int i4 = b0cVar.H;
            if (i4 == 0) {
                M0 = nd6.M0(2131743659, null);
            } else if (i4 == 1) {
                M0 = nd6.M0(2131743660, null);
            } else {
                M0 = nd6.M0(2131743661, null);
            }
            b0cVar.y.setMessageText(M0);
            ja9 ja9Var = new ja9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin = hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(23.0f);
            b0cVar.y.setLayoutParams(ja9Var);
            ue5Var = frameLayout;
        }
        return new xa9(ue5Var);
    }
}
