package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class z10 extends c20 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public z10(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                pn6 pn6Var = new pn6((Activity) context);
                vsb.X(pn6Var, xrb.Fj, ((i20) callback).J0);
                pn6Var.setTextSize(1, 17.0f);
                pn6Var.setTypeface(hl.o());
                pn6Var.setEllipsize(TextUtils.TruncateAt.END);
                pn6Var.setSingleLine(true);
                return pn6Var;
            case 1:
                pn6 pn6Var2 = new pn6((Activity) context);
                i20 i20Var = (i20) callback;
                vsb.X(pn6Var2, xrb.Jj, i20Var.J0);
                pn6Var2.setTextSize(1, 13.0f);
                pn6Var2.setEllipsize(TextUtils.TruncateAt.END);
                pn6Var2.setSingleLine(true);
                pn6Var2.setPadding(hl.M(6.0f), 0, hl.M(6.0f), hl.M(1.0f));
                int i = xrb.i6;
                hf0 Y = xrb.Y(xrb.v0(i, i20Var.J0), hl.M(4.0f), hl.M(4.0f));
                rsb M = vsb.M(i);
                trb trbVar = i20Var.J0;
                pn6Var2.setBackground(Y);
                vsb.j(pn6Var2, Y, null, M, trbVar);
                pn6Var2.setOnClickListener(new t(this, pn6Var2, (byte) 21));
                return pn6Var2;
            default:
                pn6 pn6Var3 = new pn6(context);
                vsb.X(pn6Var3, xrb.Jj, ((m2a) callback).O);
                pn6Var3.setTextSize(1, 12.0f);
                pn6Var3.setEllipsize(TextUtils.TruncateAt.END);
                pn6Var3.setSingleLine(true);
                pn6Var3.setPadding(hl.M(0.0f), 0, hl.M(0.0f), hl.M(0.0f));
                return pn6Var3;
        }
    }
}
