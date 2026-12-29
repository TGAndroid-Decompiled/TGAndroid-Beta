package defpackage;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z82 implements nbf {
    public final byte a = 0;
    public final boolean[] b;
    public final w61 c;
    public final boolean d;
    public final ule e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public z82(String str, String[] strArr, ImageView imageView, ule uleVar, boolean z, int[] iArr, w61 w61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = uleVar;
        this.d = z;
        this.i = iArr;
        this.c = w61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        ule uleVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        w61 w61Var = this.c;
        Object obj5 = this.g;
        Object obj6 = this.f;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj4;
                int[] iArr = (int[]) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) callback;
                Bitmap bitmap = (Bitmap) obj;
                Boolean bool = (Boolean) obj2;
                if (TextUtils.equals((String) obj6, ((String[]) obj5)[0])) {
                    if (bool.booleanValue()) {
                        ane.s(imageView, yle.k7, uleVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            nm.F3(i2, imageView, null);
                        }
                    } else {
                        ane.s(imageView, yle.A6, uleVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    w61Var.setEnabled(!bool.booleanValue());
                    if (bitmap != null) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    horizontalScrollView.setVisibility(i);
                    zArr[0] = bool.booleanValue();
                    return;
                }
                return;
            default:
                rc5 rc5Var = (rc5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                ts7 ts7Var = (ts7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !rc5Var.m && !rc5Var.n) {
                    boolean z2 = rc5Var.p;
                    zArr2[0] = z2;
                    w61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                            CharSequence s = cVar.s(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(s)) {
                                V = fj6.V(null, null, 2131742527, t);
                            } else {
                                V = fj6.V(null, null, 2131742526, t, s);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = fj6.M0(2131742311, null);
                        uc5.m("preview", str);
                    }
                    v41.d0(str, ts7Var.H, uleVar);
                    return;
                }
                return;
        }
    }

    public z82(boolean[] zArr, rc5 rc5Var, boolean[] zArr2, w61 w61Var, boolean z, c cVar, TextView textView, ts7 ts7Var, ule uleVar) {
        this.b = zArr;
        this.f = rc5Var;
        this.g = zArr2;
        this.c = w61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = ts7Var;
        this.e = uleVar;
    }
}
