package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class w20 extends z20 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public w20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                gp6 gp6Var = new gp6((Activity) context);
                vub.X(gp6Var, xtb.Fj, ((f30) callback).H0);
                gp6Var.setTextSize(1, 17.0f);
                gp6Var.setTypeface(ol.o());
                gp6Var.setEllipsize(TextUtils.TruncateAt.END);
                gp6Var.setSingleLine(true);
                return gp6Var;
            case 1:
                gp6 gp6Var2 = new gp6((Activity) context);
                f30 f30Var = (f30) callback;
                vub.X(gp6Var2, xtb.Jj, f30Var.H0);
                gp6Var2.setTextSize(1, 13.0f);
                gp6Var2.setEllipsize(TextUtils.TruncateAt.END);
                gp6Var2.setSingleLine(true);
                gp6Var2.setPadding(ol.M(6.0f), 0, ol.M(6.0f), ol.M(1.0f));
                int i = xtb.i6;
                eg0 Y = xtb.Y(xtb.v0(i, f30Var.H0), ol.M(4.0f), ol.M(4.0f));
                rub M = vub.M(i);
                stb stbVar = f30Var.H0;
                gp6Var2.setBackground(Y);
                vub.j(gp6Var2, Y, null, M, stbVar);
                gp6Var2.setOnClickListener(new t(this, gp6Var2, (byte) 21));
                return gp6Var2;
            default:
                gp6 gp6Var3 = new gp6(context);
                vub.X(gp6Var3, xtb.Jj, ((f4a) callback).O);
                gp6Var3.setTextSize(1, 12.0f);
                gp6Var3.setEllipsize(TextUtils.TruncateAt.END);
                gp6Var3.setSingleLine(true);
                gp6Var3.setPadding(ol.M(0.0f), 0, ol.M(0.0f), ol.M(0.0f));
                return gp6Var3;
        }
    }
}
