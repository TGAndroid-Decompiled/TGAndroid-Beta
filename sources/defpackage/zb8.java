package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zb8 extends FrameLayout {
    public long a;
    public rpc b;
    public xpc c;
    public final FrameLayout d;
    public final m45 e;
    public final cg0 f;
    public final q45 h;
    public TLRPC.Document n;

    public zb8(wie wieVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        m45 m45Var = new m45(wieVar, frameLayout, false);
        this.e = m45Var;
        frameLayout.setBackground(m45Var);
        addView(frameLayout, nqh.e(-1, -1, 119));
        cxh.b(frameLayout, 0.025f, 1.25f);
        cg0 cg0Var = new cg0(context);
        this.f = cg0Var;
        frameLayout.addView(cg0Var, nqh.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            q45 q45Var = new q45(context);
            this.h = q45Var;
            addView(q45Var, nqh.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = nm.M(4.0f);
            i2 = nm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
        this.c = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
        rpc rpcVar = this.b;
        m45 m45Var = this.e;
        m45Var.d(rpcVar);
        m45Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        cg0 cg0Var = this.f;
        if (z2) {
            cg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        cg0Var.animate().cancel();
        cg0Var.setScaleX(f);
        cg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        cg0 cg0Var = this.f;
        if (document == null) {
            cg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(100.0f), false, null, false);
            cg0Var.k(yt5.b(document), "100_100", yt5.c(y, document), "100_100", at3.f(document, aje.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
