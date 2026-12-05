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
                rp6 rp6Var = new rp6((Activity) context);
                jwb.X(rp6Var, lvb.Fj, ((g30) callback).H0);
                rp6Var.setTextSize(1, 17.0f);
                rp6Var.setTypeface(pl.o());
                rp6Var.setEllipsize(TextUtils.TruncateAt.END);
                rp6Var.setSingleLine(true);
                return rp6Var;
            case 1:
                rp6 rp6Var2 = new rp6((Activity) context);
                g30 g30Var = (g30) callback;
                jwb.X(rp6Var2, lvb.Jj, g30Var.H0);
                rp6Var2.setTextSize(1, 13.0f);
                rp6Var2.setEllipsize(TextUtils.TruncateAt.END);
                rp6Var2.setSingleLine(true);
                rp6Var2.setPadding(pl.M(6.0f), 0, pl.M(6.0f), pl.M(1.0f));
                int i = lvb.i6;
                fg0 Y = lvb.Y(lvb.v0(i, g30Var.H0), pl.M(4.0f), pl.M(4.0f));
                fwb M = jwb.M(i);
                hvb hvbVar = g30Var.H0;
                rp6Var2.setBackground(Y);
                jwb.j(rp6Var2, Y, null, M, hvbVar);
                rp6Var2.setOnClickListener(new t(this, rp6Var2, (byte) 21));
                return rp6Var2;
            default:
                rp6 rp6Var3 = new rp6(context);
                jwb.X(rp6Var3, lvb.Jj, ((n5a) callback).O);
                rp6Var3.setTextSize(1, 12.0f);
                rp6Var3.setEllipsize(TextUtils.TruncateAt.END);
                rp6Var3.setSingleLine(true);
                rp6Var3.setPadding(pl.M(0.0f), 0, pl.M(0.0f), pl.M(0.0f));
                return rp6Var3;
        }
    }
}
