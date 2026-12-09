package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stars;
public final class w1b extends FrameLayout {
    public final lf0 a;
    public final b2b b;
    public final io c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public w1b(Context context) {
        super(context);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(13.0f));
        addView(lf0Var, k1f.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        b2b b2bVar = new b2b(context);
        this.b = b2bVar;
        b2bVar.e = bm.M(18.0f);
        b2bVar.a.setStrokeWidth(bm.M(3.0f));
        addView(b2bVar, k1f.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.c = ioVar;
        ioVar.setTypeface(bm.o());
        ioVar.setGravity(17);
        ioVar.setTextSize(bm.M(12.0f));
        ioVar.setTextColor(-1);
        addView(ioVar, k1f.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        w7f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        lf0 lf0Var = this.a;
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            lf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(bm.M(26.0f), bm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(bm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(bm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            lf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        lf0Var.setAlpha(1.0f);
        lf0Var.setImageDrawable(nwb.K(bm.M(26.0f), nwb.r1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        lf0 lf0Var = this.a;
        if (stargiftattributepattern == null) {
            lf0Var.setAlpha(0.25f);
            lf0Var.setScaleX(0.75f);
            lf0Var.setScaleY(0.75f);
            lf0Var.setTranslationY(0.0f);
            lf0Var.setAnimatedEmojiDrawable(null);
            lf0Var.setImageResource(2131231981);
            return;
        }
        lf0Var.setAlpha(1.0f);
        lf0Var.setScaleX(0.95f);
        lf0Var.setScaleY(0.95f);
        lf0Var.setTranslationY(bm.M(2.0f));
        qm l = qm.l(njc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        lf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        b2b b2bVar = this.b;
        b2bVar.d = f;
        if (!z) {
            b2bVar.b.e(true, f);
        }
        b2bVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
