package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class xj9 implements Runnable {
    public final byte a;
    public final cp9 b;

    public xj9(cp9 cp9Var, byte b) {
        this.a = b;
        this.b = cp9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                cp9 cp9Var = this.b;
                cp9Var.H = null;
                ml0 ml0Var = cp9Var.y;
                if (ml0Var != null) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = cp9Var.f.getText().toString();
                        if (!obj.equals(cp9Var.I)) {
                            ml0 ml0Var2 = cp9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) ml0Var2.b).language;
                            int i = cp9Var.J + 1;
                            cp9Var.J = i;
                            fq2 fq2Var = new fq2(cp9Var, i, ml0Var2, obj, (byte) 6);
                            kp8 kp8Var = tl2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = kp8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                tl2.a.d(spannableString.toString(), b, new t82(spannableString, fq2Var, (byte) 8));
                                return;
                            } else {
                                hm.c3(new hb2(fq2Var, spannableString, (byte) 21));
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
