package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ya8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final r25 e;
    public final lf0 f;
    public final v25 h;
    public TLRPC.Document n;

    public ya8(ewb ewbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r25 r25Var = new r25(frameLayout, ewbVar, false);
        this.e = r25Var;
        frameLayout.setBackground(r25Var);
        addView(frameLayout, b1f.e(-1, -1, 119));
        n7f.b(frameLayout, 0.025f, 1.25f);
        lf0 lf0Var = new lf0(context);
        this.f = lf0Var;
        frameLayout.addView(lf0Var, b1f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            v25 v25Var = new v25(context);
            this.h = v25Var;
            addView(v25Var, b1f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = am.M(4.0f);
            i2 = am.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        r25 r25Var = this.e;
        r25Var.e(stargiftattributebackdrop);
        r25Var.f(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.g(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        lf0 lf0Var = this.f;
        if (z2) {
            lf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        lf0Var.animate().cancel();
        lf0Var.setScaleX(f);
        lf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        lf0 lf0Var = this.f;
        if (document == null) {
            lf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = gf4.x(document.thumbs, am.M(100.0f), false, null, false);
            lf0Var.k(vs5.b(document), "100_100", vs5.c(x, document), "100_100", ur3.f(document, jwb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
