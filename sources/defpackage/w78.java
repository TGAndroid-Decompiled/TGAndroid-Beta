package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class w78 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final e05 e;
    public final ne0 f;
    public final i05 h;
    public TLRPC.Document n;

    public w78(ysb ysbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        e05 e05Var = new e05(frameLayout, ysbVar, false);
        this.e = e05Var;
        frameLayout.setBackground(e05Var);
        addView(frameLayout, uxe.e(-1, -1, 119));
        f4f.b(frameLayout, 0.025f, 1.25f);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        frameLayout.addView(ne0Var, uxe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            i05 i05Var = new i05(context);
            this.h = i05Var;
            addView(i05Var, uxe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
        this.b = (TL_stars.starGiftAttributeBackdrop) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        e05 e05Var = this.e;
        e05Var.d(stargiftattributebackdrop);
        e05Var.e(this.c);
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
            TLRPC.PhotoSize x = vd4.x(document.thumbs, gl.M(100.0f), false, null, false);
            ne0Var.k(jq5.b(document), "100_100", jq5.c(x, document), "100_100", sq3.f(document, ctb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
