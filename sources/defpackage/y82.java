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
public final class y82 implements iic {
    public final byte a = 0;
    public final boolean[] b;
    public final a61 c;
    public final boolean d;
    public final rtb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public y82(String str, String[] strArr, ImageView imageView, rtb rtbVar, boolean z, int[] iArr, a61 a61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = rtbVar;
        this.d = z;
        this.i = iArr;
        this.c = a61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        rtb rtbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        a61 a61Var = this.c;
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
                        uub.s(imageView, wtb.q7, rtbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            ol.B3(i2, imageView, null);
                        }
                    } else {
                        uub.s(imageView, wtb.G6, rtbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    a61Var.setEnabled(!bool.booleanValue());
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
                n85 n85Var = (n85) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                uo7 uo7Var = (uo7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !n85Var.m && !n85Var.n) {
                    boolean z2 = n85Var.p;
                    zArr2[0] = z2;
                    a61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = of6.V(null, null, 2131742756, r);
                            } else {
                                V = of6.V(null, null, 2131742755, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = of6.M0(2131742544, null);
                        r85.m("preview", str);
                    }
                    b41.d0(str, uo7Var.E, rtbVar);
                    return;
                }
                return;
        }
    }

    public y82(boolean[] zArr, n85 n85Var, boolean[] zArr2, a61 a61Var, boolean z, c cVar, TextView textView, uo7 uo7Var, rtb rtbVar) {
        this.b = zArr;
        this.f = n85Var;
        this.g = zArr2;
        this.c = a61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = uo7Var;
        this.e = rtbVar;
    }
}
