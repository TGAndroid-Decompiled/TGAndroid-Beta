package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class xt8 extends ImageView {
    public static final int r = 0;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public m2d e;
    public final m93 f;
    public ValueAnimator h;
    public final PhotoViewer n;

    public xt8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.n = photoViewer;
        this.a = 0;
        this.b = false;
        this.c = false;
        this.d = false;
        this.f = m93.i;
        setAlpha(0.0f);
    }

    public final void a() {
        PhotoViewer photoViewer = this.n;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null && m2dVar.U() != -9223372036854775807L) {
            long max = Math.max(0L, photoViewer.J2.U() - photoViewer.J2.S());
            float max2 = 1.0f - Math.max(Math.min(((float) max) / 250.0f, 1.0f), 0.0f);
            if (max2 <= 0.0f) {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.h = null;
                }
                setAlpha(0.0f);
                return;
            }
            boolean c0 = photoViewer.J2.c0();
            ValueAnimator valueAnimator2 = this.h;
            if (c0) {
                if (valueAnimator2 == null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 1.0f);
                    this.h = ofFloat;
                    ofFloat.addUpdateListener(new bm6(this, (byte) 20));
                    this.h.setDuration(max);
                    this.h.setInterpolator(this.f);
                    this.h.start();
                    setAlpha(max2);
                    return;
                }
                return;
            }
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.h = null;
            }
            setAlpha(max2);
            return;
        }
        ValueAnimator valueAnimator3 = this.h;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.h = null;
        }
        setAlpha(0.0f);
    }
}
