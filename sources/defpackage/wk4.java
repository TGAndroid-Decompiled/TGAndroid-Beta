package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wk4 extends FrameLayout implements kvb {
    public final nvb a;
    public final gf0 b;
    public final TextView c;
    public uo2 d;
    public xk4 e;

    public wk4(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        addView(gf0Var, n0f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, n0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(xk4 xk4Var) {
        this.e = xk4Var;
        gf0 gf0Var = this.b;
        gf0Var.getImageReceiver().f();
        byte b = xk4Var.d;
        String str = xk4Var.c;
        TextView textView = this.c;
        nvb nvbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            uo2 M = svb.M(ul.M(32.0f), 2131230998);
            this.d = M;
            int M2 = ul.M(16.0f);
            int M3 = ul.M(16.0f);
            M.e = M2;
            M.f = M3;
            svb.B1(this.d, svb.w0(svb.Di, nvbVar), false);
            svb.B1(this.d, svb.w0(svb.Hi, nvbVar), true);
            gf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        uo2 M4 = svb.M(ul.M(32.0f), xk4Var.a);
        this.d = M4;
        int i = svb.Di;
        svb.B1(M4, svb.w0(i, nvbVar), false);
        uo2 uo2Var = this.d;
        int i2 = svb.Hi;
        svb.B1(uo2Var, svb.w0(i2, nvbVar), true);
        if (xk4Var.d == 4) {
            TLObject tLObject = xk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (uic.h(uic.t0).f().id == user.id) {
                    uo2 M5 = svb.M(ul.M(32.0f), 2131231005);
                    int M6 = ul.M(16.0f);
                    int M7 = ul.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    svb.B1(M5, svb.w0(i, nvbVar), false);
                    svb.B1(M5, svb.w0(i2, nvbVar), true);
                    gf0Var.setImageDrawable(M5);
                } else {
                    gf0Var.getImageReceiver().q0(ul.M(16.0f));
                    gf0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                if (se2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(ul.M(f));
                gf0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            gf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        xk4 xk4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        nvb nvbVar = this.a;
        if (z) {
            svb.C1(svb.w0(svb.Ri, nvbVar), getBackground());
            invalidate();
        } else {
            setBackground(svb.b0(ul.M(28.0f), svb.w0(svb.Ri, nvbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(svb.w0(svb.G6, nvbVar));
        }
        uo2 uo2Var = this.d;
        if (uo2Var != null && (xk4Var = this.e) != null) {
            if (xk4Var.d == 7) {
                svb.B1(uo2Var, svb.w0(svb.Di, nvbVar), false);
                svb.B1(this.d, svb.w0(svb.Hi, nvbVar), true);
                return;
            }
            svb.B1(uo2Var, svb.w0(svb.Di, nvbVar), false);
            svb.B1(this.d, svb.w0(svb.Hi, nvbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
