package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class zx5 extends my0 {
    public boolean l1;

    public zx5(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.w0 = false;
        this.v0 = false;
        LinearLayout j = mk9.j(context, 1);
        this.O = j;
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(45.0f));
        j.addView(df0Var, dve.t(90, 90, 49, 0, 29, 0, 0));
        df0Var.g(chat, new rc0(chat));
        TextView textView = new TextView(context);
        um8.v(textView, 1, 18.0f);
        asb.X(textView, brb.j5, null);
        textView.setGravity(1);
        TextView m = um8.m(j, textView, dve.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        asb.X(m, brb.r5, null);
        m.setGravity(1);
        j.addView(m, dve.t(-2, -2, 49, 30, 8, 30, 0));
        be2 h1 = ye7.t1(k5.a(this.a).a).h1(chat.id, false, null);
        if (h1 != null) {
            if (TextUtils.isEmpty(h1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(h1.b.title);
            }
            int i = h1.b.participants_count;
            if (i == 0) {
                m.setText(nd6.M0(2131747885, null));
            } else {
                m.setText(nd6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(nd6.M0(2131747885, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(sqb.f(brb.Fi, 4.0f));
        frameLayout.addView(view, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        te4.w(textView2, brb.Ji, null, 1, 14.0f);
        frameLayout.addView(textView2, dve.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (de2.W(chat)) {
            frameLayout.setText(nd6.M0(2131743095, null));
        } else {
            frameLayout.setText(nd6.M0(2131742985, null));
        }
        view.setOnClickListener(new fc5(this, (byte) 14));
        j.addView((View) frameLayout, dve.t(-1, 50, 51, 0, 30, 0, 0));
    }

    public abstract void E0();

    @Override
    public final void H() {
        super.H();
        if (this.l1) {
            E0();
        }
    }
}
