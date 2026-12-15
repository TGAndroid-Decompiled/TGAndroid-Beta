package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class wp9 implements Runnable {
    public final byte a;
    public final cv9 b;

    public wp9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                cv9 cv9Var = this.b;
                cv9Var.H = null;
                wl0 wl0Var = cv9Var.y;
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = cv9Var.f.getText().toString();
                        if (!obj.equals(cv9Var.I)) {
                            wl0 wl0Var2 = cv9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) wl0Var2.b).language;
                            int i = cv9Var.J + 1;
                            cv9Var.J = i;
                            kr2 kr2Var = new kr2(cv9Var, i, wl0Var2, obj, (byte) 6);
                            qv8 qv8Var = xm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = qv8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                xm2.a.d(spannableString.toString(), b, new l92(spannableString, kr2Var, (byte) 8));
                                return;
                            } else {
                                bm.f3(new kc2(kr2Var, spannableString, (byte) 18));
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
