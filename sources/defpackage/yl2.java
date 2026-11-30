package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_wallet;
public final class yl2 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        float f;
        zl2 zl2Var = (zl2) view;
        boolean z3 = false;
        if (accVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        zl2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) accVar.H;
        TextView textView = zl2Var.d;
        TextView textView2 = zl2Var.c;
        de0 de0Var = zl2Var.b;
        mp5 mp5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(xd6.M0(2131742819, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = zl2.b(nftitem, "Model");
        String b3 = zl2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(xd6.V(null, null, 2131742817, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        mp5 c = zl2.c(nftitem, !zl2Var.f);
        int v0 = xrb.v0(xrb.y6, zl2Var.a);
        Drawable mutate = zl2Var.getContext().getResources().getDrawable(2131232863).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (zl2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = xrb.b0(hl.M(f), xrb.p1(0.1f, v0));
        jn2 jn2Var = new jn2(b0, mutate);
        zl2Var.h = mutate;
        zl2Var.n = b0;
        zl2Var.r = v0;
        if (c != null) {
            if (zl2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    mp5Var = zl2.c(nftitem, true);
                }
                de0Var.a.Z(c, "160_160", mp5Var, "100_100", jn2Var, 0L, null, nftitem, 0);
                de0Var.f();
            } else {
                de0Var.n(c, "46_46", jn2Var, nftitem);
            }
        } else {
            de0Var.setImageDrawable(jn2Var);
        }
        if (z && !zl2Var.f) {
            z3 = true;
        }
        zl2Var.e = z3;
        zl2Var.updateColors();
        zl2Var.invalidate();
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (e(accVar, accVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) accVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) accVar2.H;
            if (nftitem != nftitem2) {
                if (nftitem == null || nftitem2 == null || !Objects.equals(nftitem.name, nftitem2.name) || !Objects.equals(nftitem.image, nftitem2.image) || !Objects.equals(nftitem.image_small, nftitem2.image_small) || !Objects.equals(nftitem.description, nftitem2.description) || !Objects.equals(nftitem.attributes, nftitem2.attributes) || !Objects.equals(nftitem.extra, nftitem2.extra)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new zl2(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) accVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) accVar2.H;
        if (nftitem != null && nftitem2 != null) {
            return TextUtils.equals(nftitem.address, nftitem2.address);
        }
        if (nftitem == nftitem2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
