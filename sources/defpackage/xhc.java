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
public final class xhc extends to9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final aic r;

    public xhc(aic aicVar) {
        this.r = aicVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.b() >= this.f && vp9Var.b() < this.h) {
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
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        int i2 = this.e;
        aic aicVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(aicVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            mp5 mp5Var = (mp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) aicVar.f.get(i - this.f);
            String str = (String) aicVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            mp5Var.e(chat, str2, str, z);
            mp5Var.c(aicVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        String M0;
        mp5 mp5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        mp5Var = new mp5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        mp5Var = new u94(viewGroup.getContext(), cn.M(12.0f));
                    }
                } else {
                    xr5 xr5Var = new xr5(viewGroup.getContext(), l8c.F6, 21, 8, false, null);
                    xr5Var.setHeight(54);
                    xr5Var.setText(xo6.M0(2131748849, null));
                    mp5Var = xr5Var;
                }
            } else {
                View qvaVar = new qva(viewGroup.getContext(), (dg9) null);
                Drawable Y0 = l8c.Y0(viewGroup.getContext(), 2131231238, l8c.V6);
                int i2 = l8c.U6;
                ColorDrawable colorDrawable = new ColorDrawable(l8c.v0(null, i2, false));
                sr2 sr2Var = new sr2(colorDrawable, Y0);
                sr2Var.x = true;
                qvaVar.setBackground(sr2Var);
                n9c.x(qvaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                mp5Var = qvaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = l8c.g9;
            n9c.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            rl4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            n9c.X(textView2, l8c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, mgf.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(cn.M(12.0f));
            textPaint.setTypeface(cn.o());
            fb1 fb1Var = new fb1(context, new Paint(1), textPaint);
            fb1Var.setWillNotDraw(false);
            fb1Var.addView(imageView, mgf.e(-2, -2, 1));
            frameLayout.addView(fb1Var, mgf.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(xo6.M0(2131743485, null));
            imageView.setImageResource(2131231243);
            aic aicVar = this.r;
            aicVar.y = frameLayout;
            int i4 = aicVar.K;
            if (i4 == 0) {
                M0 = xo6.M0(2131743482, null);
            } else if (i4 == 1) {
                M0 = xo6.M0(2131743483, null);
            } else {
                M0 = xo6.M0(2131743484, null);
            }
            aicVar.y.setMessageText(M0);
            hp9 hp9Var = new hp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin = cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(23.0f);
            aicVar.y.setLayoutParams(hp9Var);
            mp5Var = frameLayout;
        }
        return new vp9(mp5Var);
    }
}
