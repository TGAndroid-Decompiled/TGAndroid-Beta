package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class xl9 implements Runnable {
    public final byte a;
    public final dr9 b;

    public xl9(dr9 dr9Var, byte b) {
        this.a = b;
        this.b = dr9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                dr9 dr9Var = this.b;
                dr9Var.H = null;
                xk0 xk0Var = dr9Var.y;
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = dr9Var.f.getText().toString();
                        if (!obj.equals(dr9Var.I)) {
                            xk0 xk0Var2 = dr9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) xk0Var2.b).language;
                            int i = dr9Var.J + 1;
                            dr9Var.J = i;
                            cq2 cq2Var = new cq2(dr9Var, i, xk0Var2, obj, (byte) 6);
                            nr8 nr8Var = pl2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = nr8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                pl2.a.d(spannableString.toString(), b, new r82(spannableString, cq2Var, (byte) 8));
                                return;
                            } else {
                                gl.d3(new kb2(cq2Var, spannableString, (byte) 19));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
