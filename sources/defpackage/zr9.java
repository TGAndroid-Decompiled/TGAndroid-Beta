package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class zr9 implements Runnable {
    public final byte a;
    public final dx9 b;

    public zr9(dx9 dx9Var, byte b) {
        this.a = b;
        this.b = dx9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                dx9 dx9Var = this.b;
                dx9Var.H = null;
                vl0 vl0Var = dx9Var.y;
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = dx9Var.f.getText().toString();
                        if (!obj.equals(dx9Var.I)) {
                            vl0 vl0Var2 = dx9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) vl0Var2.b).language;
                            int i = dx9Var.J + 1;
                            dx9Var.J = i;
                            ir2 ir2Var = new ir2(dx9Var, i, vl0Var2, obj, (byte) 6);
                            mx8 mx8Var = wm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = mx8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                wm2.a.e(spannableString.toString(), b, new g92(spannableString, ir2Var, (byte) 8));
                                return;
                            } else {
                                bm.g3(new jc2(ir2Var, spannableString, (byte) 18));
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
