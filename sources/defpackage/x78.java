package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x78 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final d05 e;
    public final ne0 f;
    public final h05 h;
    public TLRPC.Document n;

    public x78(atb atbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        d05 d05Var = new d05(frameLayout, atbVar, false);
        this.e = d05Var;
        frameLayout.setBackground(d05Var);
        addView(frameLayout, vxe.e(-1, -1, 119));
        g4f.b(frameLayout, 0.025f, 1.25f);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        frameLayout.addView(ne0Var, vxe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            h05 h05Var = new h05(context);
            this.h = h05Var;
            addView(h05Var, vxe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
            return;
        }
        this.h = null;
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        boolean z = true;
        if (i % 3 != 1) {
            z = false;
        }
        if (z) {
            i3 = gl.M(4.0f);
            i2 = gl.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        d05 d05Var = this.e;
        d05Var.d(stargiftattributebackdrop);
        d05Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        ne0 ne0Var = this.f;
        if (z2) {
            ne0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        ne0Var.animate().cancel();
        ne0Var.setScaleX(f);
        ne0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        ne0 ne0Var = this.f;
        if (document == null) {
            ne0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(100.0f), false, null, false);
            ne0Var.k(iq5.b(document), "100_100", iq5.c(x, document), "100_100", rq3.f(document, etb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
