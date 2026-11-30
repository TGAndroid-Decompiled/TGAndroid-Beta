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
public final class xl2 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        float f;
        yl2 yl2Var = (yl2) view;
        boolean z3 = false;
        if (tacVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        yl2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) tacVar.H;
        TextView textView = yl2Var.d;
        TextView textView2 = yl2Var.c;
        de0 de0Var = yl2Var.b;
        io5 io5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(sc6.M0(2131742819, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = yl2.b(nftitem, "Model");
        String b3 = yl2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(sc6.V(null, null, 2131742817, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        io5 c = yl2.c(nftitem, !yl2Var.f);
        int v0 = pqb.v0(pqb.y6, yl2Var.a);
        Drawable mutate = yl2Var.getContext().getResources().getDrawable(2131232863).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (yl2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = pqb.b0(gl.M(f), pqb.p1(0.1f, v0));
        in2 in2Var = new in2(b0, mutate);
        yl2Var.h = mutate;
        yl2Var.n = b0;
        yl2Var.r = v0;
        if (c != null) {
            if (yl2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    io5Var = yl2.c(nftitem, true);
                }
                de0Var.a.Z(c, "160_160", io5Var, "100_100", in2Var, 0L, null, nftitem, 0);
                de0Var.f();
            } else {
                de0Var.n(c, "46_46", in2Var, nftitem);
            }
        } else {
            de0Var.setImageDrawable(in2Var);
        }
        if (z && !yl2Var.f) {
            z3 = true;
        }
        yl2Var.e = z3;
        yl2Var.updateColors();
        yl2Var.invalidate();
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (e(tacVar, tacVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) tacVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) tacVar2.H;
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
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new yl2(context, kqbVar);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) tacVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) tacVar2.H;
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
