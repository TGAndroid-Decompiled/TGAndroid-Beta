package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class zo9 implements Runnable {
    public final byte a;
    public final fu9 b;

    public zo9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                fu9 fu9Var = this.b;
                fu9Var.H = null;
                vl0 vl0Var = fu9Var.y;
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = fu9Var.f.getText().toString();
                        if (!obj.equals(fu9Var.I)) {
                            vl0 vl0Var2 = fu9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) vl0Var2.b).language;
                            int i = fu9Var.J + 1;
                            fu9Var.J = i;
                            zq2 zq2Var = new zq2(fu9Var, i, vl0Var2, obj, (byte) 6);
                            zu8 zu8Var = lm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = zu8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                lm2.a.d(spannableString.toString(), b, new n92(spannableString, zq2Var, (byte) 8));
                                return;
                            } else {
                                bm.f3(new dc2(zq2Var, spannableString, (byte) 20));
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
