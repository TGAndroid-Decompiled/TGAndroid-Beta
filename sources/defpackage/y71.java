package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y71 extends u71 {
    public final ArrayList f;
    public final i81 h;

    public y71(i81 i81Var) {
        super(0);
        this.h = i81Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        i81 i81Var = this.h;
        if (i81Var.h != null) {
            for (int i = 0; i < i81Var.h.b.size(); i++) {
                ?? jaVar = new ja(1, true);
                jaVar.c = (f71) i81Var.h.b.get(i);
                arrayList2.add(jaVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (vc9Var.f == 1) {
            k71 k71Var = (k71) vc9Var.a;
            ArrayList arrayList = this.e;
            f71 f71Var = ((b81) arrayList.get(i)).c;
            i81 i81Var = this.h;
            TLObject b2 = i81Var.e.getMessagesController().b2(f71Var.a);
            f71 f71Var2 = k71Var.a;
            if (f71Var2 != null && f71Var2.a == f71Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (f71Var.a == Long.MAX_VALUE) {
                G = ue6.M0(2131752620, null);
                k71Var.getImageView().getAvatarDrawable().f(14);
                k71Var.getImageView().g(null, k71Var.getImageView().getAvatarDrawable());
            } else {
                ne0 imageView = k71Var.getImageView();
                if (imageView != null) {
                    G = bh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2);
                } else {
                    G = bh3.G(null, null, b2);
                }
            }
            k71Var.a = f71Var;
            ne0 imageView2 = k71Var.getImageView();
            if ((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(gl.M(f));
            String j0 = gl.j0(f71Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = k71Var.c;
            textView.setText(yw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            hn hnVar = k71Var.d;
            hnVar.c(j0, false, true);
            hnVar.setVisibility(0);
            k71Var.f = z2;
            k71Var.setWillNotDraw(!z2);
            k71Var.requestLayout();
            boolean contains = i81Var.h.l.contains(Long.valueOf(f71Var.a));
            if (k71Var.n == null) {
                if (!contains) {
                    return;
                }
                qh2 qh2Var = new qh2(21, k71Var.b, k71Var.getContext());
                k71Var.n = qh2Var;
                qh2Var.b(-1, zsb.d6, zsb.k7);
                k71Var.n.setDrawUnchecked(false);
                int i2 = 3;
                k71Var.n.setDrawBackgroundAsArc(3);
                qh2 qh2Var2 = k71Var.n;
                if (ue6.a0) {
                    i2 = 5;
                }
                k71Var.addView(qh2Var2, rxe.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            k71Var.n.a(contains, z);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        k71 k71Var = null;
        if (i == 1) {
            k71Var = new k71(this.h.getContext(), null);
        }
        return new vc9(k71Var);
    }
}
