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
public final class x2c extends lc9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final a3c r;

    public x2c(a3c a3cVar) {
        this.r = a3cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.b() >= this.f && pd9Var.b() < this.h) {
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
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        int i2 = this.e;
        a3c a3cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(a3cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            wg5 wg5Var = (wg5) view;
            TLRPC.Chat chat = (TLRPC.Chat) a3cVar.f.get(i - this.f);
            String str = (String) a3cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            wg5Var.e(chat, str2, str, z);
            wg5Var.c(a3cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        String M0;
        wg5 wg5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        wg5Var = new wg5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        wg5Var = new x44(viewGroup.getContext(), pl.M(12.0f));
                    }
                } else {
                    hj5 hj5Var = new hj5(viewGroup.getContext(), wtb.L6, 21, 8, false, null);
                    hj5Var.setHeight(54);
                    hj5Var.setText(qf6.M0(2131748956, null));
                    wg5Var = hj5Var;
                }
            } else {
                View fiaVar = new fia(viewGroup.getContext(), (ep9) null);
                Drawable W0 = wtb.W0(viewGroup.getContext(), 2131231235, wtb.b7);
                int i2 = wtb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i2, false));
                qo2 qo2Var = new qo2(colorDrawable, W0);
                qo2Var.x = true;
                fiaVar.setBackground(qo2Var);
                uub.x(fiaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                wg5Var = fiaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = wtb.m9;
            uub.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zt2.t(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            uub.X(textView2, wtb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, sye.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(pl.M(12.0f));
            textPaint.setTypeface(pl.o());
            b91 b91Var = new b91(context, new Paint(1), textPaint);
            b91Var.setWillNotDraw(false);
            b91Var.addView(imageView, sye.e(-2, -2, 1));
            frameLayout.addView(b91Var, sye.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(qf6.M0(2131743678, null));
            imageView.setImageResource(2131231240);
            a3c a3cVar = this.r;
            a3cVar.y = frameLayout;
            int i4 = a3cVar.H;
            if (i4 == 0) {
                M0 = qf6.M0(2131743675, null);
            } else if (i4 == 1) {
                M0 = qf6.M0(2131743676, null);
            } else {
                M0 = qf6.M0(2131743677, null);
            }
            a3cVar.y.setMessageText(M0);
            bd9 bd9Var = new bd9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin = pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(23.0f);
            a3cVar.y.setLayoutParams(bd9Var);
            wg5Var = frameLayout;
        }
        return new pd9(wg5Var);
    }
}
