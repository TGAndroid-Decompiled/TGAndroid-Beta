package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class xe2 extends FrameLayout implements ptb {
    public final stb a;
    public final ImageView b;
    public final ura c;
    public final ura d;
    public final ura e;
    public final we2 f;
    public boolean h;
    public boolean n;

    public xe2(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.e(52, 46, 51));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTypeface(pl.o());
        addView(uraVar, sye.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextSize(14);
        es7.i(uraVar2);
        addView(uraVar2, sye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ura uraVar3 = new ura(context);
        this.e = uraVar3;
        uraVar3.setTextSize(14);
        uraVar3.l(qf6.M0(2131743909, null), false);
        uraVar3.setAlpha(0.0f);
        addView(uraVar3, sye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        we2 we2Var = new we2(this, context, new fva());
        this.f = we2Var;
        we2Var.setRoundRadius(pl.M(6.0f));
        addView(we2Var, sye.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.lf));
        hashSet.add(Integer.valueOf(wtb.nf));
        hashSet.add(Integer.valueOf(wtb.Ol));
        hashSet.add(Integer.valueOf(wtb.Xc));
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
        int i = wtb.lf;
        stb stbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, stbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(wtb.v0(wtb.nf, stbVar));
        int i2 = wtb.Ol;
        int v0 = wtb.v0(i2, stbVar);
        ura uraVar = this.d;
        uraVar.setTextColor(v0);
        uraVar.setLinkTextColor(wtb.v0(wtb.Xc, stbVar));
        this.e.setTextColor(wtb.v0(i2, stbVar));
    }
}
