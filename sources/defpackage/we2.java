package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class we2 extends FrameLayout implements otb {
    public final rtb a;
    public final ImageView b;
    public final tra c;
    public final tra d;
    public final tra e;
    public final ve2 f;
    public boolean h;
    public boolean n;

    public we2(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.e(52, 46, 51));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(14);
        traVar.setTypeface(ol.o());
        addView(traVar, sye.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        tra traVar2 = new tra(context);
        this.d = traVar2;
        traVar2.setTextSize(14);
        ds7.i(traVar2);
        addView(traVar2, sye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        tra traVar3 = new tra(context);
        this.e = traVar3;
        traVar3.setTextSize(14);
        traVar3.l(of6.M0(2131743911, null), false);
        traVar3.setAlpha(0.0f);
        addView(traVar3, sye.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ve2 ve2Var = new ve2(this, context, new eva());
        this.f = ve2Var;
        ve2Var.setRoundRadius(ol.M(6.0f));
        addView(ve2Var, sye.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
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
        rtb rtbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, rtbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(wtb.v0(wtb.nf, rtbVar));
        int i2 = wtb.Ol;
        int v0 = wtb.v0(i2, rtbVar);
        tra traVar = this.d;
        traVar.setTextColor(v0);
        traVar.setLinkTextColor(wtb.v0(wtb.Xc, rtbVar));
        this.e.setTextColor(wtb.v0(i2, rtbVar));
    }
}
