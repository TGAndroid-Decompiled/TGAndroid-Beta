package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class we2 extends FrameLayout implements ptb {
    public final stb a;
    public final ImageView b;
    public final ura c;
    public final ura d;
    public final ura e;
    public final ve2 f;
    public boolean h;
    public boolean n;

    public we2(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tye.e(52, 46, 51));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTypeface(ol.o());
        addView(uraVar, tye.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextSize(14);
        es7.i(uraVar2);
        addView(uraVar2, tye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ura uraVar3 = new ura(context);
        this.e = uraVar3;
        uraVar3.setTextSize(14);
        uraVar3.l(pf6.M0(2131743911, null), false);
        uraVar3.setAlpha(0.0f);
        addView(uraVar3, tye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ve2 ve2Var = new ve2(this, context, new fva());
        this.f = ve2Var;
        ve2Var.setRoundRadius(ol.M(6.0f));
        addView(ve2Var, tye.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.lf));
        hashSet.add(Integer.valueOf(xtb.nf));
        hashSet.add(Integer.valueOf(xtb.Ol));
        hashSet.add(Integer.valueOf(xtb.Xc));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.n) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        int i = xtb.lf;
        stb stbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(xtb.v0(i, stbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(xtb.v0(xtb.nf, stbVar));
        int i2 = xtb.Ol;
        int v0 = xtb.v0(i2, stbVar);
        ura uraVar = this.d;
        uraVar.setTextColor(v0);
        uraVar.setLinkTextColor(xtb.v0(xtb.Xc, stbVar));
        this.e.setTextColor(xtb.v0(i2, stbVar));
    }
}
