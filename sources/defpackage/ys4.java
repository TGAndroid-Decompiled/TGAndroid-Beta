package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ys4 extends FrameLayout implements nb4, h0c {
    public ShapeDrawable a;
    public final k0c b;
    public final reb c;
    public final TextView d;
    public final mn0 e;

    public ys4(Context context, k0c k0cVar) {
        super(context);
        this.e = new mn0(0, this, a73.h, 380L, false);
        this.b = k0cVar;
        reb rebVar = new reb(k0cVar, context, false);
        this.c = rebVar;
        addView(rebVar, o6f.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, o6f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = p0c.Z(bm.M(10.0f), fp2.p(p0c.u0(p0c.Fl, this.b), 25));
        }
        mn0 mn0Var = this.e;
        if (mn0Var.f == z && !z2) {
            return;
        }
        mn0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            mn0 mn0Var = this.e;
            if (mn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                eu3.b(canvas, this.a, bm.V1(0.9f, 1.0f, mn0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        this.d.setText(tL_messages_stickerSet.set.short_name);
        if (!tL_messages_stickerSet.documents.isEmpty()) {
            document = tL_messages_stickerSet.documents.get(0);
        } else {
            document = null;
        }
        this.c.d(document, null, null, null, false, false);
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        k0c k0cVar = this.b;
        if (shapeDrawable != null) {
            p0c.A1(fp2.p(p0c.u0(p0c.Fl, k0cVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(fp2.p(p0c.u0(p0c.Fl, k0cVar), 229));
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
