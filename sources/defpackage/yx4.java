package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yx4 extends FrameLayout implements hg4, e8c {
    public ShapeDrawable a;
    public final h8c b;
    public final mmb c;
    public final TextView d;
    public final fp0 e;

    public yx4(Context context, h8c h8cVar) {
        super(context);
        this.e = new fp0(0, this, m93.h, 380L, false);
        this.b = h8cVar;
        mmb mmbVar = new mmb(h8cVar, context, false);
        this.c = mmbVar;
        addView(mmbVar, mgf.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, mgf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = l8c.Z(cn.M(10.0f), or2.p(l8c.u0(l8c.Fl, this.b), 25));
        }
        fp0 fp0Var = this.e;
        if (fp0Var.f == z && !z2) {
            return;
        }
        fp0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fp0 fp0Var = this.e;
            if (fp0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                yx3.b(canvas, this.a, cn.V1(0.9f, 1.0f, fp0Var.e));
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
        h8c h8cVar = this.b;
        if (shapeDrawable != null) {
            l8c.B1(or2.p(l8c.u0(l8c.Fl, h8cVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(or2.p(l8c.u0(l8c.Fl, h8cVar), 229));
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
