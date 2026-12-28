package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x14 extends View {
    public nn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        nn nnVar = this.a;
        if (nnVar != null) {
            TLRPC.Document document = nnVar.document;
            if (document == null) {
                return cn.e(b6f.w0, nnVar.getDocumentId());
            }
            return document;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.b) != null) {
                valueAnimator.removeAllListeners();
                this.b.cancel();
            }
            if (!z) {
                float f = this.c;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.b = ofFloat;
                    ofFloat.addUpdateListener(new ht1(this, (byte) 24));
                    this.b.addListener(new ch2(this, (byte) 20));
                    h50.p(5.0f, this.b);
                    this.b.setDuration(350L);
                    this.b.start();
                }
            }
        }
    }
}
