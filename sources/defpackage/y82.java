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
public final class y82 implements w7f {
    public final byte a = 0;
    public final boolean[] b;
    public final v61 c;
    public final boolean d;
    public final wie e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public y82(String str, String[] strArr, ImageView imageView, wie wieVar, boolean z, int[] iArr, v61 v61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = wieVar;
        this.d = z;
        this.i = iArr;
        this.c = v61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        wie wieVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        v61 v61Var = this.c;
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
                        cke.s(imageView, aje.k7, wieVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            nm.F3(i2, imageView, null);
                        }
                    } else {
                        cke.s(imageView, aje.A6, wieVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    v61Var.setEnabled(!bool.booleanValue());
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
                pc5 pc5Var = (pc5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                or7 or7Var = (or7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !pc5Var.m && !pc5Var.n) {
                    boolean z2 = pc5Var.p;
                    zArr2[0] = z2;
                    v61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                            CharSequence s = cVar.s(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(s)) {
                                V = ki6.V(null, null, 2131742562, t);
                            } else {
                                V = ki6.V(null, null, 2131742561, t, s);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = ki6.M0(2131742346, null);
                        sc5.m("preview", str);
                    }
                    u41.d0(str, or7Var.H, wieVar);
                    return;
                }
                return;
        }
    }

    public y82(boolean[] zArr, pc5 pc5Var, boolean[] zArr2, v61 v61Var, boolean z, c cVar, TextView textView, or7 or7Var, wie wieVar) {
        this.b = zArr;
        this.f = pc5Var;
        this.g = zArr2;
        this.c = v61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = or7Var;
        this.e = wieVar;
    }
}
