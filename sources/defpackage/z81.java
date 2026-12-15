package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z81 extends u81 {
    public final ArrayList f;
    public final j91 h;

    public z81(j91 j91Var) {
        super(0);
        this.h = j91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        j91 j91Var = this.h;
        if (j91Var.h != null) {
            for (int i = 0; i < j91Var.h.b.size(); i++) {
                ?? naVar = new na(1, true);
                naVar.c = (f81) j91Var.h.b.get(i);
                arrayList2.add(naVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (fh9Var.f == 1) {
            k81 k81Var = (k81) fh9Var.a;
            ArrayList arrayList = this.e;
            f81 f81Var = ((c91) arrayList.get(i)).c;
            j91 j91Var = this.h;
            TLObject b2 = j91Var.e.getMessagesController().b2(f81Var.a);
            f81 f81Var2 = k81Var.a;
            if (f81Var2 != null && f81Var2.a == f81Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (f81Var.a == Long.MAX_VALUE) {
                G = ii6.M0(2131752622, null);
                k81Var.getImageView().getAvatarDrawable().f(14);
                k81Var.getImageView().g(null, k81Var.getImageView().getAvatarDrawable());
            } else {
                mf0 imageView = k81Var.getImageView();
                if (imageView != null) {
                    G = si3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2);
                } else {
                    G = si3.G(null, null, b2);
                }
            }
            k81Var.a = f81Var;
            mf0 imageView2 = k81Var.getImageView();
            if ((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(bm.M(f));
            String j0 = bm.j0(f81Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = k81Var.c;
            textView.setText(ry3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            jo joVar = k81Var.d;
            joVar.c(j0, false, true);
            joVar.setVisibility(0);
            k81Var.f = z2;
            k81Var.setWillNotDraw(!z2);
            k81Var.requestLayout();
            boolean contains = j91Var.h.l.contains(Long.valueOf(f81Var.a));
            if (k81Var.n == null) {
                if (!contains) {
                    return;
                }
                yi2 yi2Var = new yi2(21, k81Var.b, k81Var.getContext());
                k81Var.n = yi2Var;
                yi2Var.b(-1, eyb.X5, eyb.e7);
                k81Var.n.setDrawUnchecked(false);
                int i2 = 3;
                k81Var.n.setDrawBackgroundAsArc(3);
                yi2 yi2Var2 = k81Var.n;
                if (ii6.a0) {
                    i2 = 5;
                }
                k81Var.addView(yi2Var2, j3f.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            k81Var.n.a(contains, z);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        k81 k81Var = null;
        if (i == 1) {
            k81Var = new k81(this.h.getContext(), null);
        }
        return new fh9(k81Var);
    }
}
