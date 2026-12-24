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
public final class yn2 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        float f;
        zn2 zn2Var = (zn2) view;
        boolean z3 = false;
        if (ykcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        zn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ykcVar.H;
        TextView textView = zn2Var.d;
        TextView textView2 = zn2Var.c;
        mf0 mf0Var = zn2Var.b;
        gu5 gu5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(wi6.M0(2131742647, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = zn2.b(nftitem, "Model");
        String b3 = zn2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(wi6.V(null, null, 2131742645, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        gu5 c = zn2.c(nftitem, !zn2Var.f);
        int u0 = p0c.u0(p0c.s6, zn2Var.a);
        Drawable mutate = zn2Var.getContext().getResources().getDrawable(2131232875).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (zn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Z = p0c.Z(bm.M(f), p0c.p1(0.1f, u0));
        jp2 jp2Var = new jp2(Z, mutate);
        zn2Var.h = mutate;
        zn2Var.n = Z;
        zn2Var.r = u0;
        if (c != null) {
            if (zn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    gu5Var = zn2.c(nftitem, true);
                }
                mf0Var.a.X(c, "160_160", gu5Var, "100_100", jp2Var, 0L, null, nftitem, 0);
                mf0Var.f();
            } else {
                mf0Var.n(c, "46_46", jp2Var, nftitem);
            }
        } else {
            mf0Var.setImageDrawable(jp2Var);
        }
        if (z && !zn2Var.f) {
            z3 = true;
        }
        zn2Var.e = z3;
        zn2Var.updateColors();
        zn2Var.invalidate();
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (e(ykcVar, ykcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ykcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) ykcVar2.H;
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
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new zn2(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ykcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) ykcVar2.H;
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
