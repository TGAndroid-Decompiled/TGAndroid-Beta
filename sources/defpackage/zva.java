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
public final class zva extends FrameLayout {
    public final de0 a;
    public final ewa b;
    public final hn c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public zva(Context context) {
        super(context);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(13.0f));
        addView(de0Var, que.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        ewa ewaVar = new ewa(context);
        this.b = ewaVar;
        ewaVar.e = gl.M(18.0f);
        ewaVar.a.setStrokeWidth(gl.M(3.0f));
        addView(ewaVar, que.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.c = hnVar;
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(12.0f));
        hnVar.setTextColor(-1);
        addView(hnVar, que.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        g1f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        de0 de0Var = this.a;
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            de0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(gl.M(26.0f), gl.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(gl.M(26.0f));
            shapeDrawable.setIntrinsicHeight(gl.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            de0Var.setImageDrawable(shapeDrawable);
            return;
        }
        de0Var.setAlpha(1.0f);
        de0Var.setImageDrawable(pqb.K(gl.M(26.0f), pqb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        de0 de0Var = this.a;
        if (stargiftattributepattern == null) {
            de0Var.setAlpha(0.25f);
            de0Var.setScaleX(0.75f);
            de0Var.setScaleY(0.75f);
            de0Var.setTranslationY(0.0f);
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageResource(2131231979);
            return;
        }
        de0Var.setAlpha(1.0f);
        de0Var.setScaleX(0.95f);
        de0Var.setScaleY(0.95f);
        de0Var.setTranslationY(gl.M(2.0f));
        vl l = vl.l(pdc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        de0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        ewa ewaVar = this.b;
        ewaVar.d = f;
        if (!z) {
            ewaVar.b.e(true, f);
        }
        ewaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
