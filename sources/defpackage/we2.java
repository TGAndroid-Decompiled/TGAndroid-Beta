package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class we2 extends FrameLayout implements evb {
    public final hvb a;
    public final ImageView b;
    public final gta c;
    public final gta d;
    public final gta e;
    public final ve2 f;
    public boolean h;
    public boolean n;

    public we2(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.e(52, 46, 51));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        gtaVar.setTextSize(14);
        gtaVar.setTypeface(pl.o());
        addView(gtaVar, j0f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        gta gtaVar2 = new gta(context);
        this.d = gtaVar2;
        gtaVar2.setTextSize(14);
        rt7.i(gtaVar2);
        addView(gtaVar2, j0f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        gta gtaVar3 = new gta(context);
        this.e = gtaVar3;
        gtaVar3.setTextSize(14);
        gtaVar3.l(ag6.M0(2131743866, null), false);
        gtaVar3.setAlpha(0.0f);
        addView(gtaVar3, j0f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ve2 ve2Var = new ve2(this, context, new swa());
        this.f = ve2Var;
        ve2Var.setRoundRadius(pl.M(6.0f));
        addView(ve2Var, j0f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.lf));
        hashSet.add(Integer.valueOf(lvb.nf));
        hashSet.add(Integer.valueOf(lvb.Ol));
        hashSet.add(Integer.valueOf(lvb.Xc));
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
        int i = lvb.lf;
        hvb hvbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(lvb.v0(i, hvbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(lvb.v0(lvb.nf, hvbVar));
        int i2 = lvb.Ol;
        int v0 = lvb.v0(i2, hvbVar);
        gta gtaVar = this.d;
        gtaVar.setTextColor(v0);
        gtaVar.setLinkTextColor(lvb.v0(lvb.Xc, hvbVar));
        this.e.setTextColor(lvb.v0(i2, hvbVar));
    }
}
