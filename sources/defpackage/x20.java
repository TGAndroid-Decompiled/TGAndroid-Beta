package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class x20 extends a30 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public x20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                hp6 hp6Var = new hp6((Activity) context);
                uub.X(hp6Var, wtb.Fj, ((g30) callback).H0);
                hp6Var.setTextSize(1, 17.0f);
                hp6Var.setTypeface(pl.o());
                hp6Var.setEllipsize(TextUtils.TruncateAt.END);
                hp6Var.setSingleLine(true);
                return hp6Var;
            case 1:
                hp6 hp6Var2 = new hp6((Activity) context);
                g30 g30Var = (g30) callback;
                uub.X(hp6Var2, wtb.Jj, g30Var.H0);
                hp6Var2.setTextSize(1, 13.0f);
                hp6Var2.setEllipsize(TextUtils.TruncateAt.END);
                hp6Var2.setSingleLine(true);
                hp6Var2.setPadding(pl.M(6.0f), 0, pl.M(6.0f), pl.M(1.0f));
                int i = wtb.i6;
                fg0 Y = wtb.Y(wtb.v0(i, g30Var.H0), pl.M(4.0f), pl.M(4.0f));
                qub M = uub.M(i);
                stb stbVar = g30Var.H0;
                hp6Var2.setBackground(Y);
                uub.j(hp6Var2, Y, null, M, stbVar);
                hp6Var2.setOnClickListener(new t(this, hp6Var2, (byte) 21));
                return hp6Var2;
            default:
                hp6 hp6Var3 = new hp6(context);
                uub.X(hp6Var3, wtb.Jj, ((f4a) callback).O);
                hp6Var3.setTextSize(1, 12.0f);
                hp6Var3.setEllipsize(TextUtils.TruncateAt.END);
                hp6Var3.setSingleLine(true);
                hp6Var3.setPadding(pl.M(0.0f), 0, pl.M(0.0f), pl.M(0.0f));
                return hp6Var3;
        }
    }
}
