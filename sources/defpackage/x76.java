package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class x76 extends jz0 {
    public boolean k1;

    public x76(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout k = le9.k(context, 1);
        this.Q = k;
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(45.0f));
        k.addView(xf0Var, zdf.t(90, 90, 49, 0, 29, 0, 0));
        xf0Var.g(chat, new ld0(chat));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 18.0f);
        m7c.X(textView, j6c.d5, null);
        textView.setGravity(1);
        TextView m = wz8.m(k, textView, zdf.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        m7c.X(m, j6c.l5, null);
        m.setGravity(1);
        k.addView(m, zdf.t(-2, -2, 49, 30, 8, 30, 0));
        bg2 g1 = ep7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(on6.M0(2131747796, null));
            } else {
                m.setText(on6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(on6.M0(2131747796, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(b6c.f(j6c.xi, 4.0f));
        frameLayout.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        nk4.w(textView2, j6c.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, zdf.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (dg2.W(chat)) {
            frameLayout.setText(on6.M0(2131742993, null));
        } else {
            frameLayout.setText(on6.M0(2131742883, null));
        }
        view.setOnClickListener(new ck5(this, (byte) 17));
        k.addView((View) frameLayout, zdf.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void C() {
        super.C();
        if (this.k1) {
            x0();
        }
    }

    public abstract void x0();
}
